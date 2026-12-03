# T5ES6 — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T5ES6.

- **字段总数**: 9
- **主键字段**: 4
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `FOBOI` | Formula for time-dependent allowances calculation | CHAR | 4 |
| 3 | `TRAMO` | Sequence Number | CHAR | 3 |
| 4 | `ENDDA` | End Date | DATS | 8 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `FOBOI` | Formula for time-dependent allowances calculation | CHAR | 4 | 0 | — | PES_FOBOI |
| 🔑 | `TRAMO` | Sequence Number | CHAR | 3 | 0 | — | SEQNO |
| 🔑 | `ENDDA` | End Date | DATS | 8 | 0 | — | ENDDA |
|  | `BEGDA` | Start Date | DATS | 8 | 0 | — | BEGDA |
|  | `DURTR` | Duration of allowance/reduction | DEC | 3 | 0 | — | PES_DURMO |
|  | `UNITR` | Time unit for duration | NUMC | 1 | 0 | — | PES_UNIMO |
|  | `IEMCC` | Monthly amount of non-industrial risks allowance | CURR | 9 | 2 | — | PES_IEMCC |
|  | `WAERS` | Currency Key | CUKY | 5 | 0 | * | WAERS |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
