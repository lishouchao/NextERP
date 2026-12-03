# QPRVP — SAP ECC 表结构

- **字段总数**: 30
- **所属模块**: ECC qm
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `PRZIEHVERF` | Sample-Drawing Procedure | QPRZIEHVER | QPRVK | CHAR | 8 | 0 |
| `VERSION` | Version No. of the Sample-Drawing Procedure | QVERSNPRZV | — | CHAR | 6 | 0 |
| `POSNRPRZV` | Item Number in Sample-Drawing Procedure | QZAEHLPRZV | — | NUMC | 4 | 0 |
| `LOSGEBEH` | Lot Container | QGEBEH | T006 | UNIT | 3 | 0 |
| `PROBNRPL` | Highest Partial Sample No. Valid for Instruction | QPROBNRBIS | — | NUMC | 3 | 0 |
| `GEBINDE1` | Physical-Sample Container for Drawing Primary Sample | QGEBINDE1 | TQ42 | CHAR | 6 | 0 |
| `STPRPLAN1` | Sampling Scheme for Primary Sample Stage of Sample Drawing | QSTPRPLAN1 | QDPK | CHAR | 3 | 0 |
| `PRSCHAERF1` | Insp. Severity in Samp.-Draw. Proc. at Primary Sample Stage | QPRSCHAER1 | QDEP | NUMC | 3 | 0 |
| `AQLWERT1` | AQL Value in Primary Sample Stage | QAQLWERT1 | — | DEC | 7 | 3 |
| `PRANZ1` | Fixed No. of Physical Samples for Primary Sample Stage | QPRANZ1 | — | INT1 | 3 | 0 |
| `FAKTORPR1` | Factor for Determining the Sample Size of a Primary Sample | QFAKTORPR1 | — | INT1 | 3 | 0 |
| `FORMEL1` | Formula Field for the Number of Samples | QFORMELP | — | CHAR | 60 | 0 |
| `GEBINDER` | Physical-Sample Container for Reserve Sample | QGEBINDER | TQ42 | CHAR | 6 | 0 |
| `ANZRUECKL` | Number of Reserve Samples | QANZRUECKL | — | INT1 | 3 | 0 |
| `UMFRUECKL` | Size of Reserve Sample | QUMFRUECKL | — | QUAN | 13 | 3 |
| `MERUECKL` | Unit of Measure for Reserve Sample | QMERUECKL | T006 | UNIT | 3 | 0 |
| `GEBINDE2` | Physical-Sample Container for Drawing Pooled Sample | QGEBINDE2 | TQ42 | CHAR | 6 | 0 |
| `STPRPLAN2` | Sampling Scheme for Pooled Sample Stage of Sample Drawing | QSTPRPLAN2 | QDPK | CHAR | 3 | 0 |
| `PRSCHAERF2` | Insp. Severity of Samp.-Proc. at Pooled Sample Stage | QPRSCHAER2 | QDEP | NUMC | 3 | 0 |
| `AQLWERT2` | AQL Value in Pooled Sample Stage | QAQLWERT2 | — | DEC | 7 | 3 |
| `PRANZ2` | Fixed No. of Physical Samples for Pooled Sample Stage | QPRANZ2 | — | INT1 | 3 | 0 |
| `FAKTORPR2` | Factor for Determining the Sample Size of a Pooled Sample | QFAKTORPR2 | — | INT1 | 3 | 0 |
| `FORMEL2` | Formula Field for the Number of Samples | QFORMELP | — | CHAR | 60 | 0 |
| `ERSTELLER` | Name of User Who Created the Data Record | QERSTELLER | — | CHAR | 12 | 0 |
| `AENDERER` | Name of User who Most Recently Changed the Data Record | QAENDERER | — | CHAR | 12 | 0 |
| `DATUMERST` | Date on Which the Data Record Was Created | QDATUMERST | — | DATS | 8 | 0 |
| `ZEITERST` | Time Data Record Was Created | QERSTZEIT | — | TIMS | 6 | 0 |
| `DATUMAEND` | Date on Which Data Record Was Changed | QDATUMAEND | — | DATS | 8 | 0 |
| `ZEITAEND` | Time of Last Data Record Change | QAENZEIT | — | TIMS | 6 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `TQ42` | `GEBINDE1`, `GEBINDER`, `GEBINDE2` |
| `QDEP` | `PRSCHAERF1`, `PRSCHAERF2` |
| `QDPK` | `STPRPLAN1`, `STPRPLAN2` |
| `T006` | `LOSGEBEH`, `MERUECKL` |
| `QPRVK` | `PRZIEHVERF` |
| `T000` | `MANDT` |
