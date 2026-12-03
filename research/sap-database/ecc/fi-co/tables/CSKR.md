# CSKR — SAP ECC 表结构

- **字段总数**: 15
- **所属模块**: ECC fi-co
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `KOKRS` | Controlling Area | KOKRS | TKA01 | CHAR | 4 | 0 |
| `RESRC` | Resource | CO_RESSOURCE | — | CHAR | 10 | 0 |
| `DATBI` | Valid To Date | DATBI | — | DATS | 8 | 0 |
| `DATAB` | Valid-From Date | DATAB | — | DATS | 8 | 0 |
| `RTYPE` | Resource type | TYPE_RESSOURCE | — | CHAR | 1 | 0 |
| `REINH` | Resource Unit | MEINH_RESSOURCE | T006 | UNIT | 3 | 0 |
| `RKSTA` | Cost Element Under Which the Resource Can be Updated | KSTAR_RESSOURCE | CSKB | CHAR | 10 | 0 |
| `WERKS` | Plant | WERKS_D | T001W | CHAR | 4 | 0 |
| `MATNR` | Material Number | MATNR | MARA | CHAR | 18 | 0 |
| `EXTNR` | Base Planning Object (External Number) | EXTNR | CKBS | CHAR | 18 | 0 |
| `EKORG` | Purchasing Organization | EKORG | T024E | CHAR | 4 | 0 |
| `INFNR` | Number of Purchasing Info Record | INFNR | EINA | CHAR | 10 | 0 |
| `USNAM` | Entered by | ERFNM | — | CHAR | 12 | 0 |
| `ERFDT` | Created on | ERFDT | — | DATS | 8 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `CKBS` | `EXTNR` |
| `CSKB` | `RKSTA` |
| `EINA` | `INFNR` |
| `MARA` | `MATNR` |
| `T000` | `MANDT` |
| `T001W` | `WERKS` |
| `T006` | `REINH` |
| `T024E` | `EKORG` |
| `TKA01` | `KOKRS` |
