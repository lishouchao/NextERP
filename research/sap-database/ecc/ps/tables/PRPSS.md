# PRPSS — SAP ECC 表结构

- **字段总数**: 92
- **所属模块**: ECC ps
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `PSPNR` | Std WBS: Internal project item number (w/exit on ID) | PS_SPSNR | — | NUMC | 8 | 0 |
| `POSID` | WBS element in standard project | PS_SPSID | — | CHAR | 24 | 0 |
| `POST1` | PS: Short description (1st text line) | PS_POST1 | — | CHAR | 40 | 0 |
| `OBJNR` | Object number | J_OBJNR | ONR00 | CHAR | 22 | 0 |
| `PSPHI` | Current number for standard project | PS_ISPSP | PROJS | NUMC | 8 | 0 |
| `POSKI` | WBS element short identification | PS_POSKI | — | CHAR | 16 | 0 |
| `ERNAM` | Name of Person who Created the Object | ERNAM | — | CHAR | 12 | 0 |
| `ERDAT` | Date on Which Record Was Created | ERDAT | — | DATS | 8 | 0 |
| `AENAM` | Name of Person Who Changed Object | AENAM | — | CHAR | 12 | 0 |
| `AEDAT` | Date on which object was last changed | UPDAT | — | DATS | 8 | 0 |
| `VERNR` | Number of the responsible person (project manager) | PS_VERNR | TCJ04 | NUMC | 8 | 0 |
| `VERNA` | Name of responsible person (Project manager) | PS_VERNA | — | CHAR | 25 | 0 |
| `ASTNR` | Applicant number | PS_ASTNR | TCJ05 | NUMC | 8 | 0 |
| `ASTNA` | Applicant | PS_ASTNA | — | CHAR | 25 | 0 |
| `PBUKR` | Company code for WBS element | PS_PBUKR | T001 | CHAR | 4 | 0 |
| `PGSBR` | Business area for WBS element | PS_PGSBR | TGSB | CHAR | 4 | 0 |
| `PKOKR` | Controlling area for WBS element | PS_PKOKR | TKA01 | CHAR | 4 | 0 |
| `PRCTR` | Profit Center | PRCTR | — | CHAR | 10 | 0 |
| `PRART` | Project type | PS_PRART | TCJ1 | CHAR | 2 | 0 |
| `STUFE` | Level in Project Hierarchy | PS_STUFE | — | INT1 | 3 | 0 |
| `PLAKZ` | Indicator: Planning element | PS_PLAKZ | — | CHAR | 1 | 0 |
| `BELKZ` | Indicator: Account assignment element | PS_BELKZ | — | CHAR | 1 | 0 |
| `FAKKZ` | Indicator: Billing element | PS_FAKKZ | — | CHAR | 1 | 0 |
| `NPFAZ` | Relationship of network activity to production order | PS_NPFAR | — | CHAR | 1 | 0 |
| `ZUORD` | Network assignment | PS_ZUORD | — | NUMC | 1 | 0 |
| `TRMEQ` | Indicator: WBS dates detailed by activity dates | PS_TRMEQ | — | CHAR | 1 | 0 |
| `KVEWE` | Usage of the condition table | KVEWE | T681V | CHAR | 1 | 0 |
| `KAPPL` | Application | KAPPL | T681A | CHAR | 2 | 0 |
| `KALSM` | Costing Sheet | AUFKALSM | T683 | CHAR | 6 | 0 |
| `ZSCHL` | Overhead key | AUFZSCHL | — | CHAR | 6 | 0 |
| `ABGSL` | Results Analysis Key | ABGR_SCHL | TKKAA | CHAR | 6 | 0 |
| `AKOKR` | Controlling area of requesting cost center | PS_AKOKR | TKA01 | CHAR | 4 | 0 |
| `AKSTL` | Requesting cost center | PS_AKSTL | CSKS | CHAR | 10 | 0 |
| `FKOKR` | Controlling area of responsible cost center | PS_FKOKR | TKA01 | CHAR | 4 | 0 |
| `FKSTL` | Responsible cost center | PS_FKSTL | CSKS | CHAR | 10 | 0 |
| `FABKL` | Factory calendar key | FABKL | TFACD | CHAR | 2 | 0 |
| `PSPRI` | Project priority | PS_PRIOR | — | CHAR | 1 | 0 |
| `EQUNR` | Equipment Number | EQUNR | EQUI | CHAR | 18 | 0 |
| `TPLNR` | Functional Location | TPLNR | IFLOT | CHAR | 30 | 0 |
| `PWPOS` | WBS element currency | PS_PWPOS | TCURC | CUKY | 5 | 0 |
| `WERKS` | Plant | WERKS_D | T001W | CHAR | 4 | 0 |
| `TXTSP` | Language Key | SPRAS | T002 | LANG | 1 | 0 |
| `SLWID` | Key word ID for user-defined fields | SLWID | TCN00 | CHAR | 7 | 0 |
| `USR00` | 1st user field for 20 characters - WBS element- | USR00PRPS | — | CHAR | 20 | 0 |
| `USR01` | 2nd user field 20 digits - WBS element | USR01PRPS | — | CHAR | 20 | 0 |
| `USR02` | 3rd user-defined field 10 digits -WBS element | USR02PRPS | — | CHAR | 10 | 0 |
| `USR03` | 4th user-defined field 10 digits -WBS element | USR03PRPS | — | CHAR | 10 | 0 |
| `USR04` | 1st user-defined field for quantity(length 10,3) WBS element | USR04PRPS | — | QUAN | 13 | 3 |
| `USE04` | 1st user defined field for quantity field unit - WBS element | USE04PRPS | T006 | UNIT | 3 | 0 |
| `USR05` | 2nd use field for quantity (length 10,3) WBS element | USR05PRPS | — | QUAN | 13 | 3 |
| `USE05` | 2nd user defined field for quantity field unit - WBS element | USE05PRPS | T006 | UNIT | 3 | 0 |
| `USR06` | 1st user field for values (length 10,3) WBS element | USR06PRPS | — | CURR | 13 | 3 |
| `USE06` | 1st user defined field for value field unit - WBS element | USE06PRPS | TCURC | CUKY | 5 | 0 |
| `USR07` | 2nd user field for values (length 10,3) -WBS element | USR07PRPS | — | CURR | 13 | 3 |
| `USE07` | 2nd user defined field for value field unit - WBS element | USE07PRPS | TCURC | CUKY | 5 | 0 |
| `USR08` | 1st user field for date -WBS element | USR08PRPS | — | DATS | 8 | 0 |
| `USR09` | 2nd user field for date -WBS element | USR09PRPS | — | DATS | 8 | 0 |
| `USR10` | 1st user field for 'Ind. for evaluations' WBS elem. | USR10PRPS | — | CHAR | 1 | 0 |
| `USR11` | 2nd user field for 'Indicator for eval.s' WBS elemnt | USR11PRPS | — | CHAR | 1 | 0 |
| `KOSTL` | Cost center to which costs are actually posted | PS_KOSTL | CSKS | CHAR | 10 | 0 |
| `KTRG` | Cost Object | KSTRG | CKPH | CHAR | 12 | 0 |
| `BERST` | Authorization key for project master data | PS_BERST | — | CHAR | 16 | 0 |
| `BERTR` | Authorization key for project dates (WBS) | PS_BERTR | — | CHAR | 16 | 0 |
| `BERKO` | Authorization key for costs and revenues | PS_BERKO | — | CHAR | 16 | 0 |
| `BERBU` | Authorization key for project budget | PS_BERBU | — | CHAR | 16 | 0 |
| `CLASF` | Indicator: WBS element used in project summarization | PS_CLASF | — | CHAR | 1 | 0 |
| `SPSNR` | Std WBS: Internal project item number (w/exit on ID) | PS_SPSNR | — | NUMC | 8 | 0 |
| `SCOPE` | Object Class | SCOPE_CV | — | CHAR | 2 | 0 |
| `XSTAT` | Statistical WBS element | PS_XSTAT | — | CHAR | 1 | 0 |
| `TXJCD` | Tax Jurisdiction | TXJCD | TTXJ | CHAR | 15 | 0 |
| `ZSCHM` | Interest Profile for Project/Order Interest Calculation | PS_ZSCHM | TPI01 | CHAR | 7 | 0 |
| `IMPRF` | Investment measure profile | IM_PROFIL | TAPRF | CHAR | 6 | 0 |
| `EVGEW` | Aggregation weight for POC (PS progress) | EV_WEIGHTD | — | DEC | 8 | 0 |
| `AENNR` | Change Number | AENNR | AENR | CHAR | 12 | 0 |
| `SUBPR` | Sub-project in work breakdown structure | PS_SUBPR | PRTP | CHAR | 12 | 0 |
| `POSTU` | PS: Short description (1st text line) in all caps | PS_POSTU | — | CHAR | 40 | 0 |
| `PLINT` | Indicator for Integrated Planning | PLINT | — | CHAR | 1 | 0 |
| `LOEVM` | Deletion Indicator | LOEVM | — | CHAR | 1 | 0 |
| `KZBWS` | Valuation of Special Stock | KZBWS | — | CHAR | 1 | 0 |
| `GRPKZ` | Indicator: Grouping WBS element | GRPSPKZ | — | CHAR | 1 | 0 |
| `PGPRF` | Distribution profile | PGPROFID | TPGPRF | CHAR | 6 | 0 |
| `STORT` | Location | PS_STORT | T499S | CHAR | 10 | 0 |
| `FUNC_AREA` | Functional Area | FKBER | — | CHAR | 16 | 0 |
| `POSID_EDIT` | Standard Work Breakdown Structure (S WBS Element) Edited | PS_SPSID_EDIT | — | CHAR | 24 | 0 |
| `VNAME` | Joint Venture | JV_NAME | T8JV | CHAR | 6 | 0 |
| `RECID` | Recovery Indicator | JV_RECIND | T8JJ | CHAR | 2 | 0 |
| `ETYPE` | Equity type | JV_ETYPE | T8JG | CHAR | 3 | 0 |
| `OTYPE` | Joint Venture Object Type | JV_OTYPE | — | CHAR | 4 | 0 |
| `JIBCL` | JIB/JIBE Class | JV_JIBCL | T8J6A | CHAR | 3 | 0 |
| `JIBSA` | JIB/JIBE Subclass A | JV_JIBSA | T8J6C | CHAR | 5 | 0 |
| `ADPSP` | Reference Element PM/PS | ADDCOMPARE_CORE | — | CHAR | 40 | 0 |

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
