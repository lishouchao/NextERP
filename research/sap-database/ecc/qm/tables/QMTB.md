# QMTB — SAP ECC 表结构

- **字段总数**: 17
- **所属模块**: ECC qm
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `WERKS` | Plant for Inspection Method | Q_METH_PLANT | T001W | CHAR | 4 | 0 |
| `PMTNR` | Inspection Method | QPMETHODE | — | CHAR | 8 | 0 |
| `VERSION` | Version Number of the Inspection Method | QVERSNRPM | — | CHAR | 6 | 0 |
| `GUELTIGAB` | Valid-From Date | DATUV | — | DATS | 8 | 0 |
| `SORTFELD` | Search Field | QSORTFELD | — | CHAR | 40 | 0 |
| `AUTOR` | Name of User Who Created the Data Record | QERSTELLER | — | CHAR | 12 | 0 |
| `DATES` | Date on Which the Data Record Was Created | QDATUMERST | — | DATS | 8 | 0 |
| `AEAUT` | Name of User who Most Recently Changed the Data Record | QAENDERER | — | CHAR | 12 | 0 |
| `DATAE` | Date on Which Data Record Was Changed | QDATUMAEND | — | DATS | 8 | 0 |
| `LOEKZ` | Status of Master Record | QLOESCHKZ | — | CHAR | 1 | 0 |
| `LSPER` | Data Record Is Used | QVERW | — | CHAR | 1 | 0 |
| `PRFQL` | Inspector Qualification | QPRQUALIF | TQ11 | CHAR | 5 | 0 |
| `DUMMY10` | Text Line for Additional Information | QTXT10 | — | CHAR | 10 | 0 |
| `DUMMY20` | Text Line for Additional Information | QTXT20 | — | CHAR | 20 | 0 |
| `DUMMY40` | Text Line for Additional Information | QTXT40 | — | CHAR | 40 | 0 |
| `QAUTH` | Authorization Group QM Basic Data | QMASTAUTH | TQ01D | CHAR | 8 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T001W` | `WERKS` |
| `TQ01D` | `QAUTH` |
| `TQ11` | `PRFQL` |
