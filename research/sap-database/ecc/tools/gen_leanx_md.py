#!/usr/bin/env python3 -I
"""Parse a leanx.eu SAP table page (ECC-era DDIC) into field-level Markdown.

Usage: gen_leanx_md.py <input.html> <output.md> [--module <module>]
Row shape observed: [name + desc block, data element, check table, type, length, decimals, extra]
"""
import sys
import os
import re
from html.parser import HTMLParser


class LeanxParser(HTMLParser):
    def __init__(self):
        super().__init__(convert_charrefs=True)
        self.rows = []            # completed table rows (list of cell-text lists)
        self._cells = None
        self._cell = None
        self._h1 = []
        self._in_h1 = 0
        self.h1 = ""
        self.paragraphs = []
        _init_p = None

    def handle_starttag(self, tag, attrs):
        if tag == "tr":
            self._cells = []
        elif tag in ("td", "th") and self._cells is not None:
            self._cell = []
        elif tag == "h1":
            self._in_h1 += 1

    def handle_data(self, data):
        if self._cell is not None:
            self._cell.append(data)
        elif self._in_h1:
            self._h1.append(data)

    def handle_endtag(self, tag):
        if tag in ("td", "th"):
            if self._cell is not None and self._cells is not None:
                self._cells.append(" ".join("".join(self._cell).split()))
            self._cell = None
        elif tag == "tr" and self._cells is not None:
            if self._cells:
                self.rows.append(self._cells)
            self._cells = None
        elif tag == "h1":
            self._in_h1 -= 1
            self.h1 = " ".join("".join(self._h1).split())


def main():
    if len(sys.argv) < 3:
        sys.exit(__doc__)
    src, dst = sys.argv[1], sys.argv[2]
    module = None
    if "--module" in sys.argv:
        module = sys.argv[sys.argv.index("--module") + 1]

    with open(src, encoding="utf-8") as f:
        p = LeanxParser()
        p.feed(f.read())

    # keep rows shaped like DDIC fields: >=6 cells, 5th numeric (length)
    fields, seen = [], set()
    for cells in p.rows:
        if len(cells) < 6:
            continue
        name_desc, element, check, typ, ln, dec = cells[0], cells[1], cells[2], cells[3], cells[4], cells[5]
        if not ln.strip().isdigit():
            continue
        # name_desc: "MANDT Client" — split known SAP NAME (leading UPPER token)
        m = re.match(r'^([A-Z][A-Z0-9_/]{2,29})\s+(.*)$', name_desc.strip())
        if not m:
            continue
        name, desc = m.group(1), m.group(2).strip()
        if name in seen:
            continue
        seen.add(name)
        fields.append({"name": name, "desc": desc, "element": element.strip(),
                       "check": check.strip(), "type": typ.strip(), "len": ln.strip(),
                       "dec": dec.strip()})

    if not fields:
        sys.exit("ERROR: no DDIC fields found")

    tabname = re.sub(r'[^A-Z0-9_/]', '', os.path.basename(src).split('.')[0].upper()) or "UNKNOWN"
    keys = [f for f in fields if f["name"] in
            {x for x in ("MANDT", "RCLNT", "BUKRS", "BELNR", "GJAHR", "VBELN", "POSNR",
                         "MATNR", "WERKS", "LGORT", "EBELN", "EBELP", "AUFNR", "PRCTR",
                         "KOKRS", "KOSTL", "PERNR", "INFTY", "SUBTY", "OBJNR", "PLNTY",
                         "PLNNR", "STLTY", "STLNR", "LIFNR", "KUNNR", "OBJID", "OTYPE")}]

    out = []
    out.append(f"# {tabname} — SAP ECC 表结构")
    out.append("")
    out.append(f"- **字段总数**: {len(fields)}")
    out.append(f"- **所属模块**: {module or '未分类'}")
    out.append("- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）")
    out.append("- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准")
    out.append("")
    out.append("## 字段结构")
    out.append("")
    out.append("| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |")
    out.append("|------|------|----------|--------|------|------|------|")
    for f in fields:
        out.append(f"| `{f['name']}` | {f['desc']} | {f['element'] or '—'} | {f['check'] or '—'} "
                   f"| {f['type']} | {f['len']} | {f['dec']} |")
    out.append("")
    fk = {}
    for f in fields:
        if f["check"] and f["check"] not in ("", "-", "*"):
            fk.setdefault(f["check"], []).append(f["name"])
    if fk:
        out.append("## 外键关系（检查表）")
        out.append("")
        out.append("| 检查表 | 引用字段 |")
        out.append("|--------|----------|")
        for tgt in sorted(fk, key=lambda x: (-len(fk[x]), x))[:60]:
            lst = fk[tgt]
            show = ", ".join(f"`{n}`" for n in lst[:6])
            more = f" 等 {len(lst)} 个" if len(lst) > 6 else ""
            out.append(f"| `{tgt}` | {show}{more} |")
        out.append("")

    with open(dst, "w", encoding="utf-8") as f:
        f.write("\n".join(out))
    print(f"OK {tabname}: {len(fields)} fields, {len(fk)} check tables -> {dst}")


if __name__ == "__main__":
    main()
