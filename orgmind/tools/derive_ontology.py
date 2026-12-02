#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
OrgMind 本体派生脚本(docs/14 §5)

扫描 backend-modulith 源码,生成组织状态模型的领域本体 ontology.json:

  package-info(@ApplicationModule)  → Module 节点
  */event/*.java(record)            → Event 节点(record 组件 = 参数 schema)
  */domain/model/*.java(@Entity)    → BusinessObject 节点 + REFERENCES 边
  */application/service/*.java      → Action 节点(public 方法签名)

同时校验"事件-投影"三同步:业务模块的每个事件必须在 orgmind 投影器中
有对应 case 分支,否则报告并退出非零(供 CI 门禁使用)。

用法:
  python3 tools/derive_ontology.py [--check]
    默认:写出 ontology/ontology.json 并打印覆盖率报告
    --check:不写文件,仅校验(未覆盖业务事件 → exit 1;本体漂移 → exit 2)
"""

import argparse
import json
import re
import subprocess
import sys
from datetime import datetime, timezone
from pathlib import Path

REPO_ROOT = Path(__file__).resolve().parent.parent.parent      # 仓库根
BACKEND_SRC = REPO_ROOT / "backend-modulith" / "src" / "main" / "java"
PROJECTOR_DIR = Path(__file__).resolve().parent.parent / "src" / "main" / "java" / "com" / "orgmind" / "projector"
ONTOLOGY_FILE = Path(__file__).resolve().parent.parent / "ontology" / "ontology.json"

BUSINESS_PACKAGE_PREFIX = "com.nexterp.business."


def git_commit() -> str:
    try:
        return subprocess.check_output(
            ["git", "rev-parse", "--short", "HEAD"], cwd=REPO_ROOT, text=True).strip()
    except Exception:
        return "unknown"


def package_of(java_file: Path) -> str:
    rel = java_file.relative_to(BACKEND_SRC).parent
    return ".".join(rel.parts)


def javadoc_first_line(text: str, anchor: int) -> str:
    """anchor 之前最近的 javadoc 首行(去前导 * 与空白)"""
    head = text[:anchor]
    m = re.search(r"/\*\*\s*\n\s*\*\s*(.+?)\n", head)
    return m.group(1).strip() if m else ""


def parse_record_components(body: str):
    """record 组件 → [(type, name)]"""
    parts, depth, buf = [], 0, ""
    for ch in body:
        if ch == "<" or ch == "(":
            depth += 1
        elif ch == ">" or ch == ")":
            depth -= 1
        if ch == "," and depth == 0:
            parts.append(buf.strip())
            buf = ""
        else:
            buf += ch
    if buf.strip():
        parts.append(buf.strip())
    result = []
    for p in parts:
        if not p:
            continue
        p = re.sub(r"/\*.*?\*/", "", p, flags=re.S).strip()
        tokens = p.replace("\n", " ").split()
        if len(tokens) >= 2:
            result.append({"type": " ".join(tokens[:-1]), "name": tokens[-1]})
    return result


def derive_modules():
    modules = []
    for pi in BACKEND_SRC.rglob("package-info.java"):
        text = pi.read_text(encoding="utf-8")
        if "ApplicationModule" not in text and "org.springframework.modulith" not in text:
            continue
        pkg = package_of(pi)
        kind = "business" if pkg.startswith(BUSINESS_PACKAGE_PREFIX) else "platform"
        modules.append({"name": pkg.split(".")[-1], "package": pkg, "kind": kind})
    return modules


def derive_events():
    events = []
    for ef in sorted(BACKEND_SRC.rglob("event/*.java")):
        text = ef.read_text(encoding="utf-8")
        m = re.search(r"public\s+record\s+(\w+)\s*\(", text)
        if not m:
            continue
        name = m.group(1)
        # 捕获 record 头部到配对的右括号
        start = m.end()
        depth, i = 1, start
        while i < len(text) and depth > 0:
            if text[i] == "(":
                depth += 1
            elif text[i] == ")":
                depth -= 1
            i += 1
        body = text[start:i - 1]
        pkg = package_of(ef)
        events.append({
            "name": name,
            "package": pkg,
            "module": pkg.split(".")[-2] if pkg.startswith(BUSINESS_PACKAGE_PREFIX) else None,
            "business": pkg.startswith(BUSINESS_PACKAGE_PREFIX),
            "description": javadoc_first_line(text, m.start()),
            "payloadSchema": parse_record_components(body),
        })
    return events


def derive_business_objects():
    objects, references = [], []
    for ef in sorted(BACKEND_SRC.rglob("domain/model/*.java")):
        text = ef.read_text(encoding="utf-8")
        if "@Entity" not in text:
            continue
        cm = re.search(r"public\s+class\s+(\w+)", text)
        if not cm:
            continue
        cls = cm.group(1)
        tm = re.search(r'@Table\(\s*name\s*=\s*"([^"]+)"', text)
        fields = [
            {"name": f, "type": t}
            for t, f in re.findall(r"private\s+([\w<>,\.\s\[\]]+?)\s+(\w+)\s*;", text)
            if t not in ("static", "final")
        ]
        objects.append({
            "name": cls,
            "package": package_of(ef),
            "table": tm.group(1) if tm else None,
            "fields": fields,
        })
        # 关联边:注解后紧跟的字段
        for rm in re.finditer(r"@(ManyToOne|OneToMany|OneToOne|ManyToMany)[\s\S]{0,200}?private\s+(\w+)\s+(\w+)\s*;", text):
            references.append({
                "from": cls, "to": rm.group(2),
                "kind": rm.group(1), "field": rm.group(3),
            })
    return objects, references


def derive_actions():
    actions = []
    for sf in sorted(BACKEND_SRC.rglob("application/service/*.java")):
        text = sf.read_text(encoding="utf-8")
        cm = re.search(r"public\s+class\s+(\w+)", text)
        if not cm:
            continue
        for mm in re.finditer(
                r"public\s+[\w<>,\.\s\[\]]+?\s+(\w+)\s*\(([^)]*)\)\s*\{", text):
            method = mm.group(1)
            if method in ("toString", "equals", "hashCode") or method.startswith(("get", "set")):
                continue
            params = []
            raw = mm.group(2).strip()
            if raw:
                for p in raw.split(","):
                    tokens = p.replace("\n", " ").split()
                    if len(tokens) >= 2:
                        params.append({"type": " ".join(tokens[:-1]), "name": tokens[-1]})
            actions.append({
                "module": package_of(sf).split(".")[-3],
                "service": cm.group(1),
                "action": method,
                "params": params,
            })
    return actions


def projector_handled_events():
    handled = set()
    for pf in PROJECTOR_DIR.glob("*Projector.java"):
        for m in re.finditer(r'case\s+"(\w+Event)"', pf.read_text(encoding="utf-8")):
            handled.add(m.group(1))
    return handled


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("--check", action="store_true", help="仅校验不写文件")
    args = ap.parse_args()

    modules = derive_modules()
    events = derive_events()
    objects, references = derive_business_objects()
    actions = derive_actions()
    handled = projector_handled_events()

    business_events = [e for e in events if e["business"]]
    uncovered = [e["name"] for e in business_events if e["name"] not in handled]

    ontology = {
        "generatedAt": datetime.now(timezone.utc).isoformat(),
        "sourceCommit": git_commit(),
        "source": "backend-modulith/src/main/java",
        "modules": modules,
        "events": events,
        "businessObjects": objects,
        "references": references,
        "actions": actions,
        "coverage": {
            "businessEvents": len(business_events),
            "projected": len(business_events) - len(uncovered),
            "uncovered": uncovered,
        },
    }

    print(f"模块 {len(modules)} | 事件 {len(events)}(业务 {len(business_events)}) | "
          f"业务对象 {len(objects)} | 关联边 {len(references)} | 动作 {len(actions)}")
    print(f"投影覆盖:{len(business_events) - len(uncovered)}/{len(business_events)}")
    if uncovered:
        print("未投影业务事件:" + ", ".join(uncovered))

    if args.check:
        if uncovered:
            sys.exit(1)
        if ONTOLOGY_FILE.exists():
            committed = json.loads(ONTOLOGY_FILE.read_text(encoding="utf-8"))
            drift = {
                "events": {e["name"] for e in committed["events"]} ^ {e["name"] for e in events},
                "objects": {o["name"] for o in committed["businessObjects"]} ^ {o["name"] for o in objects},
            }
            if drift["events"] or drift["objects"]:
                print(f"本体漂移:events {drift['events'] or '无'} | objects {drift['objects'] or '无'}"
                      f"(请运行 derive_ontology.py 重新生成并提交)")
                sys.exit(2)
        sys.exit(0)

    ONTOLOGY_FILE.parent.mkdir(parents=True, exist_ok=True)
    ONTOLOGY_FILE.write_text(json.dumps(ontology, ensure_ascii=False, indent=2), encoding="utf-8")
    print(f"已写出 {ONTOLOGY_FILE.relative_to(REPO_ROOT)}")


if __name__ == "__main__":
    main()
