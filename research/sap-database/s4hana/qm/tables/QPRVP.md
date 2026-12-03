# QPRVP — SAP S/4HANA 表结构

> SAP table QPRVP has 4 primary key fields: MANDT,PRZIEHVERF,VERSION,POSNRPRZV.

- **字段总数**: 30
- **主键字段**: 4
- **所属模块**: QM 质量管理
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `PRZIEHVERF` | Sample-Drawing Procedure | CHAR | 8 |
| 3 | `VERSION` | Version No. of the Sample-Drawing Procedure | CHAR | 6 |
| 4 | `POSNRPRZV` | Item Number in Sample-Drawing Procedure | NUMC | 4 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `PRZIEHVERF` | Sample-Drawing Procedure | CHAR | 8 | 0 | QPRVK | QPRZIEHVER |
| 🔑 | `VERSION` | Version No. of the Sample-Drawing Procedure | CHAR | 6 | 0 | — | QVERSNPRZV |
| 🔑 | `POSNRPRZV` | Item Number in Sample-Drawing Procedure | NUMC | 4 | 0 | — | QZAEHLPRZV |
|  | `LOSGEBEH` | Lot Container | UNIT | 3 | 0 | T006 | QGEBEH |
|  | `PROBNRPL` | Highest Partial Sample No. Valid for Instruction | NUMC | 3 | 0 | — | QPROBNRBIS |
|  | `GEBINDE1` | Sample Container for Drawing Primary Sample | CHAR | 6 | 0 | TQ42 | QGEBINDE1 |
|  | `STPRPLAN1` | Sampling Scheme for Primary Sample Stage of Sample Drawing | CHAR | 3 | 0 | QDPK | QSTPRPLAN1 |
|  | `PRSCHAERF1` | Insp. Severity in Samp.-Draw. Proc. at Primary Sample Stage | NUMC | 3 | 0 | QDEP | QPRSCHAER1 |
|  | `AQLWERT1` | AQL Value in Primary Sample Stage | DEC | 7 | 3 | — | QAQLWERT1 |
|  | `PRANZ1` | Fixed No. of Samples for Primary Sample Stage | INT1 | 3 | 0 | — | QPRANZ1 |
|  | `FAKTORPR1` | Factor for Determining the Sample Size of a Primary Sample | INT1 | 3 | 0 | — | QFAKTORPR1 |
|  | `FORMEL1` | Formula Field for the Number of Samples | CHAR | 60 | 0 | — | QFORMELP |
|  | `GEBINDER` | Sample Container for Reserve Sample | CHAR | 6 | 0 | TQ42 | QGEBINDER |
|  | `ANZRUECKL` | Number of Reserve Samples | INT1 | 3 | 0 | — | QANZRUECKL |
|  | `UMFRUECKL` | Size of Reserve Sample | QUAN | 13 | 3 | — | QUMFRUECKL |
|  | `MERUECKL` | Unit of Measure for Reserve Sample | UNIT | 3 | 0 | T006 | QMERUECKL |
|  | `GEBINDE2` | Sample Container for Drawing Pooled Sample | CHAR | 6 | 0 | TQ42 | QGEBINDE2 |
|  | `STPRPLAN2` | Sampling Scheme for Pooled Sample Stage of Sample Drawing | CHAR | 3 | 0 | QDPK | QSTPRPLAN2 |
|  | `PRSCHAERF2` | Insp. Severity of Samp.-Proc. at Pooled Sample Stage | NUMC | 3 | 0 | QDEP | QPRSCHAER2 |
|  | `AQLWERT2` | AQL Value in Pooled Sample Stage | DEC | 7 | 3 | — | QAQLWERT2 |
|  | `PRANZ2` | Fixed No. of Samples for Pooled Sample Stage | INT1 | 3 | 0 | — | QPRANZ2 |
|  | `FAKTORPR2` | Factor for Determining the Sample Size of a Pooled Sample | INT1 | 3 | 0 | — | QFAKTORPR2 |
|  | `FORMEL2` | Formula Field for the Number of Samples | CHAR | 60 | 0 | — | QFORMELP |
|  | `ERSTELLER` | Name of User Who Created the Data Record | CHAR | 12 | 0 | — | QERSTELLER |
|  | `AENDERER` | Name of User Who Last Changed Data Record | CHAR | 12 | 0 | — | QAENDERER |
|  | `DATUMERST` | System Date on Which Data Record Was Created | DATS | 8 | 0 | — | QDATUMERST |
|  | `ZEITERST` | System Time at Which Data Record Was Created | TIMS | 6 | 0 | — | QZEITERSTL |
|  | `DATUMAEND` | System Date on Which Data Record Was Changed | DATS | 8 | 0 | — | QDATUMAEND |
|  | `ZEITAEND` | System Time at Which Data Record Was Changed | TIMS | 6 | 0 | — | QZEITAEND |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `TQ42` | `GEBINDE1`, `GEBINDER`, `GEBINDE2` |
| `QDEP` | `PRSCHAERF1`, `PRSCHAERF2` |
| `QDPK` | `STPRPLAN1`, `STPRPLAN2` |
| `T006` | `LOSGEBEH`, `MERUECKL` |
| `QPRVK` | `PRZIEHVERF` |
| `T000` | `MANDT` |
