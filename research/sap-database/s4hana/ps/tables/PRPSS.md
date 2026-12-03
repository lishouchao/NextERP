# PRPSS — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table PRPSS.

- **字段总数**: 92
- **主键字段**: 2
- **所属模块**: PS 项目系统
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `PSPNR` | Std WBS: Internal project item number (w/exit on ID) | NUMC | 8 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `PSPNR` | Std WBS: Internal project item number (w/exit on ID) | NUMC | 8 | 0 | — | PS_SPSNR |
|  | `POSID` | WBS element in standard project | CHAR | 24 | 0 | — | PS_SPSID |
|  | `POST1` | PS: Short description (1st text line) | CHAR | 40 | 0 | — | PS_POST1 |
|  | `OBJNR` | Object number | CHAR | 22 | 0 | ONR00 | J_OBJNR |
|  | `PSPHI` | Current number for standard project | NUMC | 8 | 0 | PROJS | PS_ISPSP |
|  | `POSKI` | WBS element short identification | CHAR | 16 | 0 | — | PS_POSKI |
|  | `ERNAM` | Name of Person Responsible for Creating the Object | CHAR | 12 | 0 | — | ERNAM |
|  | `ERDAT` | Date on which the record was created | DATS | 8 | 0 | — | ERDAT |
|  | `AENAM` | Name of Person Who Changed Object | CHAR | 12 | 0 | — | AENAM |
|  | `AEDAT` | Date on which object was last changed | DATS | 8 | 0 | — | UPDAT |
|  | `VERNR` | Number of the Responsible Person (Project Manager) | NUMC | 8 | 0 | TCJ04 | PS_VERNR |
|  | `VERNA` | Name of responsible person (Project manager) | CHAR | 25 | 0 | — | PS_VERNA |
|  | `ASTNR` | Applicant number | NUMC | 8 | 0 | TCJ05 | PS_ASTNR |
|  | `ASTNA` | Applicant | CHAR | 25 | 0 | — | PS_ASTNA |
|  | `PBUKR` | Company code for WBS element | CHAR | 4 | 0 | T001 | PS_PBUKR |
|  | `PGSBR` | Business area for WBS element | CHAR | 4 | 0 | TGSB | PS_PGSBR |
|  | `PKOKR` | Controlling area for WBS element | CHAR | 4 | 0 | TKA01 | PS_PKOKR |
|  | `PRCTR` | Profit Center | CHAR | 10 | 0 | * | PRCTR |
|  | `PRART` | Project Type | CHAR | 2 | 0 | TCJ1 | PS_PRART |
|  | `STUFE` | Level in Project Hierarchy | INT1 | 3 | 0 | — | PS_STUFE |
|  | `PLAKZ` | Indicator: Planning element | CHAR | 1 | 0 | — | PS_PLAKZ |
|  | `BELKZ` | Indicator: Account assignment element | CHAR | 1 | 0 | — | PS_BELKZ |
|  | `FAKKZ` | Indicator: Billing element | CHAR | 1 | 0 | — | PS_FAKKZ |
|  | `NPFAZ` | Relationship of network activity to production order | CHAR | 1 | 0 | — | PS_NPFAR |
|  | `ZUORD` | Network assignment | NUMC | 1 | 0 | — | PS_ZUORD |
|  | `TRMEQ` | Indicator: WBS dates detailed by activity dates | CHAR | 1 | 0 | — | PS_TRMEQ |
|  | `KVEWE` | Usage of the condition table | CHAR | 1 | 0 | T681V | KVEWE |
|  | `KAPPL` | Application | CHAR | 2 | 0 | T681A | KAPPL |
|  | `KALSM` | Costing Sheet | CHAR | 6 | 0 | T683 | AUFKALSM |
|  | `ZSCHL` | Overhead key | CHAR | 6 | 0 | — | AUFZSCHL |
|  | `ABGSL` | Results Analysis Key | CHAR | 6 | 0 | TKKAA | ABGR_SCHL |
|  | `AKOKR` | Controlling area of requesting cost center | CHAR | 4 | 0 | TKA01 | PS_AKOKR |
|  | `AKSTL` | Requesting cost center | CHAR | 10 | 0 | CSKS | PS_AKSTL |
|  | `FKOKR` | Responsible Cost Center Controlling Area | CHAR | 4 | 0 | TKA01 | PS_FKOKR |
|  | `FKSTL` | Responsible Cost Center | CHAR | 10 | 0 | CSKS | PS_FKSTL |
|  | `FABKL` | Factory calendar key | CHAR | 2 | 0 | TFACD | FABKL |
|  | `PSPRI` | Project priority | CHAR | 1 | 0 | — | PS_PRIOR |
|  | `EQUNR` | Equipment Number | CHAR | 18 | 0 | EQUI | EQUNR |
|  | `TPLNR` | Functional Location | CHAR | 30 | 0 | IFLOT | TPLNR |
|  | `PWPOS` | WBS element currency | CUKY | 5 | 0 | TCURC | PS_PWPOS |
|  | `WERKS` | Plant | CHAR | 4 | 0 | T001W | WERKS_D |
|  | `TXTSP` | Language Key | LANG | 1 | 0 | T002 | SPRAS |
|  | `SLWID` | Key word ID for user-defined fields | CHAR | 7 | 0 | TCN00 | SLWID |
|  | `USR00` | 1st user field for 20 characters - WBS element- | CHAR | 20 | 0 | — | USR00PRPS |
|  | `USR01` | 2nd user field 20 digits - WBS element | CHAR | 20 | 0 | — | USR01PRPS |
|  | `USR02` | 3rd user-defined field 10 digits -WBS element | CHAR | 10 | 0 | — | USR02PRPS |
|  | `USR03` | 4th user-defined field 10 digits -WBS element | CHAR | 10 | 0 | — | USR03PRPS |
|  | `USR04` | 1st user-defined field for quantity(length 10,3) WBS element | QUAN | 13 | 3 | — | USR04PRPS |
|  | `USE04` | 1st user defined field for quantity field unit - WBS element | UNIT | 3 | 0 | T006 | USE04PRPS |
|  | `USR05` | 2nd use field for quantity (length 10,3) WBS element | QUAN | 13 | 3 | — | USR05PRPS |
|  | `USE05` | 2nd user defined field for quantity field unit - WBS element | UNIT | 3 | 0 | T006 | USE05PRPS |
|  | `USR06` | 1st user field for values (length 10,3) WBS element | CURR | 13 | 3 | — | USR06PRPS |
|  | `USE06` | 1st user defined field for value field unit - WBS element | CUKY | 5 | 0 | TCURC | USE06PRPS |
|  | `USR07` | 2nd user field for values (length 10,3) -WBS element | CURR | 13 | 3 | — | USR07PRPS |
|  | `USE07` | 2nd user defined field for value field unit - WBS element | CUKY | 5 | 0 | TCURC | USE07PRPS |
|  | `USR08` | 1st user field for date -WBS element | DATS | 8 | 0 | — | USR08PRPS |
|  | `USR09` | 2nd user field for date -WBS element | DATS | 8 | 0 | — | USR09PRPS |
|  | `USR10` | 1st user field for 'Ind. for evaluations' WBS elem. | CHAR | 1 | 0 | — | USR10PRPS |
|  | `USR11` | 2nd user field for 'Indicator for eval.s' WBS elemnt | CHAR | 1 | 0 | — | USR11PRPS |
|  | `KOSTL` | Cost center to which costs are actually posted | CHAR | 10 | 0 | CSKS | PS_KOSTL |
|  | `KTRG` | Cost Object | CHAR | 12 | 0 | CKPH | KSTRG |
|  | `BERST` | Authorization key for project master data | CHAR | 16 | 0 | — | PS_BERST |
|  | `BERTR` | Authorization key for project dates (WBS) | CHAR | 16 | 0 | — | PS_BERTR |
|  | `BERKO` | Authorization key for costs and revenues | CHAR | 16 | 0 | — | PS_BERKO |
|  | `BERBU` | Authorization key for project budget | CHAR | 16 | 0 | — | PS_BERBU |
|  | `CLASF` | Indicator: WBS element used in project summarization | CHAR | 1 | 0 | — | PS_CLASF |
|  | `SPSNR` | Std WBS: Internal project item number (w/exit on ID) | NUMC | 8 | 0 | * | PS_SPSNR |
|  | `SCOPE` | Object Class | CHAR | 2 | 0 | — | SCOPE_CV |
|  | `XSTAT` | Statistical WBS element | CHAR | 1 | 0 | — | PS_XSTAT |
|  | `TXJCD` | Tax Jurisdiction | CHAR | 15 | 0 | TTXJ | TXJCD |
|  | `ZSCHM` | Interest Profile for Project/Order Interest Calculation | CHAR | 7 | 0 | TPI01 | PS_ZSCHM |
|  | `IMPRF` | Investment Measure Profile | CHAR | 6 | 0 | TAPRF | IM_PROFIL |
|  | `EVGEW` | Aggregation weight for POC (PS progress) | DEC | 8 | 0 | — | EV_WEIGHTD |
|  | `AENNR` | Change Number | CHAR | 12 | 0 | AENR | AENNR |
|  | `SUBPR` | Sub-project in work breakdown structure | CHAR | 12 | 0 | PRTP | PS_SUBPR |
|  | `POSTU` | PS: Short description (1st text line) in all caps | CHAR | 40 | 0 | — | PS_POSTU |
|  | `PLINT` | Indicator for Integrated Planning | CHAR | 1 | 0 | — | PLINT |
|  | `LOEVM` | Deletion Indicator | CHAR | 1 | 0 | — | LOEVM |
|  | `KZBWS` | Valuation of Special Stock | CHAR | 1 | 0 | — | KZBWS |
|  | `GRPKZ` | Indicator: Grouping WBS element | CHAR | 1 | 0 | — | GRPSPKZ |
|  | `PGPRF` | Distribution profile | CHAR | 6 | 0 | TPGPRF | PGPROFID |
|  | `STORT` | Location | CHAR | 10 | 0 | T499S | PS_STORT |
|  | `FUNC_AREA` | Functional Area | CHAR | 16 | 0 | * | FKBER |
|  | `POSID_EDIT` | Standard Work Breakdown Structure (S WBS Element) Edited | CHAR | 24 | 0 | — | PS_SPSID_EDIT |
|  | `VNAME` | Joint venture | CHAR | 6 | 0 | T8JV | JV_NAME |
|  | `RECID` | Recovery Indicator | CHAR | 2 | 0 | T8JJ | JV_RECIND |
|  | `ETYPE` | Equity type | CHAR | 3 | 0 | T8JG | JV_ETYPE |
|  | `OTYPE` | Joint Venture Object Type | CHAR | 4 | 0 | — | JV_OTYPE |
|  | `JIBCL` | JIB/JIBE Class | CHAR | 3 | 0 | T8J6A | JV_JIBCL |
|  | `JIBSA` | JIB/JIBE Subclass A | CHAR | 5 | 0 | T8J6C | JV_JIBSA |
|  | `ADPSP` | Reference Element PM/PS | CHAR | 40 | 0 | * | ADDCOMPARE_CORE |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `CSKS` | `AKSTL`, `FKSTL`, `KOSTL` |
| `TCURC` | `PWPOS`, `USE06`, `USE07` |
| `TKA01` | `PKOKR`, `AKOKR`, `FKOKR` |
| `T006` | `USE04`, `USE05` |
| `AENR` | `AENNR` |
| `CKPH` | `KTRG` |
| `EQUI` | `EQUNR` |
| `IFLOT` | `TPLNR` |
| `ONR00` | `OBJNR` |
| `PROJS` | `PSPHI` |
| `PRTP` | `SUBPR` |
| `T000` | `MANDT` |
| `T001` | `PBUKR` |
| `T001W` | `WERKS` |
| `T002` | `TXTSP` |
| `T499S` | `STORT` |
| `T681A` | `KAPPL` |
| `T681V` | `KVEWE` |
| `T683` | `KALSM` |
| `T8J6A` | `JIBCL` |
| `T8J6C` | `JIBSA` |
| `T8JG` | `ETYPE` |
| `T8JJ` | `RECID` |
| `T8JV` | `VNAME` |
| `TAPRF` | `IMPRF` |
| `TCJ04` | `VERNR` |
| `TCJ05` | `ASTNR` |
| `TCJ1` | `PRART` |
| `TCN00` | `SLWID` |
| `TFACD` | `FABKL` |
| `TGSB` | `PGSBR` |
| `TKKAA` | `ABGSL` |
| `TPGPRF` | `PGPRF` |
| `TPI01` | `ZSCHM` |
| `TTXJ` | `TXJCD` |
