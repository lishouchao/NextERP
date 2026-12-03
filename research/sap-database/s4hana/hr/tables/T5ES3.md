# T5ES3 — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T5ES3.

- **字段总数**: 15
- **主键字段**: 4
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `IDSEG` | Main contract key | CHAR | 3 |
| 3 | `METOD` | Contract process method | CHAR | 4 |
| 4 | `ENDDA` | End Date | DATS | 8 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | * | MANDT |
| 🔑 | `IDSEG` | Main contract key | CHAR | 3 | 0 | T5E42 | PES_IDSEG |
| 🔑 | `METOD` | Contract process method | CHAR | 4 | 0 | — | PES_METODO |
| 🔑 | `ENDDA` | End Date | DATS | 8 | 0 | — | ENDDA |
|  | `BEGDA` | Start Date | DATS | 8 | 0 | — | BEGDA |
|  | `FORBO` | Formula for calculating allowances | CHAR | 4 | 0 | T5ES2 | PES_FORBO |
|  | `RESOL` | Legal regulation applicable | NUMC | 5 | 0 | T5ES4 | PES_RESOL |
|  | `FORDE` | Contribution type for Unemployment | NUMC | 2 | 0 | — | PES_FORDE |
|  | `FORFI` | Formula for increase | CHAR | 4 | 0 | — | PES_FORFI |
|  | `FORFQ` | Final payt formula | CHAR | 3 | 0 | — | PES_FORFQ |
|  | `BNMAT` | Discount of payments of childbirth leave biological mother | CHAR | 1 | 0 | — | PES_BNMAT |
|  | `DMET2` | Valid as second method | CHAR | 1 | 0 | — | PES_DMET2 |
|  | `FOBOI` | Formula for time-dependent allowances calculation | CHAR | 4 | 0 | T5ES6 | PES_FOBOI |
|  | `COLIN` | Incentive group key | NUMC | 4 | 0 | T5ES7 | PES_COLIN |
|  | `INDOB` | Indicator of active allowance | CHAR | 1 | 0 | — | PES_INDOB |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T5E42` | `IDSEG` |
| `T5ES2` | `FORBO` |
| `T5ES4` | `RESOL` |
| `T5ES6` | `FOBOI` |
| `T5ES7` | `COLIN` |
