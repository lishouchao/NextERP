# ANLA — SAP ECC 表结构

- **字段总数**: 110
- **所属模块**: ECC fi-co
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | — | CLNT | 3 | 0 |
| `BUKRS` | Company Code | BUKRS | T093C | CHAR | 4 | 0 |
| `ANLN1` | Main Asset Number | ANLN1 | ANLH | CHAR | 12 | 0 |
| `ANLN2` | Asset Subnumber | ANLN2 | — | CHAR | 4 | 0 |
| `ANLKL` | Asset Class | ANLKL | ANKA | CHAR | 8 | 0 |
| `GEGST` | Technical asset number | GEGST | — | CHAR | 8 | 0 |
| `ANLAR` | Asset types | ANLAR | — | CHAR | 5 | 0 |
| `ERNAM` | Name of Person who Created the Object | ERNAM | — | CHAR | 12 | 0 |
| `ERDAT` | Date on Which Record Was Created | ERDAT | — | DATS | 8 | 0 |
| `AENAM` | Name of Person Who Changed Object | AENAM | — | CHAR | 12 | 0 |
| `AEDAT` | Changed on | AEDAT_ANLA | — | DATS | 8 | 0 |
| `XLOEV` | Indicator: Account marked for deletion? | XLOEV | — | CHAR | 1 | 0 |
| `XSPEB` | Indicator: Asset Locked to Acquisition Postings | XSPEB_ANLA | — | CHAR | 1 | 0 |
| `FELEI` | Screen layout for Asset Accounting | FELEI | — | CHAR | 4 | 0 |
| `KTOGR` | Account determination | KTOGR | T095A | CHAR | 8 | 0 |
| `XOPVW` | Asset under construct. with line item settlement | OPVWA | — | CHAR | 1 | 0 |
| `ANLTP` | Asset Category | ANLTP | — | NUMC | 1 | 0 |
| `ZUJHR` | Fiscal year in which first acquisition was posted | DZUJAHR | — | NUMC | 4 | 0 |
| `ZUPER` | Period in which first acquisition was posted | DZUPER | — | NUMC | 3 | 0 |
| `ZUGDT` | Asset value date of the first posting | DZUGDAT | — | DATS | 8 | 0 |
| `AKTIV` | Asset capitalization date | AKTIVD | — | DATS | 8 | 0 |
| `ABGDT` | Asset value date for the last retirement | ABGDAT | — | DATS | 8 | 0 |
| `DEAKT` | Deactivation date | DEAKT | — | DATS | 8 | 0 |
| `GPLAB` | Planned retirement date | GPLAB | — | DATS | 8 | 0 |
| `BSTDT` | Asset purchase order date | BSTDT | — | DATS | 8 | 0 |
| `ORD41` | Evaluation group 1 | ORD41 | T087 | CHAR | 4 | 0 |
| `ORD42` | Evaluation group 2 | ORD42 | T087 | CHAR | 4 | 0 |
| `ORD43` | Evaluation group 3 | ORD43 | T087 | CHAR | 4 | 0 |
| `ORD44` | Evaluation group 4 | ORD44 | T087 | CHAR | 4 | 0 |
| `ANLUE` | Asset super number | ANLUE | T087U | CHAR | 12 | 0 |
| `ZUAWA` | Key for sorting according to assignment numbers | DZUAWA | TZUN | CHAR | 3 | 0 |
| `ANEQK` | Indicator: Historical management | ANEQK | — | NUMC | 1 | 0 |
| `ANEQS` | Completeness indicator for the asset | ANEQS | — | NUMC | 1 | 0 |
| `LIFNR` | Account number of vendor (other key word) | AM_LIFNR | LFA1 | CHAR | 10 | 0 |
| `LAND1` | Asset's country of origin | AM_LAND1 | T005 | CHAR | 3 | 0 |
| `LIEFE` | Name of asset supplier | LIEFE | — | CHAR | 30 | 0 |
| `HERST` | Manufacturer of asset | HERST | — | CHAR | 30 | 0 |
| `EIGKZ` | Property indicator | EIGKZ | T097 | CHAR | 1 | 0 |
| `AIBN1` | Original asset that was transferred | AIBN1 | — | CHAR | 12 | 0 |
| `AIBN2` | Original asset that was transferred | AIBN2 | — | CHAR | 4 | 0 |
| `AIBDT` | Original acquisition date of AuC/ transferred asset | AIBDT | — | DATS | 8 | 0 |
| `URJHR` | Fiscal year of original acquisition | URJHR | — | NUMC | 4 | 0 |
| `URWRT` | Original acquisition value | URWRT | — | CURR | 13 | 2 |
| `ANTEI` | In-house production percentage | ANTEI | — | DEC | 5 | 2 |
| `PROJN` | Old: Project number : No longer used --> PS_POSNR | PROJN | — | CHAR | 16 | 0 |
| `EAUFN` | Investment Order | AM_AUFNR | — | CHAR | 12 | 0 |
| `MEINS` | Base Unit of Measure | MEINS | T006 | UNIT | 3 | 0 |
| `MENGE` | Quantity | AM_MENGE | — | QUAN | 13 | 3 |
| `TYPBZ` | Asset type name | TYPBZ_ANLA | — | CHAR | 15 | 0 |
| `IZWEK` | Reason for investment | IZWEK | T087I | CHAR | 2 | 0 |
| `INKEN` | Inventory indicator | INKEN | — | CHAR | 1 | 0 |
| `IVDAT` | Last inventory date | IVDAT_ANLA | — | DATS | 8 | 0 |
| `INVZU` | Supplementary inventory specifications | INVZU_ANLA | — | CHAR | 15 | 0 |
| `VMGLI` | Property classification key | VMGLI | T092 | CHAR | 4 | 0 |
| `XVRMW` | Manual net worth tax value | XVRMW | — | CHAR | 1 | 0 |
| `WRTMA` | Manual net worth tax value | WRTMA | — | CURR | 13 | 2 |
| `EHWRT` | Assessed value | EHWRT | — | CURR | 13 | 2 |
| `AUFLA` | Date of conveyance | AUFLA_ANLA | — | DATS | 8 | 0 |
| `EHWZU` | Date of last notice of assessment | EHWZU_ANLA | — | DATS | 8 | 0 |
| `EHWNR` | Tax number of the notice of assessment | EHWNR_ANLA | — | CHAR | 16 | 0 |
| `GRUVO` | Land Register of | GRUVO_ANLA | — | DATS | 8 | 0 |
| `GREIN` | Land register entry on | GREIN_ANLA | — | DATS | 8 | 0 |
| `GRBND` | Land register volume | GRBND_ANLA | — | CHAR | 5 | 0 |
| `GRBLT` | Land register page | GRBLT_ANLA | — | CHAR | 5 | 0 |
| `GRLFD` | Land register entry: Sequence number | GRLFD_ANLA | — | CHAR | 4 | 0 |
| `FLURK` | Land register map number | FLURK_ANLA | — | CHAR | 4 | 0 |
| `FLURN` | Plot number | FLURN_ANLA | — | CHAR | 10 | 0 |
| `FIAMT` | Local tax office | FIAMT | — | CHAR | 25 | 0 |
| `STADT` | Municipality | ORT01_ANLA | — | CHAR | 25 | 0 |
| `GRUND` | Reason for manual valuation of net assets | GRUND | T098 | CHAR | 3 | 0 |
| `FEINS` | Area unit | FEINS | T006 | UNIT | 3 | 0 |
| `GRUFL` | Surface area | GRUFL | — | QUAN | 13 | 3 |
| `INVNR` | Inventory number | INVNR_ANLA | — | CHAR | 25 | 0 |
| `VBUND` | Company ID of trading partner | RASSC | T880 | CHAR | 6 | 0 |
| `SPRAS` | Language Key | SPRAS | T002 | LANG | 1 | 0 |
| `TXT50` | Asset description | TXA50_ANLT | — | CHAR | 50 | 0 |
| `TXA50` | Additional asset description | TXA50_MORE | — | CHAR | 50 | 0 |
| `XLTXID` | Indicator: Long text active | XLTXID | — | CHAR | 1 | 0 |
| `XVERID` | Long text indicator:Property values | XVERID | — | CHAR | 1 | 0 |
| `XTCHID` | Indicator: Technical view long text | XTCHID | — | CHAR | 1 | 0 |
| `XKALID` | Indicator: Long text active | XKALID | — | CHAR | 1 | 0 |
| `XHERID` | Indicator: Long text for manufacturer/origin | XHERID | — | CHAR | 1 | 0 |
| `XLEAID` | Indicator: Leasing data long text | XLEAID | — | CHAR | 1 | 0 |
| `LEAFI` | Leasing company | LEAFI | LFA1 | CHAR | 10 | 0 |
| `LVDAT` | Leasing agreement date | LVDAT | — | DATS | 8 | 0 |
| `LKDAT` | Leasing agreement notice date | LKDAT | — | DATS | 8 | 0 |
| `LEABG` | Lease start date | LEABG | — | DATS | 8 | 0 |
| `LEJAR` | Length of lease in years | LEJAR | — | NUMC | 3 | 0 |
| `LEPER` | Length of lease in periods | LEPER | — | NUMC | 3 | 0 |
| `LRYTH` | Lease payment cycle | LRYTH | — | NUMC | 3 | 0 |
| `LEGEB` | Periodic lease payment paid to leasing company/lessor | LEGEB | — | CURR | 13 | 2 |
| `LBASW` | Leasing base value as new | LBASW | — | CURR | 13 | 2 |
| `LKAUF` | Leased asset purchase price | LKAUF | — | CURR | 13 | 2 |
| `LMZIN` | Leasing monthly interest rate (Capital Lease) | LMZIN | — | DEC | 7 | 4 |
| `LZINS` | Leasing interest rate (capital lease) | LZINS | — | DEC | 7 | 4 |
| `LTZBW` | Posting date of the last lease payment | LTZBW | — | DATS | 8 | 0 |
| `LKUZA` | Total of posted leasing payments | LKUZA | — | CURR | 13 | 2 |
| `LKUZI` | Total leasing interest posted | LKUZI | — | CURR | 13 | 2 |
| `LLAVB` | Total of long-term leasing liability | LLAVB | — | CURR | 13 | 2 |
| `LEANZ` | Number of lease payments | LEANZ | — | DEC | 5 | 0 |
| `LVTNR` | Leasing agreement number | LVTNR | — | CHAR | 15 | 0 |
| `LETXT` | Leasing data text | LETXT | — | CHAR | 50 | 0 |
| `XAKTIV` | Indicator: Capitalize fixed asset | XAKTIV | — | CHAR | 1 | 0 |
| `ANUPD` | Indicator: Type of change to table | ANUPD | — | CHAR | 1 | 0 |
| `LBLNR` | No. of last document with which posting to asset was made | LBLNR | — | CHAR | 10 | 0 |
| `XV0DT` | Change date: View 0 | XV0DT | — | DATS | 8 | 0 |
| `XV0NM` | Name of person in charge, who changed View0 | XV0NM | — | CHAR | 12 | 0 |
| `XV1DT` | Change date: View 1 | XV1DT | — | DATS | 8 | 0 |
| `XV1NM` | Name of person in charge, who changed view 1 | XV1NM | — | CHAR | 12 | 0 |
| `XV2DT` | Change date: View 2 | XV2DT | — | DATS | 8 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T087` | `ORD41`, `ORD42`, `ORD43`, `ORD44` |
| `LFA1` | `LIFNR`, `LEAFI` |
| `T006` | `MEINS`, `FEINS` |
| `ANKA` | `ANLKL` |
| `ANLH` | `ANLN1` |
| `T002` | `SPRAS` |
| `T005` | `LAND1` |
| `T087I` | `IZWEK` |
| `T087U` | `ANLUE` |
| `T092` | `VMGLI` |
| `T093C` | `BUKRS` |
| `T095A` | `KTOGR` |
| `T097` | `EIGKZ` |
| `T098` | `GRUND` |
| `T880` | `VBUND` |
| `TZUN` | `ZUAWA` |
