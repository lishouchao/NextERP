# EQSE — SAP ECC 表结构

- **字段总数**: 22
- **所属模块**: ECC pm
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `EQSNR` | EQSE Number | EQSNR | — | CHAR | 18 | 0 |
| `MATNR` | Material Number | MATNR | MARA | CHAR | 18 | 0 |
| `SERNR` | Serial Number | GERNR | — | CHAR | 18 | 0 |
| `ERNAM` | Name of Person who Created the Object | ERNAM | — | CHAR | 12 | 0 |
| `ERDAT` | Date on Which Record Was Created | ERDAT | — | DATS | 8 | 0 |
| `AENAM` | Name of Person Who Changed Object | AENAM | — | CHAR | 12 | 0 |
| `AEDAT` | Changed On | AEDAT | — | DATS | 8 | 0 |
| `EQUNR` | Equipment Number | EQUNR | EQUI | CHAR | 18 | 0 |
| `STATUS` | Status of Serial Number Managment | SERSTATUS | — | CHAR | 1 | 0 |
| `WERK` | Plant | WERKS_D | T001W | CHAR | 4 | 0 |
| `LAGER` | Storage Location | LGORT_D | T001L | CHAR | 4 | 0 |
| `CHARGE` | Batch Number | CHARG_D | MCHA | CHAR | 10 | 0 |
| `KUNDE` | Customer to Whom Serial Number was Delivered | KUNDSE | KNA1 | CHAR | 10 | 0 |
| `SDBELN` | Delivery | VBELN_VL | VBUK | CHAR | 10 | 0 |
| `WABELN` | Number of Material Document | MBLNR | — | CHAR | 10 | 0 |
| `BLART` | Document Type | BLART | T003 | CHAR | 2 | 0 |
| `HEQSNR` | Main Serial Number | HEQSNR | EQSE | CHAR | 18 | 0 |
| `HSNPOS` | Item in Superior Serial Number | HSNPOS | — | CHAR | 4 | 0 |
| `HMATNR` | Material of Superior Serial Number | HMATNR | MARA | CHAR | 18 | 0 |
| `REVLV` | Revision Level | REVLV | — | CHAR | 2 | 0 |
| `OBJNR` | Object number | J_OBJNR | — | CHAR | 22 | 0 |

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
| `VBUK` | `SDBELN` |
