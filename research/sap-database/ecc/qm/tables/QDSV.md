# QDSV — SAP ECC 表结构

- **字段总数**: 30
- **所属模块**: ECC qm
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `STICHPRVER` | Sampling Procedure | QSTPRVER | — | CHAR | 8 | 0 |
| `STICHPRART` | Sampling Type | QSTPRART | QDSA | CHAR | 3 | 0 |
| `BEWERTMOD` | Valuation Mode | QBEWMOD | QDBM | CHAR | 3 | 0 |
| `KZOHI` | No Inspection Stage Change | QKZOHI | — | CHAR | 1 | 0 |
| `KZUMFS` | Multiple Samples | QKZUMFS | — | CHAR | 1 | 0 |
| `KZNOCUT` | Sample Size Not Reduced | QKZNOCUT | — | CHAR | 1 | 0 |
| `STPRANZ` | Number of Samples for Multiple Samples | QSTPRANZ | — | INT1 | 3 | 0 |
| `STPRUMF` | Number of Sampling Units in a Sample | QSTPRUMF | — | INT4 | 10 | 0 |
| `ANNAHMEZ` | Acceptance Number | QANNAHMEZ | — | INT2 | 5 | 0 |
| `KFAKTOR` | K-Factor for a Variable Inspection | QKFAKTOR | — | FLTP | 16 | 16 |
| `KFAKTORNI` | Value Not Initial if Set | QNINITIAL | — | CHAR | 1 | 0 |
| `KZNVWSV` | Sampling Procedure Cannot Be Used | QKZNVWSV | — | CHAR | 1 | 0 |
| `KZVWSVPL` | Sampling Procedure Is Used in Inspection Plan | QKZVWSVPL | — | CHAR | 1 | 0 |
| `FBKEY` | Identifier for the Sample Determination Rule | QFBKEY | QDFB | CHAR | 2 | 0 |
| `FBKEYMFS` | Code for Valuation Rule for Independent Multiple sampling | QFBKEYMFS | QDFM | CHAR | 2 | 0 |
| `STPRPLAN` | Sampling Scheme in Sampling Procedure | QSTPRPLANV | QDPK | CHAR | 3 | 0 |
| `PRSCHAERFE` | Inspection Severity in Sampling Procedure | QPRSCHAERV | QDEP | NUMC | 3 | 0 |
| `AQLWERT` | AQL Value in Sampling Procedure | QAQLWERTV | — | DEC | 7 | 3 |
| `PROZUMF` | Sample Size as Percentage of Lot Size | QPROZUMF | — | FLTP | 16 | 16 |
| `PROZUMFNI` | Value Not Initial if Set | QNINITIAL | — | CHAR | 1 | 0 |
| `PROZAZL` | Acceptance Number as Percentage of Sample Size | QPROZAZL | — | FLTP | 16 | 16 |
| `PROZAZLNI` | Value Not Initial if Set | QNINITIAL | — | CHAR | 1 | 0 |
| `ERSTELLER` | Name of User Who Created the Data Record | QERSTELLER | — | CHAR | 12 | 0 |
| `AENDERER` | Name of User who Most Recently Changed the Data Record | QAENDERER | — | CHAR | 12 | 0 |
| `ERSTELLDAT` | Date on Which the Data Record Was Created | QDATUMERST | — | DATS | 8 | 0 |
| `AENDERDAT` | Date on Which Data Record Was Changed | QDATUMAEND | — | DATS | 8 | 0 |
| `KZRAST` | Indicator: Sampling Procedure for Inspection Points | QKZRAST | — | CHAR | 1 | 0 |
| `RASTER` | Inspection Frequency (Only for Inspection with Insp. Points) | QRASTER | — | NUMC | 3 | 0 |
| `QRKART` | Control Chart Type | QQRKART | QPSH | CHAR | 3 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `QDBM` | `BEWERTMOD` |
| `QDEP` | `PRSCHAERFE` |
| `QDFB` | `FBKEY` |
| `QDFM` | `FBKEYMFS` |
| `QDPK` | `STPRPLAN` |
| `QDSA` | `STICHPRART` |
| `QPSH` | `QRKART` |
| `T000` | `MANDT` |
