# QPRVK — SAP ECC 表结构

- **字段总数**: 16
- **所属模块**: ECC qm
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `PRZIEHVERF` | Sample-Drawing Procedure | QPRZIEHVER | — | CHAR | 8 | 0 |
| `VERSION` | Version No. of the Sample-Drawing Procedure | QVERSNPRZV | — | CHAR | 6 | 0 |
| `GUELTIGAB` | Valid-From Date | DATUV | — | DATS | 8 | 0 |
| `SORTFELD` | Search Field | QSORTFELD | — | CHAR | 40 | 0 |
| `QMASTAUTH` | Authorization Group QM Basic Data | QMASTAUTH | TQ01D | CHAR | 8 | 0 |
| `GEBANZ` | Physical-Sample Drawing Based on No. of Containers | QKZGEBANZ | — | CHAR | 1 | 0 |
| `KZQUIT` | Confirmation Required for Physical-Sample Drawing | QKZQUIT | — | CHAR | 1 | 0 |
| `ERSTELLER` | Name of User Who Created the Data Record | QERSTELLER | — | CHAR | 12 | 0 |
| `AENDERER` | Name of User who Most Recently Changed the Data Record | QAENDERER | — | CHAR | 12 | 0 |
| `DATUMERST` | Date on Which the Data Record Was Created | QDATUMERST | — | DATS | 8 | 0 |
| `ZEITERST` | Time Data Record Was Created | QERSTZEIT | — | TIMS | 6 | 0 |
| `DATUMAEND` | Date on Which Data Record Was Changed | QDATUMAEND | — | DATS | 8 | 0 |
| `ZEITAEND` | Time of Last Data Record Change | QAENZEIT | — | TIMS | 6 | 0 |
| `KZNVPRZV` | Sample-drawing Procedure Cannot Be Used | QKZNVWPRV | — | CHAR | 1 | 0 |
| `KZVPRZVPL` | Sample-Drawing Procedure Is Used in Task List | QKZVPRZVPL | — | CHAR | 1 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `TQ01D` | `QMASTAUTH` |
