# TVKK — SAP ECC 表结构

- **字段总数**: 45
- **所属模块**: ECC sd
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `KTAAR` | Sales Activity Type for Sales Support | KTAAR | — | CHAR | 4 | 0 |
| `KOPGR` | Screen sequence group for document header & item | BIFGR | TVHB | CHAR | 4 | 0 |
| `UEVOR` | Proposal for Fcode on the overview screen | UEVOR_KA | — | CHAR | 20 | 0 |
| `NUMKE` | Number range in the case of internal number assignment | NUMKI | — | CHAR | 2 | 0 |
| `PARGR` | Partner Determination Procedure | PARGR | TVPG | CHAR | 4 | 0 |
| `VBTYP` | SD document category | VBTYP | — | CHAR | 1 | 0 |
| `VBOBJ` | SD document object | VBOBJ | — | CHAR | 1 | 0 |
| `TRVOG` | Transaction group | TRVOG | — | CHAR | 1 | 0 |
| `KAPPL` | Application for output conditions | NA_KAPPL | T681A | CHAR | 2 | 0 |
| `KSCHL` | Output Type | NA_KSCHL | — | CHAR | 4 | 0 |
| `KALSM` | Output determination procedure | KALSMB | T683 | CHAR | 6 | 0 |
| `DATVO` | Date proposed as valid-to date | DATVO | — | CHAR | 1 | 0 |
| `TXTGR` | Text determination procedure | TXTGR | TTXG | CHAR | 2 | 0 |
| `AFART` | Inquiry type for sales activities | KTA_AFART | TVAK | CHAR | 4 | 0 |
| `AGART` | Quotation type for sales activities | KTA_AGART | TVAK | CHAR | 4 | 0 |
| `AUART` | Sales order type for sales activities | KTA_AUART | TVAK | CHAR | 4 | 0 |
| `GUART` | Credit memo type for sales activities | KTA_GUART | TVAK | CHAR | 4 | 0 |
| `LAART` | Debit memo type for sales activities | KTA_LAART | TVAK | CHAR | 4 | 0 |
| `REART` | Returns type for sales activities | KTA_REART | TVAK | CHAR | 4 | 0 |
| `SOART` | Sales document type for sales activities | KTA_SOART | TVAK | CHAR | 4 | 0 |
| `KTAOR` | Organizational data required for sales activites | KTAOR | — | CHAR | 1 | 0 |
| `BEZOB` | Reference mandatory | BEZOB | — | CHAR | 1 | 0 |
| `KWIVO` | Indicator for mandatory follow-up sales activity | KWIVO | — | CHAR | 1 | 0 |
| `KTAFK` | Type of follow-up activity | KTAFK | TVKK | CHAR | 4 | 0 |
| `AUMA1` | Order type for sample enclosure for direct mailing campaign | KTA_AUMA1 | TVAK | CHAR | 4 | 0 |
| `AUMA2` | Order type for enclosures for a direct mailing campaign | KTA_AUMA2 | TVAK | CHAR | 4 | 0 |
| `KPAFK` | Partner function for follow-up sales activity | KPAFK | TPAR | CHAR | 2 | 0 |
| `STGRU` | Sales activity status group | STGRU_CAS | TVC6 | NUMC | 3 | 0 |
| `FEHGR` | Incompletion procedure for sales document | FEHGR | TVUV | CHAR | 2 | 0 |
| `DIAFE` | Dialog message for incompletion | DIAUV | — | CHAR | 1 | 0 |
| `NUMADR` | Number range in the case of internal number assignment | NUMKI | — | CHAR | 2 | 0 |
| `AR_OBJECT` | Document type | SAEOBJART | TOADV | CHAR | 10 | 0 |
| `TXT_KONSE` | Text entered in document | TXT_KONSE | — | CHAR | 1 | 0 |
| `EXCLUDE_FC` | Exclusion of Fcodes that lead to CREATE->EDIT | EXCLUDE_FC | — | CHAR | 1 | 0 |
| `STGKK` | Statistics grp for sales activity processing in order header | STGKK | TKSF | CHAR | 2 | 0 |
| `DIRECTION` | Direction of sales activity: Inbound / outbound | ACT_DIRECTION | — | CHAR | 1 | 0 |
| `PA_PLTYPE` | Potential planning: Planning hierarchy type | CASPA_PLTYPE | T445P | CHAR | 11 | 0 |
| `KALE` | Maintain appointments in calendar | KALE | — | CHAR | 1 | 0 |
| `FOLLOW_UP_PREF` | CAS: Identify preferred follow-up action | FOLLOW_UP_PREFERENCE | — | CHAR | 4 | 0 |
| `KTAAR_CLASS` | CAS: Classify sales activity types | KTAAR_CLASS | — | CHAR | 1 | 0 |
| `ABPATTERN` | Action box pattern | CAS_ABPATTERN | TVC_FOLLOW_UP | NUMC | 4 | 0 |
| `ISP_KAPPL` | Application for output conditions | NA_KAPPL | T681A | CHAR | 2 | 0 |
| `ISP_KSCHL` | Output Type | NA_KSCHL | — | CHAR | 4 | 0 |
| `ISP_KALSM` | Output determination procedure | KALSMB | T683 | CHAR | 6 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `TVAK` | `AFART`, `AGART`, `AUART`, `GUART`, `LAART`, `REART` 等 9 个 |
| `T681A` | `KAPPL`, `ISP_KAPPL` |
| `T683` | `KALSM`, `ISP_KALSM` |
| `T000` | `MANDT` |
| `T445P` | `PA_PLTYPE` |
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
