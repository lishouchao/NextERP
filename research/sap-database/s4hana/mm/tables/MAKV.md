# MAKV — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table MAKV.

- **字段总数**: 7
- **主键字段**: 4
- **所属模块**: MM 物料管理
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `MATNR` | Material Number | CHAR | 40 |
| 3 | `WERKS` | Plant | CHAR | 4 |
| 4 | `CSPLIT` | Apportionment Structure | CHAR | 4 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `MATNR` | Material Number | CHAR | 40 | 0 | MARC | MATNR |
| 🔑 | `WERKS` | Plant | CHAR | 4 | 0 | T001W | WERKS_D |
| 🔑 | `CSPLIT` | Apportionment Structure | CHAR | 4 | 0 | — | CSPLIT |
|  | `SCTYP` | Structure Type | CHAR | 1 | 0 | — | CO_SCTYP |
|  | `SCNAM` | Structure | CHAR | 2 | 0 | TSC0A | CO_SCNAM |
|  | `KTEXT` | Text (20 Characters) | CHAR | 20 | 0 | — | TEXT20 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `MARC` | `MATNR` |
| `T000` | `MANDT` |
| `T001W` | `WERKS` |
| `TSC0A` | `SCNAM` |
