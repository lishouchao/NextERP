# EQSE — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table EQSE.

- **字段总数**: 22
- **主键字段**: 2
- **所属模块**: PM 工厂维护
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `EQSNR` | EQSE Number | CHAR | 18 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `EQSNR` | EQSE Number | CHAR | 18 | 0 | — | EQSNR |
|  | `MATNR` | Material Number | CHAR | 40 | 0 | MARA | MATNR |
|  | `SERNR` | Serial Number | CHAR | 18 | 0 | — | GERNR |
|  | `ERNAM` | Name of Person Responsible for Creating the Object | CHAR | 12 | 0 | — | ERNAM |
|  | `ERDAT` | Date on which the record was created | DATS | 8 | 0 | — | ERDAT |
|  | `AENAM` | Name of Person Who Changed Object | CHAR | 12 | 0 | — | AENAM |
|  | `AEDAT` | Last Changed On | DATS | 8 | 0 | — | AEDAT |
|  | `EQUNR` | Equipment Number | CHAR | 18 | 0 | EQUI | EQUNR |
|  | `STATUS` | Status of Serial Number Managment | CHAR | 1 | 0 | — | SERSTATUS |
|  | `WERK` | Plant | CHAR | 4 | 0 | T001W | WERKS_D |
|  | `LAGER` | Storage location | CHAR | 4 | 0 | T001L | LGORT_D |
|  | `CHARGE` | Batch Number | CHAR | 10 | 0 | MCHA | CHARG_D |
|  | `KUNDE` | Customer to Whom Serial Number was Delivered | CHAR | 10 | 0 | KNA1 | KUNDSE |
|  | `SDBELN` | Delivery | CHAR | 10 | 0 | * | VBELN_VL |
|  | `WABELN` | Number of Material Document | CHAR | 10 | 0 | — | MBLNR |
|  | `BLART` | Document Type | CHAR | 2 | 0 | T003 | BLART |
|  | `HEQSNR` | Main Serial Number | CHAR | 18 | 0 | EQSE | HEQSNR |
|  | `HSNPOS` | Item in Superior Serial Number | CHAR | 4 | 0 | — | HSNPOS |
|  | `HMATNR` | Material of Superior Serial Number | CHAR | 40 | 0 | MARA | HMATNR |
|  | `REVLV` | Revision Level | CHAR | 2 | 0 | — | REVLV |
|  | `OBJNR` | Object number | CHAR | 22 | 0 | * | J_OBJNR |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `MARA` | `MATNR`, `HMATNR` |
| `EQSE` | `HEQSNR` |
| `EQUI` | `EQUNR` |
| `KNA1` | `KUNDE` |
| `MCHA` | `CHARGE` |
| `T000` | `MANDT` |
| `T001L` | `LAGER` |
| `T001W` | `WERK` |
| `T003` | `BLART` |
