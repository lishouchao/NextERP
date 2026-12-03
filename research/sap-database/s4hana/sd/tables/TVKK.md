# TVKK — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table TVKK.

- **字段总数**: 42
- **主键字段**: 2
- **所属模块**: SD 销售与分销
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `KTAAR` | Sales Activity Type for Sales Support | CHAR | 4 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `KTAAR` | Sales Activity Type for Sales Support | CHAR | 4 | 0 | — | KTAAR |
|  | `KOPGR` | Screen sequence group for document header & item | CHAR | 4 | 0 | TVHB | BIFGR |
|  | `UEVOR` | Proposal for Fcode on the overview screen | CHAR | 20 | 0 | — | UEVOR_KA |
|  | `NUMKE` | Number Range of Internal Number Assignment | CHAR | 2 | 0 | — | NUMKI |
|  | `PARGR` | Partner Determination Procedure | CHAR | 4 | 0 | TVPG | PARGR |
|  | `VBTYP` | SD Document Category | CHAR | 4 | 0 | — | VBTYPL |
|  | `VBOBJ` | SD document object | CHAR | 1 | 0 | — | VBOBJ |
|  | `TRVOG` | Transaction Group | CHAR | 1 | 0 | — | TRVOG |
|  | `KAPPL` | Application for output conditions | CHAR | 2 | 0 | T681A | NA_KAPPL |
|  | `KSCHL` | Output Type | CHAR | 4 | 0 | — | NA_KSCHL |
|  | `KALSM` | Output determination procedure | CHAR | 6 | 0 | T683 | KALSMB |
|  | `DATVO` | Proposed End Date for the Validity Period | CHAR | 1 | 0 | — | DATVO |
|  | `TXTGR` | Text Determination Procedure | CHAR | 2 | 0 | TTXG | TXTGR |
|  | `AFART` | Inquiry type for sales activities | CHAR | 4 | 0 | TVAK | KTA_AFART |
|  | `AGART` | Quotation type for sales activities | CHAR | 4 | 0 | TVAK | KTA_AGART |
|  | `AUART` | Sales order type for sales activities | CHAR | 4 | 0 | TVAK | KTA_AUART |
|  | `GUART` | Credit memo type for sales activities | CHAR | 4 | 0 | TVAK | KTA_GUART |
|  | `LAART` | Debit memo type for sales activities | CHAR | 4 | 0 | TVAK | KTA_LAART |
|  | `REART` | Returns type for sales activities | CHAR | 4 | 0 | TVAK | KTA_REART |
|  | `SOART` | Sales document type for sales activities | CHAR | 4 | 0 | TVAK | KTA_SOART |
|  | `KTAOR` | Organizational data required for sales activites | CHAR | 1 | 0 | — | KTAOR |
|  | `BEZOB` | Reference Mandatory | CHAR | 1 | 0 | — | BEZOB |
|  | `KWIVO` | Indicator for mandatory follow-up sales activity | CHAR | 1 | 0 | — | KWIVO |
|  | `KTAFK` | Type of follow-up activity | CHAR | 4 | 0 | TVKK | KTAFK |
|  | `AUMA1` | Order type for sample enclosure for direct mailing campaign | CHAR | 4 | 0 | TVAK | KTA_AUMA1 |
|  | `AUMA2` | Order type for enclosures for a direct mailing campaign | CHAR | 4 | 0 | TVAK | KTA_AUMA2 |
|  | `KPAFK` | Partner function for follow-up sales activity | CHAR | 2 | 0 | TPAR | KPAFK |
|  | `STGRU` | Sales activity status group | NUMC | 3 | 0 | TVC6 | STGRU_CAS |
|  | `FEHGR` | Incompleteness Procedure for Sales Document | CHAR | 2 | 0 | TVUV | FEHGR |
|  | `DIAFE` | Dialog message for incompletion | CHAR | 1 | 0 | — | DIAUV |
|  | `NUMADR` | Number Range of Internal Number Assignment | CHAR | 2 | 0 | — | NUMKI |
|  | `AR_OBJECT` | Document type | CHAR | 10 | 0 | TOADV | SAEOBJART |
|  | `TXT_KONSE` | Text entered in document | CHAR | 1 | 0 | — | TXT_KONSE |
|  | `EXCLUDE_FC` | Exclusion of Fcodes that lead to CREATE->EDIT | CHAR | 1 | 0 | — | EXCLUDE_FC |
|  | `STGKK` | Statistics grp for sales activity processing in order header | CHAR | 2 | 0 | TKSF | STGKK |
|  | `DIRECTION` | Direction of sales activity: Inbound / outbound | CHAR | 1 | 0 | — | ACT_DIRECTION |
|  | `PA_PLTYPE` | Potential planning: Planning hierarchy type | CHAR | 11 | 0 | T445P | CASPA_PLTYPE |
|  | `KALE` | Maintain appointments in calendar | CHAR | 1 | 0 | — | KALE |
|  | `FOLLOW_UP_PREF` | CAS: Identify preferred follow-up action | CHAR | 4 | 0 | — | FOLLOW_UP_PREFERENCE |
|  | `KTAAR_CLASS` | CAS: Classify sales activity types | CHAR | 1 | 0 | — | KTAAR_CLASS |
|  | `ABPATTERN` | Action box pattern | NUMC | 4 | 0 | TVC_FOLLOW_UP | CAS_ABPATTERN |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `TVAK` | `AFART`, `AGART`, `AUART`, `GUART`, `LAART`, `REART`, `SOART`, `AUMA1` 等 9 个 |
| `T000` | `MANDT` |
| `T445P` | `PA_PLTYPE` |
| `T681A` | `KAPPL` |
| `T683` | `KALSM` |
| `TKSF` | `STGKK` |
| `TOADV` | `AR_OBJECT` |
| `TPAR` | `KPAFK` |
| `TTXG` | `TXTGR` |
| `TVC6` | `STGRU` |
| `TVC_FOLLOW_UP` | `ABPATTERN` |
| `TVHB` | `KOPGR` |
| `TVKK` | `KTAFK` |
| `TVPG` | `PARGR` |
| `TVUV` | `FEHGR` |
