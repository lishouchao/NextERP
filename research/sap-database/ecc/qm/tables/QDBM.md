# QDBM — SAP ECC 表结构

- **字段总数**: 19
- **所属模块**: ECC qm
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `BEWERTMOD` | Valuation Mode | QBEWMOD | — | CHAR | 3 | 0 |
| `KZATTRFE` | Attributive Inspection by Nonconforming Units | QKZATTRFE | — | CHAR | 1 | 0 |
| `KZATTRFZ` | Attributive Inspection by Number of Defects | QKZATTRFZ | — | CHAR | 1 | 0 |
| `KZVARS` | Variable Inspection by S-Method | QKZVARS | — | CHAR | 1 | 0 |
| `KZVARSIGM` | Variable Inspection by Sigma Method | QKZVARSIGM | — | CHAR | 1 | 0 |
| `KZCOD` | Valuation by Code | QKZCOD | — | CHAR | 1 | 0 |
| `KZMAN` | Manual Valuation | QKZMAN | — | CHAR | 1 | 0 |
| `KZQRK` | Acceptance Using Control Chart | QKZQRK | — | CHAR | 1 | 0 |
| `KZAUS` | Acceptance Based on Share of Scrap | QKZAUS | — | CHAR | 1 | 0 |
| `KZCNULL` | Acceptance Number C is Equal to Zero | QKZCNULL | — | CHAR | 1 | 0 |
| `KZNVWBM` | Valuation Mode Cannot Be Used | QKZNVWBM | — | CHAR | 1 | 0 |
| `FBKEY` | Identification for the Valuation Rule | QFMKEY | QDFM | CHAR | 2 | 0 |
| `KZKNULL` | Inspection Against Specification Limits (k = 0) | QKZKNULL | — | CHAR | 1 | 0 |
| `KZOHNEBEWP` | Without Valuation Parameters | QKZOHNBEWP | — | CHAR | 1 | 0 |
| `ERSTELLER` | Name of User Who Created the Data Record | QERSTELLER | — | CHAR | 12 | 0 |
| `AENDERER` | Name of User who Most Recently Changed the Data Record | QAENDERER | — | CHAR | 12 | 0 |
| `ERSTELLDAT` | Date on Which the Data Record Was Created | QDATUMERST | — | DATS | 8 | 0 |
| `AENDERDAT` | Date on Which Data Record Was Changed | QDATUMAEND | — | DATS | 8 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `QDFM` | `FBKEY` |
| `T000` | `MANDT` |
