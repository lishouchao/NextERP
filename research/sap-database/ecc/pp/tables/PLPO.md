# PLPO — SAP ECC 表结构

- **字段总数**: 167
- **所属模块**: ECC pp
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `PLNTY` | Task List Type | PLNTY | TCA01 | CHAR | 1 | 0 |
| `PLNNR` | Key for Task List Group | PLNNR | — | CHAR | 8 | 0 |
| `PLNKN` | Number of the task list node | PLNKN | — | NUMC | 8 | 0 |
| `ZAEHL` | Internal counter | CIM_COUNT | — | NUMC | 8 | 0 |
| `DATUV` | Valid-From Date | DATUV | — | DATS | 8 | 0 |
| `TECHV` | Technical status from | TECHV | — | CHAR | 12 | 0 |
| `AENNR` | Change Number | AENNR | AENR | CHAR | 12 | 0 |
| `LOEKZ` | Deletion Indicator | LKENZ | — | CHAR | 1 | 0 |
| `PARKZ` | Indicator: inactive changes | PARKZ | — | CHAR | 1 | 0 |
| `ANDAT` | Date record created on | ANDAT | — | DATS | 8 | 0 |
| `ANNAM` | User who created record | ANNAM | — | CHAR | 12 | 0 |
| `AEDAT` | Changed On | AEDAT | — | DATS | 8 | 0 |
| `AENAM` | Name of Person Who Changed Object | AENAM | — | CHAR | 12 | 0 |
| `SUMNR` | Node number of the superior operation | SUMKNTNR | — | NUMC | 8 | 0 |
| `VORNR` | Operation/Activity Number | VORNR | — | CHAR | 4 | 0 |
| `STEUS` | Control key | STEUS | T430 | CHAR | 4 | 0 |
| `ARBID` | Object ID | OBJEKTID | — | NUMC | 8 | 0 |
| `OBJTY` | Object types of the CIM resource | CR_OBJTY | — | CHAR | 2 | 0 |
| `WERKS` | Plant | WERKS_D | T001W | CHAR | 4 | 0 |
| `KTSCH` | Standard text key | KTSCH | T435 | CHAR | 7 | 0 |
| `LTXA1` | Operation short text | LTXA1 | — | CHAR | 40 | 0 |
| `LTXA2` | Second line of the description | LTXA2 | — | CHAR | 40 | 0 |
| `TXTSP` | Language Key | SPRAS | T002 | LANG | 1 | 0 |
| `VPLTY` | Type of the referenced task list | VPLNTY | — | CHAR | 1 | 0 |
| `VPLNR` | Group of the referenced task list | VPLNNR | — | CHAR | 8 | 0 |
| `VPLAL` | Group counter of the referenced task list | VPLNAL | — | CHAR | 2 | 0 |
| `VPLFL` | Referenced sequence in routing | VPLBFL | — | CHAR | 6 | 0 |
| `VINTV` | Increment between referenced operations | VINTV | — | DEC | 3 | 0 |
| `MEINH` | Unit of Measure for Activity/Operation | VORME | T006 | UNIT | 3 | 0 |
| `UMREN` | Denominator for converting rtg and op units of measure | CP_UMREN | — | DEC | 5 | 0 |
| `UMREZ` | Numerator for converting task list and oper. un. of measure | CP_UMREZ | — | DEC | 5 | 0 |
| `BMSCH` | Base Quantity | BMSCH | — | QUAN | 13 | 3 |
| `ZMERH` | Break | DZMERH | — | QUAN | 9 | 3 |
| `ZEIER` | Unit for the break time | DZEIER | T006 | UNIT | 3 | 0 |
| `LAR01` | Activity Type | LSTAR | CSLA | CHAR | 6 | 0 |
| `VGE01` | Unit of measure for the standard value | VGWRTEH | T006 | UNIT | 3 | 0 |
| `VGW01` | Standard Value | VGWRT | — | QUAN | 9 | 3 |
| `LAR02` | Activity Type | LSTAR | CSLA | CHAR | 6 | 0 |
| `VGE02` | Unit of measure for the standard value | VGWRTEH | T006 | UNIT | 3 | 0 |
| `VGW02` | Standard Value | VGWRT | — | QUAN | 9 | 3 |
| `LAR03` | Activity Type | LSTAR | CSLA | CHAR | 6 | 0 |
| `VGE03` | Unit of measure for the standard value | VGWRTEH | T006 | UNIT | 3 | 0 |
| `VGW03` | Standard Value | VGWRT | — | QUAN | 9 | 3 |
| `LAR04` | Activity Type | LSTAR | CSLA | CHAR | 6 | 0 |
| `VGE04` | Unit of measure for the standard value | VGWRTEH | T006 | UNIT | 3 | 0 |
| `VGW04` | Standard Value | VGWRT | — | QUAN | 9 | 3 |
| `LAR05` | Activity Type | LSTAR | CSLA | CHAR | 6 | 0 |
| `VGE05` | Unit of measure for the standard value | VGWRTEH | T006 | UNIT | 3 | 0 |
| `VGW05` | Standard Value | VGWRT | — | QUAN | 9 | 3 |
| `LAR06` | Activity Type | LSTAR | CSLA | CHAR | 6 | 0 |
| `VGE06` | Unit of measure for the standard value | VGWRTEH | T006 | UNIT | 3 | 0 |
| `VGW06` | Standard Value | VGWRT | — | QUAN | 9 | 3 |
| `ZERMA` | Type of standard value calculation | DZERMA | T429 | CHAR | 5 | 0 |
| `ZGDAT` | Date when the standard value was calculated | DZGDAT | — | CHAR | 4 | 0 |
| `ZCODE` | Reference number for standard value code | DZCODE | — | CHAR | 6 | 0 |
| `ZULNR` | Basis for standard value calculation | DZULNR | — | CHAR | 5 | 0 |
| `RSANZ` | Number of confirmation slips | CR_RS_ANZ | — | NUMC | 3 | 0 |
| `PDEST` | Printer for shop papers | CR_PDEST | TSP03 | CHAR | 4 | 0 |
| `LOANZ` | Number of Time Tickets | LOHNANZ | — | DEC | 3 | 0 |
| `LOART` | Wage Type | LOHNART | — | CHAR | 4 | 0 |
| `QUALF` | Suitability | QUALF | T423 | CHAR | 2 | 0 |
| `ANZMA` | Number of employees | ANZMS | — | DEC | 5 | 2 |
| `RFGRP` | Setup group category | RUEFAGRP | T426 | CHAR | 10 | 0 |
| `RFSCH` | Setup group key | RUEFASCHLU | T425 | CHAR | 10 | 0 |
| `RASCH` | Setup Type Key | RUEARSCHLU | T428 | CHAR | 2 | 0 |
| `AUFAK` | Scrap factor | AUSCHUFAK | — | DEC | 5 | 3 |
| `LOGRP` | Wage group | LOHNGRP | T421 | CHAR | 3 | 0 |
| `UEMUS` | Required overlapping | UEMUSKZ | — | CHAR | 1 | 0 |
| `UEKAN` | Optional overlapping | UEKANKZ | — | CHAR | 1 | 0 |
| `FLIES` | Indicator: continuous flow production | FLIESSKZ | — | CHAR | 1 | 0 |
| `ZEIMU` | Unit for the minimum overlap time | DZEIMU | T006 | UNIT | 3 | 0 |
| `ZMINU` | Minimum overlap time | DZMINU | — | QUAN | 9 | 3 |
| `MINWE` | Minimum Send-Ahead Quantity | MINWEI | — | QUAN | 13 | 3 |
| `SPMUS` | Required splitting | SPLITTUNG | — | CHAR | 1 | 0 |
| `SPLIM` | Maximum number of splits | SPLITTANZ | — | DEC | 3 | 0 |
| `ZEIMB` | Unit for the minimum processing time | DZEIMB | T006 | UNIT | 3 | 0 |
| `ZMINB` | Minimum processing time | DZMINB | — | QUAN | 9 | 3 |
| `ZEILM` | Unit for the maximum wait time | DZEILM | T006 | UNIT | 3 | 0 |
| `ZLMAX` | Maximum wait time | DZLMAX | — | QUAN | 9 | 3 |
| `ZEILP` | Unit for the required wait time | DZEILP | T006 | UNIT | 3 | 0 |
| `ZLPRO` | Minimum wait time | DZLPRO | — | QUAN | 9 | 3 |
| `ZEIWN` | Unit for the standard queue time | DZEIWN | T006 | UNIT | 3 | 0 |
| `ZWNOR` | Standard queue time | DZWNOR | — | QUAN | 9 | 3 |
| `ZEIWM` | Unit for the minumum queue time | DZEIWM | T006 | UNIT | 3 | 0 |
| `ZWMIN` | Minimum queue time | DZWMIN | — | QUAN | 9 | 3 |
| `ZEITN` | Unit for the standard move time | DZEITN | T006 | UNIT | 3 | 0 |
| `ZTNOR` | Standard move time | DZTNOR | — | QUAN | 9 | 3 |
| `ZEITM` | Unit for the minimum move time | DZEITM | T006 | UNIT | 3 | 0 |
| `ZTMIN` | Minimum move time | DZTMIN | — | QUAN | 9 | 3 |
| `ABLIPKZ` | Indicator: simultaneous teardown and wait | ABLIPKZ | — | CHAR | 1 | 0 |
| `RSTRA` | Reduction strategy per operation/activity | RSTRA | T499Q | CHAR | 2 | 0 |
| `BZOFFB` | Reference date for start of sub-operation | CP_OBZOFFB | TCA54 | CHAR | 2 | 0 |
| `OFFSTB` | Offset to sub-operation start | CP_OOFFSTB | — | QUAN | 5 | 0 |
| `EHOFFB` | Unit for offset to start | CP_OEHOFFB | T006 | UNIT | 3 | 0 |
| `BZOFFE` | Reference date for finish of sub-operation | CP_OBZOFFE | TCA54 | CHAR | 2 | 0 |
| `OFFSTE` | Offset to sub-operation finish | CP_OOFFSTE | — | QUAN | 5 | 0 |
| `EHOFFE` | Unit for offset to finish | CP_OEHOFFE | T006 | UNIT | 3 | 0 |
| `SORTL` | Sort Term for Non-Stock Info Records | SORTI | — | CHAR | 10 | 0 |
| `LIFNR` | Account Number of Vendor or Creditor | LIFNR | LFA1 | CHAR | 10 | 0 |
| `PLIFZ` | Planned Delivery Time in Days | PLIFZ | — | DEC | 3 | 0 |
| `PREIS` | Net Price in Purchasing Info Record | IPREI | — | CURR | 11 | 2 |
| `PEINH` | Price Unit | EPEIN | — | DEC | 5 | 0 |
| `SAKTO` | Cost Element | KSTAR | CSKA | CHAR | 10 | 0 |
| `WAERS` | Currency Key | WAERS | TCURC | CUKY | 5 | 0 |
| `INFNR` | Number of Purchasing Info Record | INFNR | EINA | CHAR | 10 | 0 |
| `ESOKZ` | Purchasing info record category | ESOKZ | — | CHAR | 1 | 0 |
| `EKORG` | Purchasing Organization | EKORG | T024E | CHAR | 4 | 0 |
| `EKGRP` | Purchasing group for external processing | VG_EKGRP | T024 | CHAR | 3 | 0 |
| `KZLGF` | Indicator: fixed lot external processing | KZLGF | — | CHAR | 1 | 0 |
| `MATKL` | Material Group | MATKL | T023 | CHAR | 9 | 0 |
| `DAUNO` | Normal duration of the activity | DAUNOR | — | QUAN | 5 | 1 |
| `DAUNE` | Normal duration/unit | DAUNORE | T006 | UNIT | 3 | 0 |
| `DAUMI` | Minimum activity duration | DAUMIN | — | QUAN | 5 | 1 |
| `DAUME` | Unit for the minimum duration | DAUMINE | T006 | UNIT | 3 | 0 |
| `DDEHN` | Indicator: flexible duration | DAUDEHN | — | CHAR | 1 | 0 |
| `EINSA` | Constraint on the basic start date for the activity | EINSCHRA | — | CHAR | 1 | 0 |
| `EINSE` | Constraint on the finish date of the activity | EINSCHRE | — | CHAR | 1 | 0 |
| `ARBEI` | Work involved in the activity | ARBEIT | — | QUAN | 7 | 1 |
| `ARBEH` | Unit for work | ARBEITE | T006 | UNIT | 3 | 0 |
| `ANZZL` | Number of capacities required | ANZKAP | — | INT1 | 3 | 0 |
| `PRZNT` | Work percentage | APROZENT | — | INT1 | 3 | 0 |
| `VERTL` | Distribution function for capacity requirements | VERTEILUNG | T498 | CHAR | 2 | 0 |
| `MLSTN` | Usage | MILESTONE | T433 | CHAR | 5 | 0 |
| `PPRIO` | Priority | PRIORITAET | — | CHAR | 2 | 0 |
| `BUKRS` | Company Code | BUKRS | T001 | CHAR | 4 | 0 |
| `SLWID` | Key word ID for user-defined fields | SLWID | TCN00 | CHAR | 7 | 0 |
| `USR00` | User field with 20 characters | USRCHAR20 | — | CHAR | 20 | 0 |
| `USR01` | User field with 20 characters | USRCHAR20 | — | CHAR | 20 | 0 |
| `USR02` | User field with 10 characters | USRCHAR10 | — | CHAR | 10 | 0 |
| `USR03` | User field with 10 characters | USRCHAR10 | — | CHAR | 10 | 0 |
| `USR04` | User field for quantity (length 10.3) | USRQUAN13 | — | QUAN | 13 | 3 |
| `USE04` | User field: Unit for quantity fields | USRUNIT | T006 | UNIT | 3 | 0 |
| `USR05` | User field for quantity (length 10.3) | USRQUAN13 | — | QUAN | 13 | 3 |
| `USE05` | User field: Unit for quantity fields | USRUNIT | T006 | UNIT | 3 | 0 |
| `USR06` | User-defined field for values (length 10,3) | USRCURR13 | — | CURR | 13 | 3 |
| `USE06` | User field: Unit for value fields | USRCUKY | TCURC | CUKY | 5 | 0 |
| `USR07` | User-defined field for values (length 10,3) | USRCURR13 | — | CURR | 13 | 3 |
| `USE07` | User field: Unit for value fields | USRCUKY | TCURC | CUKY | 5 | 0 |
| `USR08` | User field for date | USRDATE | — | DATS | 8 | 0 |
| `USR09` | User field for date | USRDATE | — | DATS | 8 | 0 |
| `USR10` | User-defined field: Indicator for reports | USRFLAG | — | CHAR | 1 | 0 |
| `USR11` | User-defined field: Indicator for reports | USRFLAG | — | CHAR | 1 | 0 |
| `ANFKO` | Requesting cost center | ANFKO | CSKS | CHAR | 10 | 0 |
| `ANFKOKRS` | Controlling area of the requesting cost center | ANFKOKRS | TKA01 | CHAR | 4 | 0 |
| `KAPAR` | Capacity category | KAPART | TC26 | CHAR | 3 | 0 |
| `INDET` | Key for calculation | INDET | — | CHAR | 1 | 0 |
| `LARNT` | Activity Type | LSTAR | CSLA | CHAR | 6 | 0 |
| `PRKST` | Costs in the activity | PRKST | — | CURR | 11 | 2 |
| `QRASTERMNG` | Quantity for Grid Point Definition | QRASTERMNG | — | DEC | 5 | 2 |
| `QRASTEREH` | Grid Unit of Measure | QRASTEREH | T006 | UNIT | 3 | 0 |
| `ANLZU` | Syst.Condition | ANLZU | T357M | CHAR | 1 | 0 |
| `ISTRU` | Assembly | ISTRU | MARA | CHAR | 18 | 0 |
| `ISTTY` | BOM category | STLTY | — | CHAR | 1 | 0 |
| `ISTNR` | Bill of material | STNUM | — | CHAR | 8 | 0 |
| `ISTKN` | BOM item node number | STLKN | — | NUMC | 8 | 0 |
| `ISTPO` | Internal counter | CIM_COUNT | — | NUMC | 8 | 0 |
| `IUPOZ` | Subitem Number | UPOSZ | — | CHAR | 4 | 0 |
| `EBORT` | Installation Point for Subitem | EBORT | — | CHAR | 20 | 0 |
| `KALID` | Factory Calendar | WFCID | TFACD | CHAR | 2 | 0 |
| `FRSP` | Earliest possible activity / Latest possible activity | FRSP | — | CHAR | 1 | 0 |
| `VERTN` | Distr.cap.reqmts (plant maint.,process order, network) | CR_VERTN | TC29 | CHAR | 8 | 0 |
| `ZGR01` | Key for performance efficiency rate | IDZEITGRAD | TC31 | CHAR | 3 | 0 |
| `ZGR02` | Key for performance efficiency rate | IDZEITGRAD | TC31 | CHAR | 3 | 0 |
| `ZGR03` | Key for performance efficiency rate | IDZEITGRAD | TC31 | CHAR | 3 | 0 |
| `ZGR04` | Key for performance efficiency rate | IDZEITGRAD | TC31 | CHAR | 3 | 0 |
| `ZGR05` | Key for performance efficiency rate | IDZEITGRAD | TC31 | CHAR | 3 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T006` | `MEINH`, `ZEIER`, `VGE01`, `VGE02`, `VGE03`, `VGE04` 等 24 个 |
| `CSLA` | `LAR01`, `LAR02`, `LAR03`, `LAR04`, `LAR05`, `LAR06` 等 7 个 |
| `TC31` | `ZGR01`, `ZGR02`, `ZGR03`, `ZGR04`, `ZGR05` |
| `TCURC` | `WAERS`, `USE06`, `USE07` |
| `TCA54` | `BZOFFB`, `BZOFFE` |
| `AENR` | `AENNR` |
| `CSKA` | `SAKTO` |
| `CSKS` | `ANFKO` |
| `EINA` | `INFNR` |
| `LFA1` | `LIFNR` |
| `MARA` | `ISTRU` |
| `T000` | `MANDT` |
| `T001` | `BUKRS` |
| `T001W` | `WERKS` |
| `T002` | `TXTSP` |
| `T023` | `MATKL` |
| `T024` | `EKGRP` |
| `T024E` | `EKORG` |
| `T357M` | `ANLZU` |
| `T421` | `LOGRP` |
| `T423` | `QUALF` |
| `T425` | `RFSCH` |
| `T426` | `RFGRP` |
| `T428` | `RASCH` |
| `T429` | `ZERMA` |
| `T430` | `STEUS` |
| `T433` | `MLSTN` |
| `T435` | `KTSCH` |
| `T498` | `VERTL` |
| `T499Q` | `RSTRA` |
| `TC26` | `KAPAR` |
| `TC29` | `VERTN` |
| `TCA01` | `PLNTY` |
| `TCN00` | `SLWID` |
| `TFACD` | `KALID` |
| `TKA01` | `ANFKOKRS` |
| `TSP03` | `PDEST` |
