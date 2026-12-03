# QPRVK — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table QPRVK.

- **字段总数**: 17
- **主键字段**: 3
- **所属模块**: QM 质量管理
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `PRZIEHVERF` | Sample-Drawing Procedure | CHAR | 8 |
| 3 | `VERSION` | Version No. of the Sample-Drawing Procedure | CHAR | 6 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `PRZIEHVERF` | Sample-Drawing Procedure | CHAR | 8 | 0 | — | QPRZIEHVER |
| 🔑 | `VERSION` | Version No. of the Sample-Drawing Procedure | CHAR | 6 | 0 | — | QVERSNPRZV |
|  | `GUELTIGAB` | Valid-From Date | DATS | 8 | 0 | — | DATUV |
|  | `SORTFELD` | Search Field | CHAR | 40 | 0 | — | QSORTFELD |
|  | `QMASTAUTH` | Authorization Group QM Master Data | CHAR | 8 | 0 | TQ01D | QMASTAUTH |
|  | `GEBANZ` | Sample Drawing Based on No. of Containers | CHAR | 1 | 0 | — | QKZGEBANZ |
|  | `KZQUIT` | Confirmation Required for Sample Drawing | CHAR | 1 | 0 | — | QKZQUIT |
|  | `ERSTELLER` | Name of User Who Created the Data Record | CHAR | 12 | 0 | — | QERSTELLER |
|  | `AENDERER` | Name of User Who Last Changed Data Record | CHAR | 12 | 0 | — | QAENDERER |
|  | `DATUMERST` | System Date on Which Data Record Was Created | DATS | 8 | 0 | — | QDATUMERST |
|  | `ZEITERST` | System Time at Which Data Record Was Created | TIMS | 6 | 0 | — | QZEITERSTL |
|  | `DATUMAEND` | System Date on Which Data Record Was Changed | DATS | 8 | 0 | — | QDATUMAEND |
|  | `ZEITAEND` | System Time at Which Data Record Was Changed | TIMS | 6 | 0 | — | QZEITAEND |
|  | `KZNVPRZV` | Sample-drawing Procedure Cannot Be Used | CHAR | 1 | 0 | — | QKZNVWPRV |
|  | `KZVPRZVPL` | Sample-Drawing Procedure Is Used in Task List | CHAR | 1 | 0 | — | QKZVPRZVPL |
|  | `DUMMY_QPRVK_INCL_EEW_PS` | Dummy function in length 1 | CHAR | 1 | 0 | — | DUMMY |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `TQ01D` | `QMASTAUTH` |
