# T5A1C — SAP S/4HANA 表结构

> SAP table T5A1C has 6 primary key fields: MANDT,ASVGR,AUSVA,ZWEIG,STAFF,ENDDA.

- **字段总数**: 9
- **主键字段**: 6
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `ASVGR` | SI group | CHAR | 1 |
| 3 | `AUSVA` | Social Insurance Body (Until 2019) | CHAR | 2 |
| 4 | `ZWEIG` | Contribution ID | CHAR | 1 |
| 5 | `STAFF` | Progressive rates | CHAR | 1 |
| 6 | `ENDDA` | End Date | DATS | 8 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `ASVGR` | SI group | CHAR | 1 | 0 | T5A1A | ASVGR |
| 🔑 | `AUSVA` | Social Insurance Body (Until 2019) | CHAR | 2 | 0 | T5A1T | AUSVA |
| 🔑 | `ZWEIG` | Contribution ID | CHAR | 1 | 0 | — | P03_DZWEIG |
| 🔑 | `STAFF` | Progressive rates | CHAR | 1 | 0 | — | STAF2 |
| 🔑 | `ENDDA` | End Date | DATS | 8 | 0 | — | ENDDA |
|  | `BEGDA` | Start Date | DATS | 8 | 0 | — | BEGDA |
|  | `DNBET` | Employee percentage | NUMC | 4 | 0 | — | DNPZ1 |
|  | `DGBET` | Employer Percentage | NUMC | 4 | 0 | — | DGPZ1 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T5A1A` | `ASVGR` |
| `T5A1T` | `AUSVA` |
