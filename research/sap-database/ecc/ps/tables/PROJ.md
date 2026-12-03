# PROJ — SAP ECC 表结构

- **字段总数**: 95
- **所属模块**: ECC ps
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `PSPNR` | Project definition (internal) | PS_INTNR | — | NUMC | 8 | 0 |
| `PSPID` | Project Definition | PS_PSPID | — | CHAR | 24 | 0 |
| `POST1` | PS: Short description (1st text line) | PS_POST1 | — | CHAR | 40 | 0 |
| `OBJNR` | Object number | J_OBJNR | ONR00 | CHAR | 22 | 0 |
| `ERNAM` | Name of Person who Created the Object | ERNAM | — | CHAR | 12 | 0 |
| `ERDAT` | Date on Which Record Was Created | ERDAT | — | DATS | 8 | 0 |
| `AENAM` | Name of Person Who Changed Object | AENAM | — | CHAR | 12 | 0 |
| `AEDAT` | Date on which object was last changed | UPDAT | — | DATS | 8 | 0 |
| `KIMSK` | Selection mask for WBS element short IDs | PS_KIMSK | — | CHAR | 24 | 0 |
| `AUTOD` | Automatic value transfer from WBS element to project def. | PS_AUTOD | — | CHAR | 1 | 0 |
| `STSPD` | Status profile for project definition | PS_STSPD | TJ20 | CHAR | 8 | 0 |
| `STSPR` | Status profile for WBS element | PS_STSPR | TJ20 | CHAR | 8 | 0 |
| `VERNR` | Number of the responsible person (project manager) | PS_VERNR | TCJ04 | NUMC | 8 | 0 |
| `VERNA` | Name of responsible person (Project manager) | PS_VERNA | — | CHAR | 25 | 0 |
| `ASTNR` | Applicant number | PS_ASTNR | TCJ05 | NUMC | 8 | 0 |
| `ASTNA` | Applicant | PS_ASTNA | — | CHAR | 25 | 0 |
| `VBUKR` | Company code for the project | PS_VBUKR | T001 | CHAR | 4 | 0 |
| `VGSBR` | Business area for the project | PS_VGSBR | TGSB | CHAR | 4 | 0 |
| `VKOKR` | Controlling area for the project | PS_VKOKR | TKA01 | CHAR | 4 | 0 |
| `PRCTR` | Profit Center | PRCTR | CEPC | CHAR | 10 | 0 |
| `PWHIE` | WBS currency (project definition) | PS_PWHIE | TCURC | CUKY | 5 | 0 |
| `ZUORD` | Network assignment | PS_ZUORD | — | NUMC | 1 | 0 |
| `TRMEQ` | Indicator: WBS dates detailed by activity dates | PS_TRMEQ | — | CHAR | 1 | 0 |
| `PLFAZ` | Project planned start date | PS_PLFAZ | — | DATS | 8 | 0 |
| `PLSEZ` | Project planned finish date | PS_PLSEZ | — | DATS | 8 | 0 |
| `WERKS` | Plant | WERKS_D | T001W | CHAR | 4 | 0 |
| `KALID` | Factory calendar key | FABKL | TFACD | CHAR | 2 | 0 |
| `VGPLF` | Planning method for project basic dates | PS_VGPLF | — | NUMC | 1 | 0 |
| `EWPLF` | Planning method for project forecast dates | PS_EWPLF | — | NUMC | 1 | 0 |
| `ZTEHT` | Time unit in time scheduling | PS_ZTEHT | T006 | UNIT | 3 | 0 |
| `NZANZ` | Indicator: Network header visible to end user | NETZOBERFL | — | CHAR | 1 | 0 |
| `PLNAW` | Application of the task list | PLNAW | TCA09 | CHAR | 1 | 0 |
| `VPROF` | Network profile | PROFIDNZPL | TCN41 | CHAR | 7 | 0 |
| `PROFL` | Project Profile | PROFIDPROJ | TCJ41 | CHAR | 7 | 0 |
| `BPROF` | Budget Profile | BP_BPROFIL | TBP1C | CHAR | 6 | 0 |
| `TXTSP` | Language Key | SPRAS | T002 | LANG | 1 | 0 |
| `KOSTL` | Cost Center | KOSTL | CSKS | CHAR | 10 | 0 |
| `KTRG` | Cost Object | KSTRG | CKPH | CHAR | 12 | 0 |
| `AEDTE` | Date of last scheduling of the overall network (basic dates) | PS_AEDTE | — | DATS | 8 | 0 |
| `AEDTP` | Date of last scheduling of the overall network (forecast) | PS_AEDTP | — | DATS | 8 | 0 |
| `BERST` | Authorization key for project master data | PS_BERST | — | CHAR | 16 | 0 |
| `BERTR` | Authorization key for project dates (WBS) | PS_BERTR | — | CHAR | 16 | 0 |
| `BERKO` | Authorization key for costs and revenues | PS_BERKO | — | CHAR | 16 | 0 |
| `BERBU` | Authorization key for project budget | PS_BERBU | — | CHAR | 16 | 0 |
| `SPSNR` | Current number for standard project | PS_ISPSP | PROJS | NUMC | 8 | 0 |
| `BESTA` | Project stock | PS_BESTAND | — | CHAR | 1 | 0 |
| `SCOPE` | Object Class | SCOPE_CV | — | CHAR | 2 | 0 |
| `XSTAT` | Statistical WBS element | PS_XSTAT | — | CHAR | 1 | 0 |
| `TXJCD` | Tax Jurisdiction | TXJCD | TTXJ | CHAR | 15 | 0 |
| `ZSCHM` | Interest Profile for Project/Order Interest Calculation | PS_ZSCHM | TPI01 | CHAR | 7 | 0 |
| `SCPRF` | Profile for WBS scheduling | PS_SCHDPRF | TCXPS | CHAR | 12 | 0 |
| `IMPRF` | Investment measure profile | IM_PROFIL | TAPRF | CHAR | 6 | 0 |
| `FMPRF` | Payment plan profile | PSFM_PRF | TBP1C | CHAR | 6 | 0 |
| `ABGSL` | Results Analysis Key | ABGR_SCHL | TKKAA | CHAR | 6 | 0 |
| `POSTU` | PS: Short description (1st text line) in all caps | PS_POSTU | — | CHAR | 40 | 0 |
| `PPROF` | Planning profile | BP_PPROFIL | TBP1C | CHAR | 6 | 0 |
| `PLINT` | Indicator for Integrated Planning | PLINT | — | CHAR | 1 | 0 |
| `LOEVM` | Deletion Indicator | LOEVM | — | CHAR | 1 | 0 |
| `INACT` | Indicator: Project definition inactive | PS_INACT | — | CHAR | 1 | 0 |
| `KZBWS` | Valuation of Special Stock | KZBWS | — | CHAR | 1 | 0 |
| `SMPRF` | Simulation profile | SIM_PROFIL | TCN54 | CHAR | 7 | 0 |
| `FLGVRG` | Indicator: Bottom-up calculation with activity dates | PS_FLGVRG | — | CHAR | 1 | 0 |
| `GRTOP` | Indicator: Automatic requirements grouping | GRONTOP | — | CHAR | 1 | 0 |
| `PGPRF` | Distribution profile | PGPROFID | TPGPRF | CHAR | 6 | 0 |
| `STORT` | Location | PS_STORT | T499S | CHAR | 10 | 0 |
| `LOGSYSTEM` | Logical System | LOGSYSTEM | — | CHAR | 10 | 0 |
| `KZERB` | Indicator: Project summarization via master data charact. | PS_KZERB | — | CHAR | 1 | 0 |
| `PARGR` | Partner Determination Procedure | PARGR | V_TVPG_S | CHAR | 4 | 0 |
| `FUNC_AREA` | Functional Area | FKBER | TFKB | CHAR | 16 | 0 |
| `VKORG` | Sales Organization | VKORG | TVKO | CHAR | 4 | 0 |
| `VTWEG` | Distribution Channel | VTWEG | TVKOV | CHAR | 2 | 0 |
| `SPART` | Division | SPART | TVTA | CHAR | 2 | 0 |
| `DPPPROF` | Dynamic Item Processor Profile | AD01PROFNR | AD01C_PROF | CHAR | 8 | 0 |
| `VPKSTU` | Node level | SEU_LEVEL | — | NUMC | 2 | 0 |
| `PSPID_EDIT` | Project Number (External) Edited | PS_PSPID_EDIT | — | CHAR | 24 | 0 |
| `VNAME` | Joint Venture | JV_NAME | T8JV | CHAR | 6 | 0 |
| `RECID` | Recovery Indicator | JV_RECIND | T8JJ | CHAR | 2 | 0 |
| `ETYPE` | Equity type | JV_ETYPE | T8JE | CHAR | 3 | 0 |
| `OTYPE` | Joint Venture Object Type | JV_OTYPE | — | CHAR | 4 | 0 |
| `JIBCL` | JIB/JIBE Class | JV_JIBCL | T8J6A | CHAR | 3 | 0 |
| `JIBSA` | JIB/JIBE Subclass A | JV_JIBSA | T8J6C | CHAR | 5 | 0 |
| `ZFILEPATH` | Character field of length 40 | CHAR40 | — | CHAR | 40 | 0 |
| `ZFILE1NAME` | Char 20 | CHAR20 | — | CHAR | 20 | 0 |
| `ZFILE1EXTE` | 3-Byte field | CHAR3 | — | CHAR | 3 | 0 |
| `ZFILE2NAME` | Char 20 | CHAR20 | — | CHAR | 20 | 0 |
| `ZFILE2EXTE` | 3-Byte field | CHAR3 | — | CHAR | 3 | 0 |
| `ZFILE3NAME` | Char 20 | CHAR20 | — | CHAR | 20 | 0 |
| `ZFILE3EXTE` | 3-Byte field | CHAR3 | — | CHAR | 3 | 0 |
| `SCHTYP` | Scheduling scenario | PS_SCHED_TYPE | — | CHAR | 1 | 0 |
| `SPROG` | Forecast start date of project definition | PS_SPROG | — | DATS | 8 | 0 |
| `EPROG` | Forecast finish date for project definition | PS_EPROG | — | DATS | 8 | 0 |
| `CPD_UPDAT` | Time Stamp | /CPD/PFP_TSTMP | — | DEC | 15 | 0 |
| `FERC_IND` | Regulatory indicator | FE_IND | FERC_C7 | CHAR | 4 | 0 |
| `PROJ_STATUS` | Status Combination | ACTCMB_DELE | ACTCMB_TAB | INT1 | 3 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `TBP1C` | `BPROF`, `FMPRF`, `PPROF` |
| `TJ20` | `STSPD`, `STSPR` |
| `ACTCMB_TAB` | `PROJ_STATUS` |
| `AD01C_PROF` | `DPPPROF` |
| `CEPC` | `PRCTR` |
| `CKPH` | `KTRG` |
| `CSKS` | `KOSTL` |
| `FERC_C7` | `FERC_IND` |
| `ONR00` | `OBJNR` |
| `PROJS` | `SPSNR` |
| `T000` | `MANDT` |
| `T001` | `VBUKR` |
| `T001W` | `WERKS` |
| `T002` | `TXTSP` |
| `T006` | `ZTEHT` |
| `T499S` | `STORT` |
| `T8J6A` | `JIBCL` |
| `T8J6C` | `JIBSA` |
| `T8JE` | `ETYPE` |
| `T8JJ` | `RECID` |
| `T8JV` | `VNAME` |
| `TAPRF` | `IMPRF` |
| `TCA09` | `PLNAW` |
| `TCJ04` | `VERNR` |
| `TCJ05` | `ASTNR` |
| `TCJ41` | `PROFL` |
| `TCN41` | `VPROF` |
| `TCN54` | `SMPRF` |
| `TCURC` | `PWHIE` |
| `TCXPS` | `SCPRF` |
| `TFACD` | `KALID` |
| `TFKB` | `FUNC_AREA` |
| `TGSB` | `VGSBR` |
| `TKA01` | `VKOKR` |
| `TKKAA` | `ABGSL` |
| `TPGPRF` | `PGPRF` |
| `TPI01` | `ZSCHM` |
| `TTXJ` | `TXJCD` |
| `TVKO` | `VKORG` |
| `TVKOV` | `VTWEG` |
| `TVTA` | `SPART` |
| `V_TVPG_S` | `PARGR` |
