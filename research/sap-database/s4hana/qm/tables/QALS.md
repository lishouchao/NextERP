# QALS — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table QALS.

- **字段总数**: 269
- **主键字段**: 2
- **所属模块**: QM 质量管理
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDANT` | Client | CLNT | 3 |
| 2 | `PRUEFLOS` | Inspection Lot Number | NUMC | 12 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDANT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `PRUEFLOS` | Inspection Lot Number | NUMC | 12 | 0 | — | QPLOS |
|  | `WERK` | Plant | CHAR | 4 | 0 | T001W | WERKS_D |
|  | `ART` | Inspection Type | CHAR | 8 | 0 | TQ30 | QPART |
|  | `HERKUNFT` | Inspection Lot Origin | CHAR | 2 | 0 | TQ31 | QHERK |
|  | `OBJNR` | Object number | CHAR | 22 | 0 | ONR00 | J_OBJNR |
|  | `OBTYP` | Object Type | CHAR | 3 | 0 | TJ03 | J_OBTYP |
|  | `STSMA` | Status Profile | CHAR | 8 | 0 | TJ20 | J_STSMA |
|  | `QMATAUTH` | Material Authorization Group for Activities in QM | CHAR | 6 | 0 | TQ01B | QMATAUTH |
|  | `STAT11` | GR Blocked Stock | CHAR | 1 | 0 | — | KZWES |
|  | `INSMK` | Quantity Is or Was in Inspection Stock | CHAR | 1 | 0 | — | QVINSMK |
|  | `STAT01` | Inspection Lot Is Created Automatically | CHAR | 1 | 0 | — | QSTAT01 |
|  | `STAT02` | Partial Lots Exist | CHAR | 1 | 0 | — | QKZQALT |
|  | `STAT04` | Data Record Was Changed Using Customer Exit | CHAR | 1 | 0 | — | QUSER_EXIT |
|  | `STAT06` | Record Appraisal Costs in Individual QM Order | CHAR | 1 | 0 | — | QKZPRFKOST |
|  | `STAT07` | Inspection with Inspection Points | CHAR | 1 | 0 | — | QKZFERTPRF |
|  | `STAT08` | Automatic Usage Decision Planned | CHAR | 1 | 0 | — | QAUTO_VE |
|  | `STAT09` | Source Inspection | CHAR | 1 | 0 | — | QABNAHMPRF |
|  | `STAT10` | Inspection Specifications from Configuration | CHAR | 1 | 0 | — | QCONF |
|  | `STAT14` | Completion of Short-Term Inspection | CHAR | 1 | 0 | — | QSTAT14 |
|  | `STAT16` | Inspection Specifications from Batch Determination | CHAR | 1 | 0 | — | QCHARG |
|  | `STAT18` | Control of Inspection Lot Creation (Lot Summary) | CHAR | 1 | 0 | — | Q1WELOS |
|  | `STAT19` | Documentation Required for Inspection Lot | CHAR | 1 | 0 | — | QSTAT19 |
|  | `STAT20` | Inspection Plan Required | CHAR | 1 | 0 | — | QSTAT20 |
|  | `STAT21` | Enter Sample Manually | CHAR | 1 | 0 | — | QSTAT21 |
|  | `STAT22` | Inspect with Material Specification | CHAR | 1 | 0 | — | QSPEZUEBER |
|  | `STAT23` | Inspection Lot Approval | CHAR | 1 | 0 | — | QKZGENLOS |
|  | `STAT24` | Digital Signature for Insp. Lot in Results Recording | CHAR | 1 | 0 | — | SIG_IL_RES |
|  | `STAT25` | Digital Signature for Insp. Lot When Usage Decision Made | CHAR | 1 | 0 | — | SIG_IL_USA |
|  | `STAT29` | Digital Signature for Confirmation of Sample Drawing | CHAR | 1 | 0 | — | SIG_IL_SDR |
|  | `STAT26` | Approved Batch Record Required | CHAR | 1 | 0 | — | XGCHP |
|  | `STAT27` | Inspection Lot is an R/2 Inspection Lot | CHAR | 1 | 0 | — | QSTAT27 |
|  | `STAT28` | Select Characteristics Manually | CHAR | 1 | 0 | — | QSTAT28 |
|  | `STAT31` | Trigger Sample Calculation Manually | CHAR | 1 | 0 | — | QSTAT31 |
|  | `STAT34` | Stock Postings Completed | CHAR | 1 | 0 | — | QSTAT34 |
|  | `STAT35` | Usage Decision Has Been Made | CHAR | 1 | 0 | — | QSTAT35 |
|  | `STAT45` | Material as Dynamic Modification Criterion | CHAR | 1 | 0 | — | QSTAT45 |
|  | `STAT46` | Supplier as Dynamic Modification Criterion | CHAR | 1 | 0 | — | QSTAT46 |
|  | `STAT47` | Manufacturer as Dynamic Modification Criterion | CHAR | 1 | 0 | — | QSTAT47 |
|  | `STAT48` | Customer as Dynamic Modification Criterion | CHAR | 1 | 0 | — | QSTAT48 |
|  | `STAT49` | Machine as Dynamic Modification Criterion | CHAR | 1 | 0 | — | QSTAT49 |
|  | `STAT50` | Project as Dynamic Modification Criterion | CHAR | 1 | 0 | — | QSTAT50 |
|  | `KZSKIPLOT` | Lot Skipped | CHAR | 1 | 0 | — | QKZSKIPLOT |
|  | `DYN` | Skips Allowed | CHAR | 1 | 0 | — | QDYN |
|  | `HPZ` | 100% Inspection | CHAR | 1 | 0 | — | QHPZ |
|  | `EIN` | Serial Numbers Possible | CHAR | 1 | 0 | — | QEINZ |
|  | `ANZSN` | Number of serial numbers | INT4 | 10 | 0 | — | ANZSN |
|  | `KZDYNERF` | Dynamic Modification Is Carried Out | CHAR | 1 | 0 | — | QKZDYNERF |
|  | `DYNHEAD` | Level at Which Dynamic Modification Parameters Are Defined | CHAR | 1 | 0 | TQ39A | QDYNHEAD |
|  | `STPRVER` | Sampling Procedure | CHAR | 8 | 0 | QDSV | QSTPRVER |
|  | `EXTNUM` | External Numbering of Units to Be Inspected | CHAR | 1 | 0 | TQ12 | QEXTNUM |
|  | `STAFO` | Update Group for statistics update | CHAR | 6 | 0 | TMCB | STAFO |
|  | `STAT30` | Origin of Inspection Lot Unit of Measure for LIS Interface | CHAR | 1 | 0 | — | QUNITORIGIN |
|  | `QINFSTATUS` | QINF Status | CHAR | 8 | 0 | — | QINFSTATUS |
|  | `ENSTEHDAT` | Date in Time Zone Where Lot Created | DATS | 8 | 0 | — | QENTST |
|  | `ENTSTEZEIT` | Time in Time Zone Where Lot Created | TIMS | 6 | 0 | — | QENTSTZEIT |
|  | `ERSTELLER` | Name of User Who Created the Data Record | CHAR | 12 | 0 | — | QERSTELLER |
|  | `ERSTELDAT` | System Date on Which Data Record Was Created | DATS | 8 | 0 | — | QDATUMERST |
|  | `ERSTELZEIT` | System Time of Lot Creation | TIMS | 6 | 0 | — | QERSTEZEIT |
|  | `AENDERER` | Name of User Who Last Changed Data Record | CHAR | 12 | 0 | — | QAENDERER |
|  | `AENDERDAT` | System Date on Which Data Record Was Changed | DATS | 8 | 0 | — | QDATUMAEND |
|  | `AENDERZEIT` | System Time of Lot Change | TIMS | 6 | 0 | — | QAENDEZEIT |
|  | `CHANGEDDATETIME` | UTC Time Stamp in Short Form (YYYYMMDDhhmmss) | DEC | 15 | 0 | — | TZNTSTMPS |
|  | `PASTRTERM` | Start Date of Inspection in Local Time Zone | DATS | 8 | 0 | — | QPRSTART |
|  | `PASTRZEIT` | Inspection Start Time in Local Time Zone | TIMS | 6 | 0 | — | QSTARTZEIT |
|  | `PAENDTERM` | End Date of Inspection in Local Time Zone | DATS | 8 | 0 | — | QPRENDE |
|  | `PAENDZEIT` | Inspection End Time in Local Time Zone | TIMS | 6 | 0 | — | QENDEZEIT |
|  | `PLNTY` | Task List Type | CHAR | 1 | 0 | TCA01 | PLNTY |
|  | `PLNNR` | Key for Task List Group | CHAR | 8 | 0 | — | PLNNR |
|  | `PPLVERW` | Task List Usage | CHAR | 3 | 0 | T411 | PLN_VERWE |
|  | `PLNAL` | Group Counter | CHAR | 2 | 0 | — | PLNAL |
|  | `ZAEHL` | Internal counter | NUMC | 8 | 0 | — | CIM_COUNT |
|  | `ZKRIZ` | Counter for Additional Criteria | NUMC | 7 | 0 | — | DZKRIZ |
|  | `STAT15` | Production Resource/Tool Saved for Insp. Lot | CHAR | 1 | 0 | — | QFHM_MODE |
|  | `SLWBEZ` | Identifier for Inspection Point Field Combination | CHAR | 3 | 0 | TQ79 | QSLWBEZ |
|  | `STAT13` | Inspection Point Type | CHAR | 1 | 0 | — | QPPKTTYP |
|  | `PPKZTLZU` | Partial Lot Assignment in an Inspection During Production | CHAR | 1 | 0 | — | QPPKZTLZU |
|  | `ZAEHL1` | Internal counter | NUMC | 8 | 0 | — | CIM_COUNT |
|  | `PRBNAVERF` | Sample-Drawing Procedure | CHAR | 8 | 0 | QPRVK | QPRZIEHVER |
|  | `PRBNAVV` | Version No. of the Sample-Drawing Procedure | CHAR | 6 | 0 | — | QVERSNPRZV |
|  | `STAT12` | Confirmation Required for Sample Drawing | CHAR | 1 | 0 | — | QKZQUIT |
|  | `SELMATNR` | Material Number | CHAR | 40 | 0 | MARA | MATNR |
|  | `SELREVLV` | Revision Level | CHAR | 2 | 0 | — | REVLV |
|  | `SELWERK` | Plant | CHAR | 4 | 0 | T001W | WERKS_D |
|  | `SELLIFNR` | Vendor's account number | CHAR | 10 | 0 | LFA1 | ELIFN |
|  | `STAT17` | Manufacturer Part No. Processing Active | CHAR | 1 | 0 | — | QHERST |
|  | `SELHERST` | Number of Manufacturer | CHAR | 10 | 0 | LFA1 | QLIFNR |
|  | `SELKUNNR` | Account number of customer | CHAR | 10 | 0 | KNA1 | EKUNN |
|  | `SELPPLVERW` | Task List Usage | CHAR | 3 | 0 | T411 | PLN_VERWE |
|  | `GUELTIGAB` | Key Date for Selecting Records or Changing Task Lists | DATS | 8 | 0 | — | QSTICHTAG |
|  | `AUFNR` | Order Number | CHAR | 12 | 0 | AUFK | AUFNR |
|  | `AUFPL` | Routing number of operations in the order | NUMC | 10 | 0 | — | CO_AUFPL |
|  | `CUOBJ` | Configuration (internal object number) | NUMC | 18 | 0 | — | CUOBJ |
|  | `CUOBJ_CH` | Internal object number of the batch classification | NUMC | 18 | 0 | — | CUOBJ_CH |
|  | `VERID` | Production Version | CHAR | 4 | 0 | MKAL | VERID |
|  | `SA_AUFNR` | Run schedule header number | CHAR | 12 | 0 | SAFK | SA_AUFNR |
|  | `CVP_XBLCK` | Business Purpose Completed Flag | CHAR | 1 | 0 | — | CVP_XBLCK |
|  | `KUNNR` | Customer (Ship-To Party) | CHAR | 10 | 0 | KNA1 | QKUNWE |
|  | `LIFNR` | Vendor's account number | CHAR | 10 | 0 | LFA1 | ELIFN |
|  | `HERSTELLER` | Number of Manufacturer | CHAR | 10 | 0 | LFA1 | QLIFNR |
|  | `EMATNR` | Material number corresponding to manufacturer part number | CHAR | 40 | 0 | MARA | EMATN |
|  | `MATNR` | Material Number | CHAR | 40 | 0 | MARA | MATNR |
|  | `REVLV` | Revision Level | CHAR | 2 | 0 | — | REVLV |
|  | `XCHPF` | Batch Management Requirement Indicator | CHAR | 1 | 0 | — | XCHPF |
|  | `CHARG` | Batch Number | CHAR | 10 | 0 | MCH1 | CHARG_D |
|  | `LAGORTCHRG` | Storage location | CHAR | 4 | 0 | MCHB | LGORT_D |
|  | `ZEUGNISBIS` | Valid-To Date for Batch Certificate | DATS | 8 | 0 | — | QZEUGBIS |
|  | `VFDAT` | Shelf Life Expiration or Best-Before Date | DATS | 8 | 0 | — | VFDAT |
|  | `LICHN` | Supplier Batch Number | CHAR | 15 | 0 | — | LICHN |
|  | `SOBKZ` | Special Stock Indicator | CHAR | 1 | 0 | T148 | SOBKZ |
|  | `PS_PSP_PNR` | Valuated Sales Order Stock WBS Element | NUMC | 8 | 0 | PRPS | MAT_PSPNR |
|  | `KDAUF` | Sales order number of valuated sales order stock | CHAR | 10 | 0 | — | MAT_KDAUF |
|  | `KDPOS` | Sales Order Item of Valuated Sales Order Stock | NUMC | 6 | 0 | — | MAT_KDPOS |
|  | `EKORG` | Purchasing organization | CHAR | 4 | 0 | T024E | EKORG |
|  | `EBELN` | Purchasing Document Number | CHAR | 10 | 0 | EKKO | EBELN |
|  | `EBELP` | Item Number of Purchasing Document | NUMC | 5 | 0 | EKPO | EBELP |
|  | `ETENR` | Delivery Schedule Line Counter | NUMC | 4 | 0 | EKET | EETEN |
|  | `BLART` | Document Type | CHAR | 2 | 0 | T003 | BLART |
|  | `MJAHR` | Material Document Year | NUMC | 4 | 0 | — | MJAHR |
|  | `MBLNR` | Number of Material Document | CHAR | 10 | 0 | — | MBLNR |
|  | `ZEILE` | Item in Material Document | NUMC | 4 | 0 | — | MBLPO |
|  | `BUDAT` | Posting Date in the Document | DATS | 8 | 0 | — | BUDAT |
|  | `BWART` | Movement type (inventory management) | CHAR | 3 | 0 | T156 | BWART |
|  | `WERKVORG` | Plant Where Stock for Inspection Lot Is Held | CHAR | 4 | 0 | T001W | QWERKVORG |
|  | `LAGORTVORG` | Storage Location for Inspection Lot Stock | CHAR | 4 | 0 | T001L | QLGORTVORG |
|  | `LGNUM` | Warehouse Number / Warehouse Complex | CHAR | 3 | 0 | T300 | LGNUM |
|  | `LGTYP` | Storage Type | CHAR | 3 | 0 | T301 | LGTYP |
|  | `LGPLA` | Storage Bin | CHAR | 10 | 0 | LAGP | LGPLA |
|  | `LS_KDAUF` | Sales Order Number | CHAR | 10 | 0 | — | KDAUF |
|  | `LS_KDPOS` | Item number in Sales Order | NUMC | 6 | 0 | — | KDPOS |
|  | `LS_VBELN` | Delivery | CHAR | 10 | 0 | — | VBELN_VL |
|  | `LS_POSNR` | Delivery Item | NUMC | 6 | 0 | — | POSNR_VL |
|  | `LS_ABRVW` | Delivery Category | CHAR | 3 | 0 | TVLV | QABRVW |
|  | `LS_ROUTE` | Route | CHAR | 6 | 0 | TVRO | ROUTE |
|  | `LS_LLAND` | Destination Country/Region | CHAR | 3 | 0 | T005 | LLAND |
|  | `LS_KUNAG` | Sold-to Party | CHAR | 10 | 0 | KNA1 | KUNAG |
|  | `LS_VKORG` | Sales Organization | CHAR | 4 | 0 | TVKO | VKORG |
|  | `LS_KDMAT` | Customer Material | CHAR | 35 | 0 | — | KDMAT |
|  | `SPRACHE` | Language Key | LANG | 1 | 0 | T002 | SPRAS |
|  | `KTEXTLOS` | Short Text | CHAR | 40 | 0 | — | QKURZTEXT |
|  | `LTEXTKZ` | Long Text Exists For Inspection Lot | CHAR | 1 | 0 | — | QLTEXTLOS |
|  | `KTEXTMAT` | Short Text for Inspection Object | CHAR | 40 | 0 | — | QKTEXTOBJ |
|  | `LS_EQUNR` | Equipment Number | CHAR | 18 | 0 | — | EQUNR |
|  | `LS_TPLNR` | Functional Location | CHAR | 30 | 0 | — | TPLNR |
|  | `ZUSMKZAEHL` | Number of Characteristics Recorded Additionally | INT2 | 5 | 0 | — | QZUSMKZHL |
|  | `OFFENNLZMK` | Number of Outstanding Short-Term Chars That Require Confirm. | INT2 | 5 | 0 | — | QOFFENLZMK |
|  | `OFFEN_LZMK` | Number of Outstanding Long-Term Chars That Require Confirm. | INT2 | 5 | 0 | — | QOFFELZMK |
|  | `LOSMENGE` | Inspection Lot Quantity | QUAN | 13 | 3 | — | QLOSMENGE |
|  | `MENGENEINH` | Base Unit of Measure for Inspection Lot Quantity | UNIT | 3 | 0 | T006 | QLOSMENGEH |
|  | `ANZGEB` | QM - No. of Containers | QUAN | 6 | 3 | — | QANZGEB |
|  | `GEBEH` | Lot Container | UNIT | 3 | 0 | T006 | QGEBEH |
|  | `LVS_STIKZ` | Indicator: what has happened to insp.sample (QM) in WM | CHAR | 1 | 0 | — | LVS_STIKZ |
|  | `LVS_STIMG` | Sample in base unit of measure provided by WM | QUAN | 13 | 3 | — | LVS_STIMG |
|  | `GESSTICHPR` | Inspection Sample Size | QUAN | 13 | 3 | — | QGESTICH |
|  | `EINHPROBE` | Base Unit of Measure for Sample Unit | UNIT | 3 | 0 | T006 | QPROBEMGEH |
|  | `DYNREGEL` | Dynamic Modification Rule | CHAR | 3 | 0 | QDDR | QDYNREGEL |
|  | `STAT44` | Time of Dynamic Modification in Inspection Lot | CHAR | 1 | 0 | — | QDYNTIME |
|  | `PRSTUFE` | Inspection Stage | NUMC | 4 | 0 | QDPS | QPRSTUFE |
|  | `PRSCHAERFE` | Inspection Severity | NUMC | 3 | 0 | QDEP | QPRSCHAERF |
|  | `LMENGE01` | Quantity Posted to Unrestricted-Use Stock | QUAN | 13 | 3 | — | QLMENGE01F |
|  | `LMENGE02` | Quantity Posted to Scrap | QUAN | 13 | 3 | — | QLMENGE02F |
|  | `LMENGE03` | Quantity Posted to Sample | QUAN | 13 | 3 | — | QLMENGE03F |
|  | `LMENGE04` | Quantity Posted to Blocked Stock | QUAN | 13 | 3 | — | QLMENGE04F |
|  | `LMENGE05` | Quantity Posted to Reserves | QUAN | 13 | 3 | — | QLMENGE05F |
|  | `LMENGE06` | Quantity Posted to Another Material | QUAN | 13 | 3 | — | QLMENGE06F |
|  | `MATNRNEU` | Material Number to Which the Quantity is Posted | CHAR | 40 | 0 | MARA | QMATNRNEU |
|  | `CHARGNEU` | Batch to Which Goods Are Transferred | CHAR | 10 | 0 | MCH1 | QCHARGNEU |
|  | `LMENGE07` | Quantity Returned to Vendor | QUAN | 13 | 3 | — | QLMENGE07F |
|  | `LMENGE08` | Other Quantity Posted from Inspection Lot Stock | QUAN | 13 | 3 | — | QLMENGE08F |
|  | `LMENGE09` | Other Quantity (2) Posted from Inspection Lot Stock | QUAN | 13 | 3 | — | QLMENGE09F |
|  | `LMENGEZUB` | Quantity That Must Be Posted | QUAN | 13 | 3 | — | QLMENGEZUB |
|  | `LMENGELZ` | Sample Quantity for Long-Term Characteristics | QUAN | 13 | 3 | — | QLMENGELZ |
|  | `LMENGEPR` | Quantity Actually Inspected | QUAN | 13 | 3 | — | QLMENGEPR |
|  | `LMENGEZER` | Quantity Destroyed During Inspection | QUAN | 13 | 3 | — | QLMENGEZER |
|  | `LMENGEIST` | Actual Lot Quantity | QUAN | 13 | 3 | — | QLMENGEIST |
|  | `LMENGESCH` | Defective Quantity in Inspected Quantity | QUAN | 13 | 3 | — | QLMENGESCH |
|  | `LTEXTKZBB` | Logs Exist for Usage Decision | CHAR | 1 | 0 | — | QLTEXTKZBB |
|  | `ANTEIL` | Share of Scrap in Inspection Lot | FLTP | 16 | 16 | — | QAUSANTEIL |
|  | `QKZVERF` | Procedure for Calculating Quality Score | CHAR | 2 | 0 | TQ06 | QKZVERF |
|  | `STAT03` | Usage Decision Mode (UD Origin) | CHAR | 1 | 0 | — | QMODUS_UD |
|  | `QPMATLOS` | Allowed Share of Scrap | FLTP | 16 | 16 | — | QPMATLOS |
|  | `AUFNR_CO` | Order Number for Recording Appraisal Costs | CHAR | 12 | 0 | AUFK | QAUFNR_CO |
|  | `KZVBR` | Consumption posting | CHAR | 1 | 0 | — | KZVBR |
|  | `KNTTP` | Account Assignment Category | CHAR | 1 | 0 | T163K | KNTTP |
|  | `PSTYP` | Item category in purchasing document | CHAR | 1 | 0 | T163 | PSTYP |
|  | `STAT05` | Account Assignment Key: Inspection Lot | CHAR | 1 | 0 | — | QKZQALSKNT |
|  | `KOSTL` | Cost Center | CHAR | 10 | 0 | CSKS | KOSTL |
|  | `AUFPS` | Item Number of Reservation / Dependent Requirements | NUMC | 4 | 0 | — | RSPOS |
|  | `ANLN1` | Main Asset Number | CHAR | 12 | 0 | ANLH | ANLN1 |
|  | `ANLN2` | Asset Subnumber | CHAR | 4 | 0 | ANLA | ANLN2 |
|  | `KONT_PSPNR` | Work Breakdown Structure Element (WBS Element) | NUMC | 8 | 0 | PRPS | PS_PSP_PNR |
|  | `NPLNR` | Network Number for Account Assignment | CHAR | 12 | 0 | AUFK | NPLNR |
|  | `APLZL` | Internal counter | NUMC | 8 | 0 | — | CIM_COUNT |
|  | `KONT_KDAUF` | Sales Order Number | CHAR | 10 | 0 | — | KDAUF |
|  | `KONT_KDPOS` | Item number in Sales Order | NUMC | 6 | 0 | — | KDPOS |
|  | `IMKEY` | Internal Key for Real Estate Object | CHAR | 8 | 0 | — | IMKEY |
|  | `DABRZ` | Reference date for settlement | DATS | 8 | 0 | — | DABRBEZ |
|  | `KSTRG` | Cost Object | CHAR | 12 | 0 | CKPH | KSTRG |
|  | `PAOBJNR` | Profitability Segment Number (CO-PA) | NUMC | 10 | 0 | — | RKEOBJNR |
|  | `PRCTR` | Profit Center | CHAR | 10 | 0 | CEPC | PRCTR |
|  | `GSBER` | Business Area | CHAR | 4 | 0 | TGSB | GSBER |
|  | `KONTO` | G/L Account Number | CHAR | 10 | 0 | SKA1 | SAKNR |
|  | `KOKRS` | Controlling Area | CHAR | 4 | 0 | TKA01 | KOKRS |
|  | `BUKRS` | Company Code | CHAR | 4 | 0 | T001 | BUKRS |
|  | `SERNP` | Serial Number Profile | CHAR | 4 | 0 | T377P | SERAIL |
|  | `LOS_REF` | Inspection Lot Number Which Is Referenced | NUMC | 12 | 0 | QALS | QLOS_REF |
|  | `BEARBSTATU` | Field Not Used as of 3.0       Field Reserved for SAP | CHAR | 2 | 0 | — | Q_UNUSED02 |
|  | `STAT32` | Inspection Lot for Stability Study | CHAR | 1 | 0 | — | QSTABI |
|  | `STAT33` | Indicator: Multiple Specifications | CHAR | 1 | 0 | — | Q_MS_FLG |
|  | `STAT36` | Lot Has Partial Lots Without Insp. Point and Insp. Specs | CHAR | 1 | 0 | — | QTLS_WO_INSPPOINT |
|  | `STAT37` | Inspection Lot Is Blocked for Archiving | CHAR | 1 | 0 | — | QL_BLOCKED4ARCHIVING |
|  | `STAT38` | Field Not Used as of 3.0       Field Reserved for SAP | CHAR | 1 | 0 | — | Q_UNUSED01 |
|  | `STAT39` | Field Not Used as of 3.0       Field Reserved for SAP | CHAR | 1 | 0 | — | Q_UNUSED01 |
|  | `STAT40` | Field Not Used as of 3.0       Field Reserved for SAP | CHAR | 1 | 0 | — | Q_UNUSED01 |
|  | `STAT41` | Field Not Used as of 3.0       Field Reserved for SAP | CHAR | 1 | 0 | — | Q_UNUSED01 |
|  | `STAT42` | Field Not Used as of 3.0       Field Reserved for SAP | CHAR | 1 | 0 | — | Q_UNUSED01 |
|  | `STAT43` | Inspection Lot Created for First Article Inspection | CHAR | 1 | 0 | — | QINSP_FAI |
|  | `MENGU` | Field Not Used as of 3.0       Field Reserved for SAP | CHAR | 1 | 0 | — | Q_UNUSED01 |
|  | `KZPZADR` | Field Not Used as of 3.0       Field Reserved for SAP | CHAR | 1 | 0 | — | Q_UNUSED01 |
|  | `KZPRADR` | Field Not Used as of 3.0       Field Reserved for SAP | CHAR | 1 | 0 | — | Q_UNUSED01 |
|  | `ZUSCH` | Field Not Used as of 3.0       Field Reserved for SAP | CHAR | 1 | 0 | — | Q_UNUSED01 |
|  | `ZUSTD` | Field Not Used as of 3.0       Field Reserved for SAP | CHAR | 1 | 0 | — | Q_UNUSED01 |
|  | `KZERSTLIEF` | Field Not Used as of 3.0       Field Reserved for SAP | CHAR | 1 | 0 | — | Q_UNUSED01 |
|  | `KZERSTMUST` | Field Not Used as of 3.0       Field Reserved for SAP | CHAR | 1 | 0 | — | Q_UNUSED01 |
|  | `ADDON_DUMMY` | Dummy Field for ADDON Structures in QM | CHAR | 1 | 0 | — | QDUMMY |
|  | `WARPL` | Maintenance Plan | CHAR | 12 | 0 | MPLA | WARPL |
|  | `WAPOS` | Maintenance item | CHAR | 16 | 0 | — | WAPOS |
|  | `ABNUM` | Maintenance Plan Call Number | INT4 | 10 | 0 | — | ABNUM |
|  | `STRAT` | Maintenance Strategy | CHAR | 6 | 0 | T351 | STRAT |
|  | `TRIALID` | Trial Number | CHAR | 12 | 0 | — | RMXTE_TRIALID |
|  | `RESPONSIBLE` | Responsible | CHAR | 45 | 0 | — | ESEREALO |
|  | `INSP_DOC_NUMBER` | Inspection Document Number from External System | CHAR | 30 | 0 | — | QINSP_DOC_NUMBER |
|  | `LOG_SYSTEM` | Logical system | CHAR | 10 | 0 | — | LOGSYS |
|  | `GESSTICHPR_EXT` | Sample Size from External System | QUAN | 13 | 3 | — | QGESTICH_EXT |
|  | `EINHPROBE_EXT` | Unit of Measure of External Sample | UNIT | 3 | 0 | — | QPROBEMGEH_EXT |
|  | `PRIO_PUNKTE` | Priority Points | INT4 | 10 | 0 | — | QPRIO_PUNKTE |
|  | `SIGN_TYPE_RR` | Signature Type: Inspection Lot Results Recording | CHAR | 1 | 0 | — | SIGN_TYPE_RR |
|  | `SIGN_TYPE_UD` | Signature Type: Inspection Lot Usage Decision | CHAR | 1 | 0 | — | SIGN_TYPE_UD |
|  | `SIGN_TYPE_SM` | Signature Type: Sample Drawing | CHAR | 1 | 0 | — | SIGN_TYPE_SM |
|  | `SIGNSTRAT_RR` | Signature Strategy: Inspection Lot Results Recording | CHAR | 8 | 0 | — | SIGNSTRAT_RR |
|  | `SIGNSTRAT_UD` | Signature Strategy with Individual Signature: Usage Decision | CHAR | 8 | 0 | — | SIGNSTRAT_UD |
|  | `SIGNSTRAT_SM` | Signature Strategy w. Ind.Signature: Sample Drawing | CHAR | 8 | 0 | — | SIGNSTRAT_SM |
|  | `DUMMY_QALS_INCL_EEW_PS` | Dummy function in length 1 | CHAR | 1 | 0 | — | DUMMY |
|  | `LOT_GUID` | Internal Identification for Inspection Lot | RAW | 16 | 0 | — | QALS_GUID |
|  | `SETUP_ORIG` | Origin of Inspection Lot Setup | CHAR | 1 | 0 | — | QL_SETUP_ORIG |
|  | `EWM_IS_LOCAL` | X and Blank | CHAR | 1 | 0 | — | QKZ |
|  | `CAT_FROM` | Stock Type | CHAR | 2 | 0 | — | /LIME/STOCK_CATEGORY |
|  | `CATLOCN_TO` | Inspection Rule Argument: Location-Independent Stock Type | CHAR | 2 | 0 | * | /SCWM/DE_QCATLOCN |
|  | `PROCESS_STEP` | External Storage Process Step | CHAR | 4 | 0 | * | /SCWM/DE_PROCS |
|  | `COO` | Country/Region of Origin | CHAR | 3 | 0 | — | /SCWM/DE_COO |
|  | `INSP_GROUP` | Quality Inspection Group | CHAR | 4 | 0 | * | /SCWM/DE_QGRP |
|  | `INBOUND_PROC` | Inbound Inspection Process | CHAR | 1 | 0 | — | /SCWM/DE_QINB_PROC |
|  | `IOT_GUID` | GUID of Inspection Object Type | RAW | 16 | 0 | — | QIE_TV_IOBTYP_GUID |
|  | `RLGRP` | Inspection Rule Group | CHAR | 4 | 0 | * | /SCWM/DE_QRGRP |
|  | `EXCCODE` | Exception Code | CHAR | 4 | 0 | * | /SCWM/DE_EXCCODE |
|  | `WITHDRAWN_SAMPLE_QTY` | Withdrawn Quantity for External Sample Size | QUAN | 31 | 14 | — | /SCWM/DE_QDOC_WITHDRAWN_SAMPLE |
|  | `/CWM/LOSMENGE` | Inspection Lot Quantity in Parallel Unit of Measure | QUAN | 13 | 3 | — | /CWM/QLOSMENGE |
|  | `/CWM/MENGENEINH` | Parallel Unit of Measure of Inspection Lot Quantity | UNIT | 3 | 0 | * | /CWM/QLOSMENGEH |
|  | `/CWM/LMENGE01` | Quantity in PUoM Posted to Unrestricted Stock | QUAN | 13 | 3 | — | /CWM/QLMENGE01F |
|  | `/CWM/LMENGE02` | Quantity in PUoM Posted to Scrap | QUAN | 13 | 3 | — | /CWM/QLMENGE02F |
|  | `/CWM/LMENGE03` | Quantity Posted to Sample | QUAN | 13 | 3 | — | /CWM/QLMENGE03F |
|  | `/CWM/LMENGE04` | Quantity in PUoM Posted to Blocked Stock | QUAN | 13 | 3 | — | /CWM/QLMENGE04F |
|  | `/CWM/LMENGE05` | Quantity in PUoM Posted to Reserves | QUAN | 13 | 3 | — | /CWM/QLMENGE05F |
|  | `/CWM/LMENGE06` | Quantity in PUoM Posted to a Different Material | QUAN | 13 | 3 | — | /CWM/QLMENGE06F |
|  | `/CWM/LMENGE07` | Quantity in PUoM Posted Back to Vendor | QUAN | 13 | 3 | — | /CWM/QLMENGE07F |
|  | `/CWM/LMENGE08` | Other Posted Quantity in PUoM from Inspection Lot Stock | QUAN | 13 | 3 | — | /CWM/QLMENGE08F |
|  | `/CWM/LMENGE09` | Second Other Posted Quant. from Inspection Lot Stock in PUoM | QUAN | 13 | 3 | — | /CWM/QLMENGE09F |
|  | `/CWM/LMENGEZUB` | Quantity to be Posted in PUoM | QUAN | 13 | 3 | — | /CWM/QLMENGEZUB |
|  | `/CWM/LMENGEIST` | Actual Lot Quantity in PUoM | QUAN | 13 | 3 | — | /CWM/QLMENGEIST |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `LFA1` | `SELLIFNR`, `SELHERST`, `LIFNR`, `HERSTELLER` |
| `MARA` | `SELMATNR`, `EMATNR`, `MATNR`, `MATNRNEU` |
| `AUFK` | `AUFNR`, `AUFNR_CO`, `NPLNR` |
| `KNA1` | `SELKUNNR`, `KUNNR`, `LS_KUNAG` |
| `T001W` | `WERK`, `SELWERK`, `WERKVORG` |
| `T006` | `MENGENEINH`, `GEBEH`, `EINHPROBE` |
| `MCH1` | `CHARG`, `CHARGNEU` |
| `PRPS` | `PS_PSP_PNR`, `KONT_PSPNR` |
| `T411` | `PPLVERW`, `SELPPLVERW` |
| `ANLA` | `ANLN2` |
| `ANLH` | `ANLN1` |
| `CEPC` | `PRCTR` |
| `CKPH` | `KSTRG` |
| `CSKS` | `KOSTL` |
| `EKET` | `ETENR` |
| `EKKO` | `EBELN` |
| `EKPO` | `EBELP` |
| `LAGP` | `LGPLA` |
| `MCHB` | `LAGORTCHRG` |
| `MKAL` | `VERID` |
| `MPLA` | `WARPL` |
| `ONR00` | `OBJNR` |
| `QALS` | `LOS_REF` |
| `QDDR` | `DYNREGEL` |
| `QDEP` | `PRSCHAERFE` |
| `QDPS` | `PRSTUFE` |
| `QDSV` | `STPRVER` |
| `QPRVK` | `PRBNAVERF` |
| `SAFK` | `SA_AUFNR` |
| `SKA1` | `KONTO` |
| `T000` | `MANDANT` |
| `T001` | `BUKRS` |
| `T001L` | `LAGORTVORG` |
| `T002` | `SPRACHE` |
| `T003` | `BLART` |
| `T005` | `LS_LLAND` |
| `T024E` | `EKORG` |
| `T148` | `SOBKZ` |
| `T156` | `BWART` |
| `T163` | `PSTYP` |
| `T163K` | `KNTTP` |
| `T300` | `LGNUM` |
| `T301` | `LGTYP` |
| `T351` | `STRAT` |
| `T377P` | `SERNP` |
| `TCA01` | `PLNTY` |
| `TGSB` | `GSBER` |
| `TJ03` | `OBTYP` |
| `TJ20` | `STSMA` |
| `TKA01` | `KOKRS` |
| `TMCB` | `STAFO` |
| `TQ01B` | `QMATAUTH` |
| `TQ06` | `QKZVERF` |
| `TQ12` | `EXTNUM` |
| `TQ30` | `ART` |
| `TQ31` | `HERKUNFT` |
| `TQ39A` | `DYNHEAD` |
| `TQ79` | `SLWBEZ` |
| `TVKO` | `LS_VKORG` |
| `TVLV` | `LS_ABRVW` |
| `TVRO` | `LS_ROUTE` |
