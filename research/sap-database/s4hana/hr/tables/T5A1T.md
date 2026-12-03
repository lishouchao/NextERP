# T5A1T — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T5A1T.

- **字段总数**: 10
- **主键字段**: 3
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `ASVGR` | SI group | CHAR | 1 |
| 3 | `AUSVA` | Social Insurance Body (Until 2019) | CHAR | 2 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `ASVGR` | SI group | CHAR | 1 | 0 | T5A1A | ASVGR |
| 🔑 | `AUSVA` | Social Insurance Body (Until 2019) | CHAR | 2 | 0 | — | AUSVA |
|  | `ATEXT` | Name of SI Body | CHAR | 20 | 0 | — | SVANT |
|  | `BETNR` | Company/account number | CHAR | 20 | 0 | — | BETNR |
|  | `STRAS` | Street and House Number | CHAR | 30 | 0 | — | STRAS |
|  | `PSTLZ` | Postal Code | CHAR | 10 | 0 | — | PSTLZ_HR |
|  | `ORT01` | City | CHAR | 25 | 0 | — | ORT01 |
|  | `TELNR` | Telephone Number | CHAR | 14 | 0 | — | TELNR |
|  | `DTAID` | Indicator: Data Medium Format (Continued Pay) | CHAR | 2 | 0 | — | DTAID |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T5A1A` | `ASVGR` |
