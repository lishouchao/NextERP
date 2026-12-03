#!/usr/bin/env python3 -I
"""Parse a datapanda.eu SAP table page and generate a field-level Markdown reference.

Usage: gen_table_md.py <input.html> <output.md> [--module <module>] [--note <note>]
"""
import sys
import html as htmllib
from html.parser import HTMLParser


class TableCollector(HTMLParser):
    """Collect rows of every table whose header matches the DDIC field schema."""

    FIELD_HEADERS = {"field", "description", "data type", "length", "decimals",
                     "check table", "data element"}

    def __init__(self):
        super().__init__(convert_charrefs=True)
        self.tables = []          # list of dict: {header, rows}
        self._table_depth = 0     # nesting depth of <table> tags
        self._cur_cells = None    # list of cell texts for current row
        self._cur_cell = None
        self._cell_tag = None
        self._header_cells = None
        self._in_cell = 0
        self._title_parts = None
        self._in_title = 0
        self.title = ""
        self.paragraphs = []      # short text paragraphs near the top
        self._p_buf = None
        self._in_p = 0
        self._h1 = ""
        self._in_h1 = 0

    def handle_starttag(self, tag, attrs):
        if tag == "table":
            self._table_depth += 1
            # rows/cells of an outer table continue after a nested table ends
        elif tag == "tr":
            self._cur_cells = []
        elif tag in ("td", "th"):
            self._cur_cell = []
            self._cell_tag = tag
            self._in_cell += 1
        elif tag == "h1":
            self._in_h1 += 1
        elif tag == "title":
            self._in_title += 1
        elif tag == "p":
            self._in_p += 1
            self._p_buf = []

    def handle_endtag(self, tag):
        if tag == "tr" and self._cur_cells is not None:
            cells = ["".join(c).strip() for c in self._cur_cells]
            if self._header_cells is None and cells and self._is_field_header(cells):
                self._header_cells = cells
                self._rows = []
            elif self._header_cells is not None:
                self._rows.append(cells)
            self._cur_cells = None
        elif tag in ("td", "th"):
            if self._cur_cell is not None and self._cur_cells is not None:
                text = "".join(self._cur_cell).strip()
                self._cur_cells.append(text)
                self._in_cell = max(0, self._in_cell - 1)
            self._cur_cell = None
        elif tag == "table":
            if self._table_depth == 1 and self._header_cells is not None:
                self.tables.append({"header": self._header_cells, "rows": self._rows})
                self._header_cells = None
            self._table_depth = max(0, self._table_depth - 1)
        elif tag == "h1":
            self._in_h1 -= 1
            self._h1 = "".join(self._title_parts or []).strip()
        elif tag == "title":
            self._in_title -= 1
            self.title = "".join(self._title_parts or []).strip()
            self._title_parts = None
        elif tag == "p":
            self._in_p -= 1
            if self._p_buf is not None:
                text = "".join(self._p_buf).strip()
                if text and len(text) < 300:
                    self.paragraphs.append(text)
                self._p_buf = None

    def handle_data(self, data):
        if self._in_cell and self._cur_cell is not None:
            self._cur_cell.append(data)
        elif self._in_title or self._in_h1:
            if self._title_parts is None:
                self._title_parts = []
            self._title_parts.append(data)
        elif self._in_p and self._p_buf is not None:
            self._p_buf.append(data)

    @staticmethod
    def _is_field_header(cells):
        low = [c.lower() for c in cells]
        return len(low) >= 7 and low[0] == "field" and low[2] in ("data type", "type") \
            and "check table" in low


def esc(text):
    return text.replace("|", "\\|")


def main():
    if len(sys.argv) < 3:
        sys.exit(__doc__)
    src, dst = sys.argv[1], sys.argv[2]
    module = None
    note = None
    args = sys.argv[3:]
    if "--module" in args:
        module = args[args.index("--module") + 1]
    if "--note" in args:
        note = args[args.index("--note") + 1]

    with open(src, encoding="utf-8") as f:
        p = TableCollector()
        p.feed(f.read())

    tables = p.tables
    if not tables:
        sys.exit(f"ERROR: no DDIC field table found in {src}")

    # merge all field tables (page may split them), drop empty rows
    rows = []
    for t in tables:
        for r in t["rows"]:
            if r and any(c for c in r):
                rows.append(r)

    # normalize rows positionally: [name(+Key), desc, type, len, dec, check, element]
    def normalize(r):
        cells = list(r) + [""] * (7 - len(r)) if len(r) < 7 else list(r[:7])
        name = cells[0]
        is_key = name.startswith("Key")
        name = name.replace("Key", "", 1).strip() if is_key else name.strip()
        return {"key": is_key, "name": name, "desc": cells[1], "type": cells[2],
                "len": cells[3], "dec": cells[4], "check": cells[5], "element": cells[6]}

    seen = set()
    fields = []
    for r in rows:
        if not r or not r[0] or r[0].lower() == "field":
            continue
        f = normalize(r)
        if not f["type"] or not f["len"].isdigit():
            continue  # not a DDIC field row
        if f["name"] in seen:
            continue
        seen.add(f["name"])
        fields.append(f)
    rows = fields

    tabname = p._h1 or p.title.split("|")[0].strip()
    desc = ""
    for para in p.paragraphs[:6]:
        if tabname.lower() in para.lower() and len(para) > len(desc):
            desc = para

    n_fields = len(rows)
    key_rows = [r for r in rows if r["key"]]
    fk = {}
    for r in rows:
        if r["check"] and r["check"] not in ("", "-", "*"):
            fk.setdefault(r["check"], []).append(r["name"])

    out = []
    out.append(f"# {tabname} — SAP S/4HANA 表结构")
    out.append("")
    if desc:
        out.append(f"> {esc(desc)}")
        out.append("")
    out.append(f"- **字段总数**: {n_fields}")
    out.append(f"- **主键字段**: {len(key_rows)}")
    if module:
        out.append(f"- **所属模块**: {module}")
    out.append(f"- **数据来源**: datapanda.eu（公开 DDIC 参考）")
    if note:
        out.append(f"- **备注**: {note}")
    out.append("")
    out.append("## 主键")
    out.append("")
    out.append("| # | 字段 | 说明 | 类型 | 长度 |")
    out.append("|---|------|------|------|------|")
    for i, r in enumerate(key_rows, 1):
        out.append(f"| {i} | `{r['name']}` | {esc(r['desc'])} | {r['type']} | {r['len']} |")
    out.append("")
    out.append("## 字段结构")
    out.append("")
    out.append("| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |")
    out.append("|-----|------|------|------|------|------|--------|----------|")
    for r in rows:
        out.append(f"| {'🔑' if r['key'] else ''} | `{r['name']}` | {esc(r['desc'])} "
                   f"| {r['type']} | {r['len']} | {r['dec']} | {r['check'] or '—'} | {r['element'] or '—'} |")
    out.append("")
    out.append("## 外键关系（检查表）")
    out.append("")
    out.append("| 检查表 | 引用字段 |")
    out.append("|--------|----------|")
    for tgt in sorted(fk, key=lambda x: (-len(fk[x]), x)):
        fields_list = fk[tgt]
        show = ", ".join(f"`{n}`" for n in fields_list[:8])
        more = f" 等 {len(fields_list)} 个" if len(fields_list) > 8 else ""
        out.append(f"| `{tgt}` | {show}{more} |")
    out.append("")

    with open(dst, "w", encoding="utf-8") as f:
        f.write("\n".join(out))
    print(f"OK {tabname}: {n_fields} fields, {len(key_rows)} keys, {len(fk)} check tables -> {dst}")


if __name__ == "__main__":
    main()
