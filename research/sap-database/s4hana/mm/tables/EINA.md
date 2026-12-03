# EINA — SAP S/4HANA 表结构

> The EINA table in SAP contains the general data for Purchasing Info Records (PIR). This table stores vendor and material-related information that is independent of a specific purchasing organization or plant.

- **字段总数**: 41
- **主键字段**: 2
- **所属模块**: MM 物料管理
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `INFNR` | Number of purchasing info record | CHAR | 10 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `INFNR` | Number of purchasing info record | CHAR | 10 | 0 | — | INFNR |
|  | `MATNR` | Material Number | CHAR | 40 | 0 | MARA | MATNR |
|  | `MATKL` | Material Group | CHAR | 9 | 0 | T023 | MATKL |
|  | `LIFNR` | Vendor's account number | CHAR | 10 | 0 | LFA1 | ELIFN |
|  | `LOEKZ` | Purchasing info: General data flagged for deletion | CHAR | 1 | 0 | — | ILOEA |
|  | `ERDAT` | Date on which the record was created | DATS | 8 | 0 | — | ERDAT |
|  | `ERNAM` | Name of Person Responsible for Creating the Object | CHAR | 12 | 0 | — | ERNAM |
|  | `TXZ01` | Short Text for Purchasing Info Record | CHAR | 40 | 0 | — | EINATX |
|  | `SORTL` | Sort Term for Non-Stock Info Records | CHAR | 10 | 0 | — | SORTI |
|  | `MEINS` | Purchase Order Unit of Measure | UNIT | 3 | 0 | T006 | BSTME |
|  | `UMREZ` | Numerator for Conversion of Order Unit to Base Unit | DEC | 5 | 0 | — | UMBSZ |
|  | `UMREN` | Denominator for Conversion of Order Unit to Base Unit | DEC | 5 | 0 | — | UMBSN |
|  | `IDNLF` | Material Number Used by Supplier | CHAR | 35 | 0 | — | IDNLF |
|  | `VERKF` | Salesperson Responsible in the Event of Queries | CHAR | 30 | 0 | — | VERKF |
|  | `TELF1` | Supplier's Telephone Number | CHAR | 16 | 0 | — | TELF0 |
|  | `MAHN1` | Number of Days for First Reminder/Expediter | DEC | 3 | 0 | — | MAHN1 |
|  | `MAHN2` | Number of Days for Second Reminder/Expediter | DEC | 3 | 0 | — | MAHN2 |
|  | `MAHN3` | Number of Days for Third Reminder/Expediter | DEC | 3 | 0 | — | MAHN3 |
|  | `URZNR` | Certificate Number | CHAR | 10 | 0 | — | URZNR |
|  | `URZDT` | Certificate of Origin Valid Until | DATS | 8 | 0 | — | URZDT |
|  | `URZLA` | Country/Region of Issue of Certificate of Origin | CHAR | 3 | 0 | T005 | ULAND |
|  | `URZTP` | Certificate Category | CHAR | 1 | 0 | T069 | URZTP |
|  | `URZZT` | Number | CHAR | 16 | 0 | — | URZZT |
|  | `LMEIN` | Base Unit of Measure | UNIT | 3 | 0 | T006 | MEINS |
|  | `REGIO` | Region (State, Province, County) | CHAR | 3 | 0 | T005S | REGIO |
|  | `VABME` | Variable Purchase Order Unit Active | CHAR | 1 | 0 | — | VABME |
|  | `LTSNR` | Supplier Subrange | CHAR | 6 | 0 | WYT1 | LTSNR |
|  | `LTSSF` | Sort Sequence Number | NUMC | 5 | 0 | — | LTSSF |
|  | `WGLIF` | Supplier Material Group | CHAR | 18 | 0 | — | WGLIF |
|  | `RUECK` | Return Agreement | CHAR | 2 | 0 | TWRV | W_RUECKNV |
|  | `LIFAB` | Available (Deliverable) From | DATS | 8 | 0 | — | LIFAB |
|  | `LIFBI` | Available (Deliverable) Until | DATS | 8 | 0 | — | LIFBI |
|  | `KOLIF` | Prior Supplier | CHAR | 10 | 0 | LFA1 | KOLIF |
|  | `ANZPU` | Number of Points | QUAN | 13 | 3 | — | ANZPU |
|  | `PUNEI` | Points Unit | UNIT | 3 | 0 | T006 | PUNEI |
|  | `RELIF` | Regular Supplier | CHAR | 1 | 0 | — | RELIF |
|  | `MFRNR` | Manufacturer | CHAR | 10 | 0 | — | MFRNR1 |
|  | `DUMMY_EINA_INCL_EEW_PS` | Data element for Inforecords extensibility | CHAR | 1 | 0 | — | EINA_INCL_EEW |
|  | `LASTCHANGEDATETIME` | UTC Time Stamp in Long Form (YYYYMMDDhhmmssmmmuuun) | DEC | 21 | 7 | — | TIMESTAMPL |
|  | `ISEOPBLOCKED` | Business Purpose Completed | CHAR | 1 | 0 | — | EOPBLOCKED |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T006` | `MEINS`, `LMEIN`, `PUNEI` |
| `LFA1` | `LIFNR`, `KOLIF` |
| `MARA` | `MATNR` |
| `T000` | `MANDT` |
| `T005` | `URZLA` |
| `T005S` | `REGIO` |
| `T023` | `MATKL` |
| `T069` | `URZTP` |
| `TWRV` | `RUECK` |
| `WYT1` | `LTSNR` |
