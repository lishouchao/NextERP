# JEST — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table JEST.

- **字段总数**: 6
- **主键字段**: 3
- **所属模块**: 基础设施(跨模块)
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `OBJNR` | Object number | CHAR | 22 |
| 3 | `STAT` | Object status | CHAR | 5 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `OBJNR` | Object number | CHAR | 22 | 0 | ONR00 | J_OBJNR |
| 🔑 | `STAT` | Object status | CHAR | 5 | 0 | — | J_STATUS |
|  | `INACT` | Indicator: Status Is Inactive | CHAR | 1 | 0 | — | J_INACT |
|  | `CHGNR` | Change number | NUMC | 3 | 0 | — | J_CHGNR |
|  | `_DATAAGING` | Data Filter Value for Data Aging | DATS | 8 | 0 | — | DATA_TEMPERATURE |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `ONR00` | `OBJNR` |
| `T000` | `MANDT` |
