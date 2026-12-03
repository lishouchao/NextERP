# T5A1A — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T5A1A.

- **字段总数**: 8
- **主键字段**: 2
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `ASVGR` | SI group | CHAR | 1 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `ASVGR` | SI group | CHAR | 1 | 0 | — | ASVGR |
|  | `ASVGT` | Text for SI group | CHAR | 30 | 0 | — | ASVGT |
|  | `ASVGI` | Internal Key | CHAR | 1 | 0 | — | ASVGI |
|  | `ASVGK` | Short Text for SI Group | CHAR | 3 | 0 | — | ASVGK |
|  | `ASVTR` | SI Agency | CHAR | 1 | 0 | T5A1I_TR | P03_ASVTR |
|  | `ASVNE` | Not Used Anymore | CHAR | 1 | 0 | — | P03_ASVNE |
|  | `SAPZS` | SI Supplement (Internal) | CHAR | 3 | 0 | — | P03_SAPZS |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T5A1I_TR` | `ASVTR` |
