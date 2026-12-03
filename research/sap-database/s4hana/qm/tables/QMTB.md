# QMTB — SAP S/4HANA 表结构

> SAP table QMTB has 4 primary key fields: MANDT,WERKS,PMTNR,VERSION.

- **字段总数**: 19
- **主键字段**: 4
- **所属模块**: QM 质量管理
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `WERKS` | Plant for Inspection Method | CHAR | 4 |
| 3 | `PMTNR` | Inspection Method | CHAR | 8 |
| 4 | `VERSION` | Version Number of Inspection Method | CHAR | 6 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `WERKS` | Plant for Inspection Method | CHAR | 4 | 0 | T001W | Q_METH_PLANT |
| 🔑 | `PMTNR` | Inspection Method | CHAR | 8 | 0 | — | QPMETHODE |
| 🔑 | `VERSION` | Version Number of Inspection Method | CHAR | 6 | 0 | — | QVERSNRPM |
|  | `GUELTIGAB` | Valid-From Date | DATS | 8 | 0 | — | DATUV |
|  | `SORTFELD` | Search Field | CHAR | 40 | 0 | — | QSORTFELD |
|  | `AUTOR` | Name of User Who Created the Data Record | CHAR | 12 | 0 | — | QERSTELLER |
|  | `DATES` | System Date on Which Data Record Was Created | DATS | 8 | 0 | — | QDATUMERST |
|  | `AEAUT` | Name of User Who Last Changed Data Record | CHAR | 12 | 0 | — | QAENDERER |
|  | `DATAE` | System Date on Which Data Record Was Changed | DATS | 8 | 0 | — | QDATUMAEND |
|  | `LOEKZ` | Status of Master Record | CHAR | 1 | 0 | — | QLOESCHKZ |
|  | `LSPER` | Data Record Is Used | CHAR | 1 | 0 | — | QVERW |
|  | `PRFQL` | Inspector Qualification | CHAR | 5 | 0 | TQ11 | QPRQUALIF |
|  | `DUMMY10` | Text Line for Additional Information | CHAR | 10 | 0 | — | QTXT10 |
|  | `DUMMY20` | Text Line for Additional Information | CHAR | 20 | 0 | — | QTXT20 |
|  | `DUMMY40` | Text Line for Additional Information | CHAR | 40 | 0 | — | QTXT40 |
|  | `QAUTH` | Authorization Group QM Master Data | CHAR | 8 | 0 | TQ01D | QMASTAUTH |
|  | `CHANGEDDATETIME` | UTC Time Stamp in Short Form (YYYYMMDDhhmmss) | DEC | 15 | 0 | — | TZNTSTMPS |
|  | `DUMMY_QMTB_INCL_EEW_PS` | Dummy function in length 1 | CHAR | 1 | 0 | — | DUMMY |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T001W` | `WERKS` |
| `TQ01D` | `QAUTH` |
| `TQ11` | `PRFQL` |
