# VBFA — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table VBFA.

- **字段总数**: 43
- **主键字段**: 2
- **所属模块**: ECC sd
- **数据来源**: datapanda.eu（公开 DDIC 参考）
- **备注**: leanx 无此表字段页，字段结构回填自 datapanda（S/4 口径，跨版本大概率一致，需以 SE11 为准）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `RUUID` | SD Unique Document Relationship Identification | RAW | 16 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `RUUID` | SD Unique Document Relationship Identification | RAW | 16 | 0 | — | SD_DOC_REL_UUID |
|  | `VBELV` | Preceding sales and distribution document | CHAR | 10 | 0 | — | VBELN_VON |
|  | `POSNV` | Preceding Item of an SD Document | NUMC | 6 | 0 | — | POSNR_VON |
|  | `VBELN` | Subsequent Sales and Distribution Document | CHAR | 10 | 0 | — | VBELN_NACH |
|  | `POSNN` | Subsequent Item of an SD Document | NUMC | 6 | 0 | — | POSNR_NACH |
|  | `VBTYP_N` | Document Category of Subsequent Document | CHAR | 4 | 0 | — | VBTYPL_N |
|  | `RFMNG` | Referenced quantity in base unit of measure | QUAN | 15 | 3 | — | RFMNG |
|  | `MEINS` | Base Unit of Measure | UNIT | 3 | 0 | T006 | MEINS |
|  | `RFWRT` | Reference Value | CURR | 15 | 2 | — | RFWRT |
|  | `WAERS` | Statistics currency | CUKY | 5 | 0 | TCURC | WAERS_V |
|  | `VBTYP_V` | Document Category of Preceding SD Document | CHAR | 4 | 0 | — | VBTYPL_V |
|  | `PLMIN` | Quantity is calculated positively, negatively or not at all | CHAR | 1 | 0 | — | PLMIN |
|  | `TAQUI` | ID: MM-WM Transfer Order Confirmed | CHAR | 1 | 0 | — | TAQUI |
|  | `ERDAT` | Date on which the record was created | DATS | 8 | 0 | — | ERDAT |
|  | `ERZET` | Entry time | TIMS | 6 | 0 | — | ERZET |
|  | `MATNR` | Material Number | CHAR | 40 | 0 | MARA | MATNR |
|  | `BWART` | Movement type (inventory management) | CHAR | 3 | 0 | T156 | BWART |
|  | `BDART` | Requirement type | CHAR | 2 | 0 | — | BDART |
|  | `PLART` | Planning type | CHAR | 1 | 0 | — | PLART |
|  | `LGNUM` | Warehouse Number / Warehouse Complex | CHAR | 3 | 0 | T300 | LGNUM |
|  | `AEDAT` | Last Changed On | DATS | 8 | 0 | — | AEDAT |
|  | `FKTYP` | Billing Category | CHAR | 1 | 0 | — | FKTYP |
|  | `BRGEW` | Gross weight | QUAN | 15 | 3 | — | BRGEW_15 |
|  | `GEWEI` | Weight Unit | UNIT | 3 | 0 | — | GEWEI |
|  | `VOLUM` | Volume | QUAN | 15 | 3 | — | VOLUM_15 |
|  | `VOLEH` | Volume unit | UNIT | 3 | 0 | — | VOLEH |
|  | `FPLNR` | Billing plan number / invoicing plan number | CHAR | 10 | 0 | FPLA | FPLNR |
|  | `FPLTR` | Item for billing plan/invoice plan/payment cards | NUMC | 6 | 0 | — | FPLTR |
|  | `RFMNG_FLO` | Referenced quantity in sales unit (float) | FLTP | 16 | 16 | — | RFMNG_FLTV |
|  | `RFMNG_FLT` | Referenced quantity in base unit of measure (float) | FLTP | 16 | 16 | — | RFMNG_FLT |
|  | `VRKME` | Sales unit | UNIT | 3 | 0 | T006 | VRKME |
|  | `ABGES` | Guaranteed (factor between 0 and 1) | FLTP | 16 | 16 | — | ABGES_CM |
|  | `SOBKZ` | Special Stock Indicator | CHAR | 1 | 0 | — | SOBKZ |
|  | `SONUM` | Special Stock Number | CHAR | 16 | 0 | — | LVS_SONUM |
|  | `KZBEF` | Indicator Inventory Management active | CHAR | 1 | 0 | — | LVS_KZBEF |
|  | `NTGEW` | Net weight | QUAN | 13 | 3 | — | NTGEW |
|  | `LOGSYS` | Logical system | CHAR | 10 | 0 | TBDLS | LOGSYS |
|  | `WBSTA` | Goods Movement Status (Item) | CHAR | 1 | 0 | — | WBSTA |
|  | `CMETH` | Quantity Conversion Method | CHAR | 1 | 0 | — | OIB_CMETH |
|  | `MJAHR` | Material Document Year | NUMC | 4 | 0 | — | MJAHR |
|  | `STUFE` | Level of the document flow record | NUMC | 2 | 0 | — | STUFE_VBFA |
|  | `_DATAAGING` | Data Filter Value for Data Aging | DATS | 8 | 0 | — | DATA_TEMPERATURE |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T006` | `MEINS`, `VRKME` |
| `FPLA` | `FPLNR` |
| `MARA` | `MATNR` |
| `T000` | `MANDT` |
| `T156` | `BWART` |
| `T300` | `LGNUM` |
| `TBDLS` | `LOGSYS` |
| `TCURC` | `WAERS` |
