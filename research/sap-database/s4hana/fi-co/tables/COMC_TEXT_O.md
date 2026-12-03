# COMC_TEXT_O — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table COMC_TEXT_O.

- **字段总数**: 4
- **主键字段**: 2
- **所属模块**: L2 收敛
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `CLIENT` | Client | CLNT | 3 |
| 2 | `OBJECT` | Text Object | CHAR | 10 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `CLIENT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `OBJECT` | Text Object | CHAR | 10 | 0 | TTXOB | COMT_TEXT_TEXTOBJECT |
|  | `KEYSTRUCTURE` | Key Structure for Text | CHAR | 30 | 0 | DD02L | COMT_TEXT_KEYSTRUCTURE |
|  | `COMSTRUCTURE` | Structure for Communication with Text Processing | CHAR | 30 | 0 | DD02L | COMT_TEXT_COMSTRUCTURE |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `DD02L` | `KEYSTRUCTURE`, `COMSTRUCTURE` |
| `T000` | `CLIENT` |
| `TTXOB` | `OBJECT` |
