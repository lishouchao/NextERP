# T5ES3 — SAP ECC 表结构

- **字段总数**: 15
- **所属模块**: ECC hr
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | — | CLNT | 3 | 0 |
| `IDSEG` | Main contract key | PES_IDSEG | T5E42 | CHAR | 3 | 0 |
| `METOD` | Contract process method | PES_METODO | — | CHAR | 4 | 0 |
| `ENDDA` | End Date | ENDDA | — | DATS | 8 | 0 |
| `BEGDA` | Start Date | BEGDA | — | DATS | 8 | 0 |
| `FORBO` | Formula for calculating allowances | PES_FORBO | T5ES2 | CHAR | 4 | 0 |
| `RESOL` | Legal regulation applicable | PES_RESOL | T5ES4 | NUMC | 5 | 0 |
| `FORDE` | Contribution type for Unemployment | PES_FORDE | — | NUMC | 2 | 0 |
| `FORFI` | Formula for increase | PES_FORFI | — | CHAR | 4 | 0 |
| `FORFQ` | Final payt formula | PES_FORFQ | — | CHAR | 3 | 0 |
| `BNMAT` | Maternity contribution discount | PES_BNMAT | — | CHAR | 1 | 0 |
| `DMET2` | Valid as second method | PES_DMET2 | — | CHAR | 1 | 0 |
| `FOBOI` | Formula for time-dependent allowances calculation | PES_FOBOI | T5ES6 | CHAR | 4 | 0 |
| `COLIN` | Incentive group key | PES_COLIN | T5ES7 | NUMC | 4 | 0 |
| `INDOB` | Indicator of active allowance | PES_INDOB | — | CHAR | 1 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T5E42` | `IDSEG` |
| `T5ES2` | `FORBO` |
| `T5ES4` | `RESOL` |
| `T5ES6` | `FOBOI` |
| `T5ES7` | `COLIN` |
