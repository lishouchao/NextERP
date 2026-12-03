# PLPO — SAP S/4HANA 表结构

> SAP table PLPO has 5 primary key fields: MANDT,PLNTY,PLNNR,PLNKN,ZAEHL.

- **字段总数**: 245
- **主键字段**: 5
- **所属模块**: PP 生产计划
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `PLNTY` | Task List Type | CHAR | 1 |
| 3 | `PLNNR` | Key for Task List Group | CHAR | 8 |
| 4 | `PLNKN` | Number of the Task List Node | NUMC | 8 |
| 5 | `ZAEHL` | Internal counter | NUMC | 8 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `PLNTY` | Task List Type | CHAR | 1 | 0 | TCA01 | PLNTY |
| 🔑 | `PLNNR` | Key for Task List Group | CHAR | 8 | 0 | — | PLNNR |
| 🔑 | `PLNKN` | Number of the Task List Node | NUMC | 8 | 0 | — | PLNKN |
| 🔑 | `ZAEHL` | Internal counter | NUMC | 8 | 0 | — | CIM_COUNT |
|  | `DATUV` | Valid-From Date | DATS | 8 | 0 | — | DATUV |
|  | `TECHV` | Technical status from | CHAR | 12 | 0 | — | TECHV |
|  | `AENNR` | Change Number | CHAR | 12 | 0 | AENR | CP_AENNR |
|  | `LOEKZ` | Deletion Indicator | CHAR | 1 | 0 | — | LKENZ |
|  | `PARKZ` | Indicator: inactive changes | CHAR | 1 | 0 | — | PARKZ |
|  | `ANDAT` | Date Record Created On | DATS | 8 | 0 | — | ANDAT |
|  | `ANNAM` | User who created record | CHAR | 12 | 0 | — | ANNAM |
|  | `AEDAT` | Last Changed On | DATS | 8 | 0 | — | AEDAT |
|  | `AENAM` | Name of Person Who Changed Object | CHAR | 12 | 0 | — | AENAM |
|  | `SUMNR` | Node Number of the Superior Operation | NUMC | 8 | 0 | — | SUMKNTNR |
|  | `VORNR` | Operation/Activity Number | CHAR | 4 | 0 | — | VORNR |
|  | `STEUS` | Control key | CHAR | 4 | 0 | T430 | STEUS |
|  | `ARBID` | Object ID | NUMC | 8 | 0 | — | OBJEKTID |
|  | `OBJTY` | Object types of the CIM resource | CHAR | 2 | 0 | — | CR_OBJTY |
|  | `WERKS` | Plant | CHAR | 4 | 0 | T001W | WERKS_D |
|  | `KTSCH` | Standard Text Key | CHAR | 7 | 0 | T435 | KTSCH |
|  | `LTXA1` | Operation Short Text | CHAR | 40 | 0 | — | LTXA1 |
|  | `LTXA2` | Second line of the description | CHAR | 40 | 0 | — | LTXA2 |
|  | `TXTSP` | Language Key | LANG | 1 | 0 | T002 | SPRAS |
|  | `VPLTY` | Type of the referenced task list | CHAR | 1 | 0 | — | VPLNTY |
|  | `VPLNR` | Group of the referenced task list | CHAR | 8 | 0 | — | VPLNNR |
|  | `VPLAL` | Group counter of the referenced task list | CHAR | 2 | 0 | — | VPLNAL |
|  | `VPLFL` | Referenced sequence in routing | CHAR | 6 | 0 | — | VPLBFL |
|  | `VINTV` | Increment between referenced operations | DEC | 3 | 0 | — | VINTV |
|  | `MEINH` | Unit of measure for activity | UNIT | 3 | 0 | T006 | VORME |
|  | `UMREN` | Denominator for Converting Routing and Operation UoM | DEC | 5 | 0 | — | CP_UMREN |
|  | `UMREZ` | Numerator for Converting Routing and Operation UoM | DEC | 5 | 0 | — | CP_UMREZ |
|  | `BMSCH` | Base Quantity | QUAN | 13 | 3 | — | BMSCH |
|  | `ZMERH` | Break Time | QUAN | 9 | 3 | — | DZMERH |
|  | `ZEIER` | Unit for a Break Time | UNIT | 3 | 0 | T006 | DZEIER |
|  | `LAR01` | Activity Type | CHAR | 6 | 0 | CSLA | LSTAR |
|  | `VGE01` | Unit of Measurement of Standard Value | UNIT | 3 | 0 | T006 | VGWRTEH |
|  | `VGW01` | Standard Value | QUAN | 9 | 3 | — | VGWRT |
|  | `LAR02` | Activity Type | CHAR | 6 | 0 | CSLA | LSTAR |
|  | `VGE02` | Unit of Measurement of Standard Value | UNIT | 3 | 0 | T006 | VGWRTEH |
|  | `VGW02` | Standard Value | QUAN | 9 | 3 | — | VGWRT |
|  | `LAR03` | Activity Type | CHAR | 6 | 0 | CSLA | LSTAR |
|  | `VGE03` | Unit of Measurement of Standard Value | UNIT | 3 | 0 | T006 | VGWRTEH |
|  | `VGW03` | Standard Value | QUAN | 9 | 3 | — | VGWRT |
|  | `LAR04` | Activity Type | CHAR | 6 | 0 | CSLA | LSTAR |
|  | `VGE04` | Unit of Measurement of Standard Value | UNIT | 3 | 0 | T006 | VGWRTEH |
|  | `VGW04` | Standard Value | QUAN | 9 | 3 | — | VGWRT |
|  | `LAR05` | Activity Type | CHAR | 6 | 0 | CSLA | LSTAR |
|  | `VGE05` | Unit of Measurement of Standard Value | UNIT | 3 | 0 | T006 | VGWRTEH |
|  | `VGW05` | Standard Value | QUAN | 9 | 3 | — | VGWRT |
|  | `LAR06` | Activity Type | CHAR | 6 | 0 | CSLA | LSTAR |
|  | `VGE06` | Unit of Measurement of Standard Value | UNIT | 3 | 0 | T006 | VGWRTEH |
|  | `VGW06` | Standard Value | QUAN | 9 | 3 | — | VGWRT |
|  | `ZERMA` | Type of Standard Value Determination | CHAR | 5 | 0 | T429 | DZERMA |
|  | `ZGDAT` | Date when the standard value was calculated | CHAR | 4 | 0 | — | DZGDAT |
|  | `ZCODE` | Reference number for standard value code | CHAR | 6 | 0 | — | DZCODE |
|  | `ZULNR` | Basis for Determination of Standard Value | CHAR | 5 | 0 | — | DZULNR |
|  | `RSANZ` | Number of Confirmation Slips | NUMC | 3 | 0 | — | CR_RS_ANZ |
|  | `PDEST` | Printer for shop papers | CHAR | 4 | 0 | TSP03 | CR_PDEST |
|  | `LOANZ` | Number of Time Tickets | DEC | 3 | 0 | — | LOHNANZ |
|  | `LOART` | Wage type | CHAR | 4 | 0 | — | LOHNART |
|  | `QUALF` | Suitability | CHAR | 2 | 0 | T423 | QUALF |
|  | `ANZMA` | Number of employees | DEC | 5 | 2 | — | ANZMS |
|  | `RFGRP` | Setup group category | CHAR | 10 | 0 | T426 | RUEFAGRP |
|  | `RFSCH` | Setup group key | CHAR | 10 | 0 | T425 | RUEFASCHLU |
|  | `RASCH` | Setup Type Key | CHAR | 2 | 0 | T428 | RUEARSCHLU |
|  | `AUFAK` | Scrap factor | DEC | 5 | 3 | — | AUSCHUFAK |
|  | `LOGRP` | Wage Group | CHAR | 3 | 0 | T421 | LOHNGRP |
|  | `UEMUS` | Required Overlapping | CHAR | 1 | 0 | — | UEMUSKZ |
|  | `UEKAN` | Optional Overlapping | CHAR | 1 | 0 | — | UEKANKZ |
|  | `FLIES` | Flow Manufacturing | CHAR | 1 | 0 | — | FLIESSKZ |
|  | `ZEIMU` | Unit for the Minimum Overlap Time | UNIT | 3 | 0 | T006 | DZEIMU |
|  | `ZMINU` | Minimum Overlap Time | QUAN | 9 | 3 | — | DZMINU |
|  | `MINWE` | Minimum Send-Ahead Quantity | QUAN | 13 | 3 | — | MINWEI |
|  | `SPMUS` | Splitting Required | CHAR | 1 | 0 | — | SPLITTUNG |
|  | `SPLIM` | Maximum Number of Splits | DEC | 3 | 0 | — | SPLITTANZ |
|  | `ZEIMB` | Unit for the Minimum Processing Time | UNIT | 3 | 0 | T006 | DZEIMB |
|  | `ZMINB` | Minimum Processing Time | QUAN | 9 | 3 | — | DZMINB |
|  | `ZEILM` | Unit for the Maximum Wait Time | UNIT | 3 | 0 | T006 | DZEILM |
|  | `ZLMAX` | Maximum Wait Time | QUAN | 9 | 3 | — | DZLMAX |
|  | `ZEILP` | Unit for the Required Wait Time | UNIT | 3 | 0 | T006 | DZEILP |
|  | `ZLPRO` | Minimum Wait Time | QUAN | 9 | 3 | — | DZLPRO |
|  | `ZEIWN` | Unit for the Standard Queue Time | UNIT | 3 | 0 | T006 | DZEIWN |
|  | `ZWNOR` | Standard Queue Time | QUAN | 9 | 3 | — | DZWNOR |
|  | `ZEIWM` | Unit for the Minimum Queue Time | UNIT | 3 | 0 | T006 | DZEIWM |
|  | `ZWMIN` | Minimum Queue Time | QUAN | 9 | 3 | — | DZWMIN |
|  | `ZEITN` | Unit for the standard move time | UNIT | 3 | 0 | T006 | DZEITN |
|  | `ZTNOR` | Standard Move Time | QUAN | 9 | 3 | — | DZTNOR |
|  | `ZEITM` | Unit for the minimum move time | UNIT | 3 | 0 | T006 | DZEITM |
|  | `ZTMIN` | Minimum Move Time | QUAN | 9 | 3 | — | DZTMIN |
|  | `ABLIPKZ` | Teardown and Wait Occur in Parallel | CHAR | 1 | 0 | — | ABLIPKZ |
|  | `RSTRA` | Reduction Strategy per Operation | CHAR | 2 | 0 | T499Q | RSTRA |
|  | `BZOFFB` | Reference Date for Start of Sub-Operation | CHAR | 2 | 0 | TCA54 | CP_OBZOFFB |
|  | `OFFSTB` | Offset to sub-operation start | QUAN | 5 | 0 | — | CP_OOFFSTB |
|  | `EHOFFB` | Unit for Offset to Start | UNIT | 3 | 0 | T006 | CP_OEHOFFB |
|  | `BZOFFE` | Reference Date for Finish of Sub-Operation | CHAR | 2 | 0 | TCA54 | CP_OBZOFFE |
|  | `OFFSTE` | Offset to sub-operation finish | QUAN | 5 | 0 | — | CP_OOFFSTE |
|  | `EHOFFE` | Unit for Offset to Finish | UNIT | 3 | 0 | T006 | CP_OEHOFFE |
|  | `SORTL` | Sort Term for Non-Stock Info Records | CHAR | 10 | 0 | — | SORTI |
|  | `LIFNR` | Account Number of Supplier | CHAR | 10 | 0 | LFA1 | LIFNR |
|  | `PLIFZ` | Planned Delivery Time in Days | DEC | 3 | 0 | — | PLIFZ |
|  | `PREIS` | Net Price in Purchasing Info Record | CURR | 11 | 2 | — | IPREI |
|  | `PEINH` | Price unit | DEC | 5 | 0 | — | EPEIN |
|  | `SAKTO` | Cost Element | CHAR | 10 | 0 | CSKA | KSTAR |
|  | `WAERS` | Currency Key | CUKY | 5 | 0 | TCURC | WAERS |
|  | `INFNR` | Number of purchasing info record | CHAR | 10 | 0 | EINA | INFNR |
|  | `ESOKZ` | Purchasing info record category | CHAR | 1 | 0 | — | ESOKZ |
|  | `EKORG` | Purchasing organization | CHAR | 4 | 0 | T024E | EKORG |
|  | `EKGRP` | Purchasing Group for External Processing Activity | CHAR | 3 | 0 | T024 | VG_EKGRP |
|  | `KZLGF` | Indicator: Lot-Size-Independent External Processing | CHAR | 1 | 0 | — | KZLGF |
|  | `MATKL` | Material Group | CHAR | 9 | 0 | T023 | MATKL |
|  | `DAUNO` | Normal duration of the activity | QUAN | 5 | 1 | — | DAUNOR |
|  | `DAUNE` | Normal duration/unit | UNIT | 3 | 0 | T006 | DAUNORE |
|  | `DAUMI` | Minimum activity duration | QUAN | 5 | 1 | — | DAUMIN |
|  | `DAUME` | Unit for the minimum duration | UNIT | 3 | 0 | T006 | DAUMINE |
|  | `DDEHN` | Indicator: flexible duration | CHAR | 1 | 0 | — | DAUDEHN |
|  | `EINSA` | Constraint on the basic start date for the activity | CHAR | 1 | 0 | — | EINSCHRA |
|  | `EINSE` | Constraint on the finish date of the activity | CHAR | 1 | 0 | — | EINSCHRE |
|  | `ARBEI` | Work involved in the activity | QUAN | 7 | 1 | — | ARBEIT |
|  | `ARBEH` | Unit for work | UNIT | 3 | 0 | T006 | ARBEITE |
|  | `ANZZL` | Number of capacities required | INT1 | 3 | 0 | — | ANZKAP |
|  | `PRZNT` | Work percentage | INT1 | 3 | 0 | — | APROZENT |
|  | `VERTL` | Distribution function for capacity requirements | CHAR | 2 | 0 | T498 | VERTEILUNG |
|  | `MLSTN` | Usage | CHAR | 5 | 0 | T433 | MILESTONE |
|  | `PPRIO` | Priority | CHAR | 2 | 0 | — | PRIORITAET |
|  | `BUKRS` | Company Code | CHAR | 4 | 0 | T001 | BUKRS |
|  | `SLWID` | Key word ID for user-defined fields | CHAR | 7 | 0 | TCN00 | SLWID |
|  | `USR00` | User field with 20 characters | CHAR | 20 | 0 | — | USRCHAR20 |
|  | `USR01` | User field with 20 characters | CHAR | 20 | 0 | — | USRCHAR20 |
|  | `USR02` | User Field with 10 Characters | CHAR | 10 | 0 | — | USRCHAR10 |
|  | `USR03` | User Field with 10 Characters | CHAR | 10 | 0 | — | USRCHAR10 |
|  | `USR04` | User field for quantity (length 10.3) | QUAN | 13 | 3 | — | USRQUAN13 |
|  | `USE04` | User field: Unit for quantity fields | UNIT | 3 | 0 | T006 | USRUNIT |
|  | `USR05` | User field for quantity (length 10.3) | QUAN | 13 | 3 | — | USRQUAN13 |
|  | `USE05` | User field: Unit for quantity fields | UNIT | 3 | 0 | T006 | USRUNIT |
|  | `USR06` | User-defined field for values (length 10,3) | CURR | 13 | 3 | — | USRCURR13 |
|  | `USE06` | User field: Unit for value fields | CUKY | 5 | 0 | TCURC | USRCUKY |
|  | `USR07` | User-defined field for values (length 10,3) | CURR | 13 | 3 | — | USRCURR13 |
|  | `USE07` | User field: Unit for value fields | CUKY | 5 | 0 | TCURC | USRCUKY |
|  | `USR08` | User field for date | DATS | 8 | 0 | — | USRDATE |
|  | `USR09` | User field for date | DATS | 8 | 0 | — | USRDATE |
|  | `USR10` | User-defined field: Indicator for reports | CHAR | 1 | 0 | — | USRFLAG |
|  | `USR11` | User-defined field: Indicator for reports | CHAR | 1 | 0 | — | USRFLAG |
|  | `ANFKO` | Requesting Cost Center | CHAR | 10 | 0 | CSKS | ANFKO |
|  | `ANFKOKRS` | Controlling area of the requesting cost center | CHAR | 4 | 0 | TKA01 | ANFKOKRS |
|  | `KAPAR` | Capacity category | CHAR | 3 | 0 | TC26 | KAPART |
|  | `INDET` | Key for calculation | CHAR | 1 | 0 | — | INDET |
|  | `LARNT` | Activity Type | CHAR | 6 | 0 | CSLA | LSTAR |
|  | `PRKST` | Costs in the activity | CURR | 11 | 2 | — | PRKST |
|  | `QRASTERMNG` | Quantity for Grid Point Definition | DEC | 5 | 2 | — | QRASTERMNG |
|  | `QRASTEREH` | Grid Unit of Measure | UNIT | 3 | 0 | T006 | QRASTEREH |
|  | `ANLZU` | System Condition | CHAR | 1 | 0 | T357M | ANLZU |
|  | `ISTRU` | Assembly | CHAR | 40 | 0 | MARA | ISTRU |
|  | `ISTTY` | BOM category | CHAR | 1 | 0 | — | STLTY |
|  | `ISTNR` | Bill of Material | CHAR | 8 | 0 | — | STNUM |
|  | `ISTKN` | BOM item node number | NUMC | 8 | 0 | — | STLKN |
|  | `ISTPO` | Internal counter | NUMC | 8 | 0 | — | CIM_COUNT |
|  | `IUPOZ` | Subitem Number | CHAR | 4 | 0 | — | UPOSZ |
|  | `EBORT` | Installation Point for Subitem | CHAR | 20 | 0 | — | EBORT |
|  | `KALID` | Factory Calendar | CHAR | 2 | 0 | TFACD | WFCID |
|  | `FRSP` | Earliest possible activity / Latest possible activity | CHAR | 1 | 0 | — | FRSP |
|  | `VERTN` | Distr.cap.reqmts (plant maint.,process order, network) | CHAR | 8 | 0 | TC29 | CR_VERTN |
|  | `ZGR01` | Key for performance efficiency rate | CHAR | 3 | 0 | TC31 | IDZEITGRAD |
|  | `ZGR02` | Key for performance efficiency rate | CHAR | 3 | 0 | TC31 | IDZEITGRAD |
|  | `ZGR03` | Key for performance efficiency rate | CHAR | 3 | 0 | TC31 | IDZEITGRAD |
|  | `ZGR04` | Key for performance efficiency rate | CHAR | 3 | 0 | TC31 | IDZEITGRAD |
|  | `ZGR05` | Key for performance efficiency rate | CHAR | 3 | 0 | TC31 | IDZEITGRAD |
|  | `ZGR06` | Key for performance efficiency rate | CHAR | 3 | 0 | TC31 | IDZEITGRAD |
|  | `MDLID` | Model ID for charge calculation | CHAR | 4 | 0 | — | MDLID |
|  | `RUZUS` | Key: rounding and additional values | CHAR | 4 | 0 | TCERS | RUZUS |
|  | `BMEIH` | Operation order quantity unit | UNIT | 3 | 0 | T006 | BMEIH |
|  | `BMVRG` | Purchase Order Quantity: Operation | QUAN | 13 | 3 | — | BMVRG |
|  | `CKSELKZ` | Indicator for Relevancy to Costing | CHAR | 1 | 0 | TCK08 | CK_SELKZ |
|  | `KALKZ` | Cost | CHAR | 1 | 0 | — | CK_KALKZ |
|  | `NPRIO` | Priority | CHAR | 1 | 0 | TCN07 | NW_PRIO |
|  | `PVZKN` | Number of the Task List Node | NUMC | 8 | 0 | — | PLNKN |
|  | `PHFLG` | Indicator: Phase | CHAR | 1 | 0 | — | PHFLG |
|  | `PHSEQ` | Control Recipe Destination | CHAR | 2 | 0 | TC52 | PHSEQ |
|  | `KNOBJ` | Number of Object with Assigned Dependencies | NUMC | 18 | 0 | — | KNOBJ |
|  | `ERFSICHT` | Recording View | CHAR | 2 | 0 | — | QERFSICHT |
|  | `PSPNR` | Standard WBS element | NUMC | 8 | 0 | PRPSS | PS_SPS_ELE |
|  | `QLOTYPE` | Object Type | CHAR | 2 | 0 | T778O | OTYPE |
|  | `QLOBJEKTID` | Object ID | NUMC | 8 | 0 | — | OBJEKTID |
|  | `QLKAPAR` | Capacity category | CHAR | 3 | 0 | TC26 | KAPART |
|  | `QKZPRZEIT` | Interval = Time (Time-Related) | CHAR | 1 | 0 | — | QKZPRZEIT |
|  | `QKZZTMG1` | Quantity Confirmation for Each Partial Lot | CHAR | 1 | 0 | — | QKZZTMG1 |
|  | `QKZPRMENG` | Inspection Cycle = Quantity (Quantity-Reference) | CHAR | 1 | 0 | — | QKZPRMENG |
|  | `QKZPRFREI` | Interval Without Reference to Time or Quantity | CHAR | 1 | 0 | — | QKZPRFREI |
|  | `QRASTZEHT` | Time Unit | UNIT | 3 | 0 | — | QRASTZEHT |
|  | `QRASTZFAK` | Time Factor | DEC | 5 | 2 | — | QRASTZFAK |
|  | `QRASTMENG` | Quantity Between Two Inspections | QUAN | 13 | 3 | — | QRASTMENG |
|  | `QPPKTABS` | Flow Variants for Inspection Point Completion | CHAR | 1 | 0 | — | QPPKTABS |
|  | `KRIT1` | Planning object | CHAR | 18 | 0 | — | PLOBJ |
|  | `CLASSID` | Internal Class Number | NUMC | 10 | 0 | — | CLINT |
|  | `PACKNO` | Package number | NUMC | 10 | 0 | — | PACKNO |
|  | `EBELN` | Purchasing Document Number | CHAR | 10 | 0 | — | EBELN |
|  | `EBELP` | Item Number of Purchasing Document | NUMC | 5 | 0 | EKPO | EBELP |
|  | `CAPOC` | Type of CAPP Calculation at Order Opening | NUMC | 1 | 0 | — | CAPOC |
|  | `FLG_CAPTXT` | Ind: CAPP text exists | CHAR | 1 | 0 | — | FLG_CAPTXT |
|  | `CN_WEIGHT` | Aggregation weight for POC (PS progress) | DEC | 8 | 0 | — | EV_WEIGHTD |
|  | `QKZTLSBEST` | Operation with Stock-Related Partial Lot Assignment | CHAR | 1 | 0 | — | QKZTLSBEST |
|  | `AUFKT` | Execution Factor | DEC | 3 | 0 | — | AFAKT |
|  | `DAFKT` | Average execution factor | DEC | 5 | 2 | — | DFAKT |
|  | `RWFAK` | Rework factor (is not used yet) | DEC | 5 | 3 | — | RWFAK |
|  | `AAUFG` | Indicator: Work center operation set | CHAR | 1 | 0 | — | AAUFG |
|  | `VERDART` | Cumulation Type | CHAR | 1 | 0 | — | VERDART |
|  | `UAVO_AUFL` | Suboperations Do Not Apply to Order | CHAR | 1 | 0 | — | UAVO_AUFL |
|  | `FRDLB` | Indicator: External Processing Operation with Subcontracting | CHAR | 1 | 0 | — | CO_FRDLB |
|  | `QPART` | Inspection Type | CHAR | 8 | 0 | — | QPART |
|  | `PRZ01` | Business Process | CHAR | 12 | 0 | — | CO_PRZNR |
|  | `TAKT` | takt within a line segment | NUMC | 4 | 0 | — | LD_TAKT |
|  | `OPRID` | External Operation ID | CHAR | 8 | 0 | — | CP_OPRID |
|  | `NVADD` | Indicator for Non-Value-Added Operations | CHAR | 1 | 0 | — | LD_NVADD |
|  | `EVGEW` | Aggregation weight for POC (PS progress) | DEC | 8 | 0 | — | EV_WEIGHTD |
|  | `RFPNT` | Reference point for BOM transfer | CHAR | 20 | 0 | TCNRFP | CN_RFPNT |
|  | `FLG_TSK_GROUP` | Group operation | CHAR | 1 | 0 | — | FLG_TSK_GROUP_TYPE |
|  | `ADPSP` | Reference Element PM/PS | CHAR | 40 | 0 | — | ADDCOMPARE_CORE |
|  | `VALID_TO` | Valid-to date | DATS | 8 | 0 | — | DATUB |
|  | `LOEKZ_INHERITED` | Deletion Indicator | CHAR | 1 | 0 | — | LKENZ |
|  | `DUMMY_PLPO_INCL_EEW_PS` | Custom Fields: Dummy for Use in Extension Includes | CHAR | 1 | 0 | — | CFD_DUMMY |
|  | `TPLNR` | Functional Location | CHAR | 30 | 0 | — | TPLNR |
|  | `EQUNR` | Equipment Number | CHAR | 18 | 0 | — | EQUNR |
|  | `MES_OPERID` | Key of an Operation from an ME System | CHAR | 48 | 0 | — | CO_MES_INT_OPERID |
|  | `MES_STEPID` | Key of a Step in a Routing (SAP ME) | CHAR | 6 | 0 | — | CO_MES_INT_STEPID |
|  | `MANU_PROC` | Manufacturing Process | CHAR | 20 | 0 | RTG_MANU_PROC | RTG_MANU_PROCESS |
|  | `VERSN` | Routing Version | CHAR | 4 | 0 | — | PLNVERSN |
|  | `VERSN_SOURCE` | Source Routing Version | CHAR | 4 | 0 | — | PLNVERSN_SOURCE_VERSN |
|  | `VERSN_SOURCE_PLNKN` | Task List Version: Number of source list node | NUMC | 8 | 0 | — | PLNVERSN_SOURCE_PLNKN |
|  | `VERSN_TRACK_GUID` | Task List GUID | RAW | 16 | 0 | — | CP_GUID |
|  | `FAV_GUID` | 16-byte UID in 32 chars (hexadecimal) | CHAR | 32 | 0 | — | SYSUUID_C32 |
|  | `FAV_VERSN` | Template Version | NUMC | 10 | 0 | — | MPE_RTG_TEMPLATE_VERSN |
|  | `FAV_GUID_OLD` | 16-byte UID in 32 chars (hexadecimal) | CHAR | 32 | 0 | — | SYSUUID_C32 |
|  | `FAV_VERSN_OLD` | Template Version | NUMC | 10 | 0 | — | MPE_RTG_TEMPLATE_VERSN |
|  | `CL_TYPE` | Checklists: Checklist type at operation | CHAR | 8 | 0 | EAM_CL_CU_TYPE | EAM_CL_TYPE |
|  | `EXECUTION_STAGE` | PRE MAIN POST | CHAR | 10 | 0 | * | EAM_PREMAINPOST |
|  | `/SAPMP/MET_LRCH` | Length Calculation Method | CHAR | 2 | 0 | — | /SAPMP/MET_LRCH |
|  | `/SAPMP/MAX_FERTL` | Maximum Production Length | QUAN | 13 | 3 | — | /SAPMP/MAX_FERTL |
|  | `/SAPMP/FIX_AS_J` | Fixed Scrap - Any Length | QUAN | 13 | 3 | — | /SAPMP/FIX_AS_J |
|  | `/SAPMP/FIX_AS_E` | Fixed Scrap - First Length | QUAN | 13 | 3 | — | /SAPMP/FIX_AS_E |
|  | `/SAPMP/FIX_AS_L` | Fixed Scrap - Last Length | QUAN | 13 | 3 | — | /SAPMP/FIX_AS_L |
|  | `/SAPMP/ABL_ZAHL` | Number of Run-In Lengths | NUMC | 6 | 0 | — | /SAPMP/ABL_ZAHL |
|  | `SUBPLNAL` | Subordinate Task List Group Counter | CHAR | 2 | 0 | — | SUBPLNAL |
|  | `SUBPLNNR` | Key for Subordinate Task List Group | CHAR | 8 | 0 | — | SUBPLNNR |
|  | `SUBPLNTY` | Task List Type: Subordinate Task List | CHAR | 1 | 0 | — | SUBPLNTY |
|  | `XEXCLTL` | Sign: Exclude Subordinate Task List (and in All Tree) | CHAR | 1 | 0 | — | XEXCLTL |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T006` | `MEINH`, `ZEIER`, `VGE01`, `VGE02`, `VGE03`, `VGE04`, `VGE05`, `VGE06` 等 25 个 |
| `CSLA` | `LAR01`, `LAR02`, `LAR03`, `LAR04`, `LAR05`, `LAR06`, `LARNT` |
| `TC31` | `ZGR01`, `ZGR02`, `ZGR03`, `ZGR04`, `ZGR05`, `ZGR06` |
| `TCURC` | `WAERS`, `USE06`, `USE07` |
| `TC26` | `KAPAR`, `QLKAPAR` |
| `TCA54` | `BZOFFB`, `BZOFFE` |
| `AENR` | `AENNR` |
| `CSKA` | `SAKTO` |
| `CSKS` | `ANFKO` |
| `EAM_CL_CU_TYPE` | `CL_TYPE` |
| `EINA` | `INFNR` |
| `EKPO` | `EBELP` |
| `LFA1` | `LIFNR` |
| `MARA` | `ISTRU` |
| `PRPSS` | `PSPNR` |
| `RTG_MANU_PROC` | `MANU_PROC` |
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
| `T778O` | `QLOTYPE` |
| `TC29` | `VERTN` |
| `TC52` | `PHSEQ` |
| `TCA01` | `PLNTY` |
| `TCERS` | `RUZUS` |
| `TCK08` | `CKSELKZ` |
| `TCN00` | `SLWID` |
| `TCN07` | `NPRIO` |
| `TCNRFP` | `RFPNT` |
| `TFACD` | `KALID` |
| `TKA01` | `ANFKOKRS` |
| `TSP03` | `PDEST` |
