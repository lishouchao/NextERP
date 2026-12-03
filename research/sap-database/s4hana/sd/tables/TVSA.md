# TVSA — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table TVSA.

- **字段总数**: 20
- **主键字段**: 2
- **所属模块**: SD 销售与分销
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `SMART` | Group Type | CHAR | 1 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `SMART` | Group Type | CHAR | 1 | 0 | — | SMART |
|  | `NUMKI` | Number Range of Internal Number Assignment | CHAR | 2 | 0 | — | NUMKI |
|  | `VBTYP_01` | SD Document Category | CHAR | 4 | 0 | — | VBTYPL |
|  | `VBTYP_02` | SD Document Category | CHAR | 4 | 0 | — | VBTYPL |
|  | `VBTYP_03` | SD Document Category | CHAR | 4 | 0 | — | VBTYPL |
|  | `VBTYP_04` | SD Document Category | CHAR | 4 | 0 | — | VBTYPL |
|  | `VBTYP_05` | SD Document Category | CHAR | 4 | 0 | — | VBTYPL |
|  | `VBTYP_06` | SD Document Category | CHAR | 4 | 0 | — | VBTYPL |
|  | `VBTYP_07` | SD Document Category | CHAR | 4 | 0 | — | VBTYPL |
|  | `VBTYP_08` | SD Document Category | CHAR | 4 | 0 | — | VBTYPL |
|  | `VBTYP_09` | SD Document Category | CHAR | 4 | 0 | — | VBTYPL |
|  | `VBTYP_10` | SD Document Category | CHAR | 4 | 0 | — | VBTYPL |
|  | `VBTYP_11` | SD Document Category | CHAR | 4 | 0 | — | VBTYPL |
|  | `VBTYP_12` | SD Document Category | CHAR | 4 | 0 | — | VBTYPL |
|  | `KZUNI` | ID: Unique assignment | CHAR | 1 | 0 | — | KZUNI |
|  | `KZMAN` | ID: Manual maintenance of the group permitted | CHAR | 1 | 0 | — | KZMAN |
|  | `KAPPL` | Application for output conditions | CHAR | 2 | 0 | T681A | NA_KAPPL |
|  | `KALSM` | Output determination procedure | CHAR | 6 | 0 | T683 | KALSMB |
|  | `KSCHL` | Output Type | CHAR | 4 | 0 | T685B | NA_KSCHL |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T681A` | `KAPPL` |
| `T683` | `KALSM` |
| `T685B` | `KSCHL` |
