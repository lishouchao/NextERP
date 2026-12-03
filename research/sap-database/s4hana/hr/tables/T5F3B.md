# T5F3B — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T5F3B.

- **字段总数**: 21
- **主键字段**: 4
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `MOPAR` | Profit sharing modifier | CHAR | 2 |
| 3 | `AATTR` | Fiscal year | NUMC | 4 |
| 4 | `ENDDA` | End Date | DATS | 8 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `MOPAR` | Profit sharing modifier | CHAR | 2 | 0 | — | P06_MOPAR |
| 🔑 | `AATTR` | Fiscal year | NUMC | 4 | 0 | — | ANNEE |
| 🔑 | `ENDDA` | End Date | DATS | 8 | 0 | — | ENDDA |
|  | `BEGDA` | Start Date | DATS | 8 | 0 | — | BEGDA |
|  | `TOTAL` | Profit sharing reserve | CURR | 15 | 2 | — | P06_PTOT |
|  | `PFIXE` | Fixed amount | CURR | 9 | 2 | — | P06_PFIXE |
|  | `PLREP` | Minimum distribution | CURR | 9 | 2 | — | P06_PLREP |
|  | `PLPER` | Minimum cash-in amount | CURR | 9 | 2 | — | P06_PLPER |
|  | `PFREP` | Maximum distribution | CURR | 9 | 2 | — | P06_PFREP |
|  | `PFPER` | Max. cash-in amt. | CURR | 9 | 2 | — | P06_PFPER |
|  | `VAMIN` | Minimum threshold for profit sharing entitlemt (days) | CURR | 9 | 2 | — | P06_VAMIN |
|  | `TAUXI` | Interest rate (profit sharing) | DEC | 6 | 3 | — | P06_TAUXI |
|  | `TAUXP` | Distribution rate (in proportion to pay) | DEC | 10 | 7 | — | TAUXP |
|  | `TAUXPT` | Distribution rate (for length of presence) | DEC | 10 | 7 | — | P06_TAUXPT |
|  | `DATEDEBLOC` | Profit sharing release date | DATS | 8 | 0 | — | P06_DADEBL |
|  | `PTIME` | Part of distrib. profit sharing reserve / length of time | CURR | 15 | 2 | — | P06_PTIME |
|  | `WAERS` | Currency Key | CUKY | 5 | 0 | TCURC | WAERS |
|  | `BEGEX` | Start of reference fiscal year (profit sharing) | DATS | 8 | 0 | — | P06_BEGEX |
|  | `ENDEX` | End of reference fiscal year (profit sharing) | DATS | 8 | 0 | — | P06_ENDEX |
|  | `PUNIF` | Part of evenly distrib. profit sharing | CURR | 15 | 2 | — | P06_PUNIF |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `TCURC` | `WAERS` |
