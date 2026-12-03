# QALS — SAP ECC 表结构

- **字段总数**: 233
- **所属模块**: ECC qm
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDANT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `PRUEFLOS` | Inspection Lot Number | QPLOS | — | NUMC | 12 | 0 |
| `WERK` | Plant | WERKS_D | T001W | CHAR | 4 | 0 |
| `ART` | Inspection Type | QPART | TQ30 | CHAR | 8 | 0 |
| `HERKUNFT` | Inspection Lot Origin | QHERK | TQ31 | CHAR | 2 | 0 |
| `OBJNR` | Object number | J_OBJNR | ONR00 | CHAR | 22 | 0 |
| `OBTYP` | Object Category | J_OBTYP | TJ03 | CHAR | 3 | 0 |
| `STSMA` | Status Profile | J_STSMA | TJ20 | CHAR | 8 | 0 |
| `QMATAUTH` | Material Authorization Group for Activities in QM | QMATAUTH | TQ01B | CHAR | 6 | 0 |
| `STAT11` | GR blocked stock | KZWES | — | CHAR | 1 | 0 |
| `INSMK` | Quantity Is or Was in Inspection Stock | QVINSMK | — | CHAR | 1 | 0 |
| `STAT01` | Inspection Lot is Created Automatically | QSTAT01 | — | CHAR | 1 | 0 |
| `STAT02` | Partial Lots Exist | QKZQALT | — | CHAR | 1 | 0 |
| `STAT04` | Data Record Was Changed Using Customer Exit | QUSER_EXIT | — | CHAR | 1 | 0 |
| `STAT06` | Record Appraisal Costs in Individual QM Order | QKZPRFKOST | — | CHAR | 1 | 0 |
| `STAT07` | Inspection with Inspection Points | QKZFERTPRF | — | CHAR | 1 | 0 |
| `STAT08` | Automatic Usage Decision Planned | QAUTO_VE | — | CHAR | 1 | 0 |
| `STAT09` | Source Inspection | QABNAHMPRF | — | CHAR | 1 | 0 |
| `STAT10` | Inspection Specifications from Configuration | QCONF | — | CHAR | 1 | 0 |
| `STAT14` | Completion of Short-Term Inspection | QSTAT14 | — | CHAR | 1 | 0 |
| `STAT16` | Inspection Specifications from Batch Determination | QCHARG | — | CHAR | 1 | 0 |
| `STAT18` | Control of Inspection Lot Creation (Lot Summary) | Q1WELOS | — | CHAR | 1 | 0 |
| `STAT19` | Documentation Required for Inspection Lot | QSTAT19 | — | CHAR | 1 | 0 |
| `STAT20` | Inspection Plan Required | QSTAT20 | — | CHAR | 1 | 0 |
| `STAT21` | Enter Sample Manually | QSTAT21 | — | CHAR | 1 | 0 |
| `STAT22` | Inspect with Material Specification | QSPEZUEBER | — | CHAR | 1 | 0 |
| `STAT23` | Inspection Lot Approval | QKZGENLOS | — | CHAR | 1 | 0 |
| `STAT24` | Digital Signature for Insp. Lot in Results Recording | SIG_IL_RES | — | CHAR | 1 | 0 |
| `STAT25` | Digital Signature for Insp. Lot when Usage Decision Made | SIG_IL_USA | — | CHAR | 1 | 0 |
| `STAT29` | Digital Signature for Confirmation of Phys.-Sample Drawing | SIG_IL_SDR | — | CHAR | 1 | 0 |
| `STAT26` | Indicator: Approved batch record required | XGCHP | — | CHAR | 1 | 0 |
| `STAT27` | Inspection Lot is an R/2 Inspection Lot | QSTAT27 | — | CHAR | 1 | 0 |
| `STAT28` | Select Characteristics Manually | QSTAT28 | — | CHAR | 1 | 0 |
| `STAT31` | Trigger Sample Calculation Manually | QSTAT31 | — | CHAR | 1 | 0 |
| `STAT34` | Stock Postings Completed | QSTAT34 | — | CHAR | 1 | 0 |
| `STAT35` | Usage Decision Has Been Made | QSTAT35 | — | CHAR | 1 | 0 |
| `STAT45` | Material as Dynamic Modification Criterion | QSTAT45 | — | CHAR | 1 | 0 |
| `STAT46` | Vendor as Dynamic Modification Criterion | QSTAT46 | — | CHAR | 1 | 0 |
| `STAT47` | Manufacturer as Dynamic Modification Criterion | QSTAT47 | — | CHAR | 1 | 0 |
| `STAT48` | Customer as Dynamic Modification Criterion | QSTAT48 | — | CHAR | 1 | 0 |
| `STAT49` | Machine as Dynamic Modification Criterion | QSTAT49 | — | CHAR | 1 | 0 |
| `STAT50` | Project as Dynamic Modification Criterion | QSTAT50 | — | CHAR | 1 | 0 |
| `KZSKIPLOT` | Lot Skipped | QKZSKIPLOT | — | CHAR | 1 | 0 |
| `DYN` | Skips Allowed | QDYN | — | CHAR | 1 | 0 |
| `HPZ` | 100% Inspection | QHPZ | — | CHAR | 1 | 0 |
| `EIN` | Serial Number Management Possible | QEINZ | — | CHAR | 1 | 0 |
| `ANZSN` | Number of serial numbers | ANZSN | — | INT4 | 10 | 0 |
| `KZDYNERF` | Dynamic Modification Is Carried Out | QKZDYNERF | — | CHAR | 1 | 0 |
| `DYNHEAD` | Level at Which Dynamic Modification Parameters Are Defined | QDYNHEAD | TQ39A | CHAR | 1 | 0 |
| `STPRVER` | Sampling Procedure | QSTPRVER | QDSV | CHAR | 8 | 0 |
| `EXTNUM` | External Numbering of Units to be Inspected | QEXTNUM | TQ12 | CHAR | 1 | 0 |
| `STAFO` | Update group for statistics update | STAFO | TMCB | CHAR | 6 | 0 |
| `STAT30` | Origin of Inspection Lot Unit of Measure for LIS Interface | QUNITORIGIN | — | CHAR | 1 | 0 |
| `QINFSTATUS` | QINF Status | QINFSTATUS | — | CHAR | 8 | 0 |
| `ENSTEHDAT` | Date of Lot Creation | QENTST | — | DATS | 8 | 0 |
| `ENTSTEZEIT` | Time of Lot Creation | QENTSTZEIT | — | TIMS | 6 | 0 |
| `ERSTELLER` | Name of User Who Created the Data Record | QERSTELLER | — | CHAR | 12 | 0 |
| `ERSTELDAT` | Date on Which the Data Record Was Created | QDATUMERST | — | DATS | 8 | 0 |
| `ERSTELZEIT` | Time of Lot Creation | QERSTEZEIT | — | TIMS | 6 | 0 |
| `AENDERER` | Name of User who Most Recently Changed the Data Record | QAENDERER | — | CHAR | 12 | 0 |
| `AENDERDAT` | Date on Which Data Record Was Changed | QDATUMAEND | — | DATS | 8 | 0 |
| `AENDERZEIT` | Time of Lot Change | QAENDEZEIT | — | TIMS | 6 | 0 |
| `PASTRTERM` | Inspection Start Date | QPRSTART | — | DATS | 8 | 0 |
| `PASTRZEIT` | Inspection Start Time | QSTARTZEIT | — | TIMS | 6 | 0 |
| `PAENDTERM` | End Date of the Inspection | QPRENDE | — | DATS | 8 | 0 |
| `PAENDZEIT` | Inspection End Time | QENDEZEIT | — | TIMS | 6 | 0 |
| `PLNTY` | Task List Type | PLNTY | TCA01 | CHAR | 1 | 0 |
| `PLNNR` | Key for Task List Group | PLNNR | — | CHAR | 8 | 0 |
| `PPLVERW` | Task list usage | PLN_VERWE | T411 | CHAR | 3 | 0 |
| `PLNAL` | Group Counter | PLNAL | — | CHAR | 2 | 0 |
| `ZAEHL` | Internal counter | CIM_COUNT | — | NUMC | 8 | 0 |
| `ZKRIZ` | Counter for additional criteria | DZKRIZ | — | NUMC | 7 | 0 |
| `STAT15` | Production Resource/Tool Saved for Insp. Lot | QFHM_MODE | — | CHAR | 1 | 0 |
| `SLWBEZ` | Identification for the Inspection Point Field Combination | QSLWBEZ | TQ79 | CHAR | 3 | 0 |
| `STAT13` | Inspection Point Type | QPPKTTYP | — | CHAR | 1 | 0 |
| `PPKZTLZU` | Partial Lot Assignment in an Inspection During Production | QPPKZTLZU | — | CHAR | 1 | 0 |
| `ZAEHL1` | Internal counter | CIM_COUNT | — | NUMC | 8 | 0 |
| `PRBNAVERF` | Sample-Drawing Procedure | QPRZIEHVER | QPRVK | CHAR | 8 | 0 |
| `PRBNAVV` | Version No. of the Sample-Drawing Procedure | QVERSNPRZV | — | CHAR | 6 | 0 |
| `STAT12` | Confirmation Required for Physical-Sample Drawing | QKZQUIT | — | CHAR | 1 | 0 |
| `SELMATNR` | Material Number | MATNR | MARA | CHAR | 18 | 0 |
| `SELREVLV` | Revision Level | REVLV | — | CHAR | 2 | 0 |
| `SELWERK` | Plant | WERKS_D | T001W | CHAR | 4 | 0 |
| `SELLIFNR` | Vendor Account Number | ELIFN | LFA1 | CHAR | 10 | 0 |
| `STAT17` | Manufacturer Part No. Processing Active | QHERST | — | CHAR | 1 | 0 |
| `SELHERST` | Number of Manufacturer | QLIFNR | LFA1 | CHAR | 10 | 0 |
| `SELKUNNR` | Account Number of Customer | EKUNN | KNA1 | CHAR | 10 | 0 |
| `SELPPLVERW` | Task list usage | PLN_VERWE | T411 | CHAR | 3 | 0 |
| `GUELTIGAB` | Key Date for Selecting Records or Changing Task Lists | QSTICHTAG | — | DATS | 8 | 0 |
| `AUFNR` | Order Number | AUFNR | AUFK | CHAR | 12 | 0 |
| `AUFPL` | Routing number of operations in the order | CO_AUFPL | — | NUMC | 10 | 0 |
| `CUOBJ` | Configuration (internal object number) | CUOBJ | — | NUMC | 18 | 0 |
| `CUOBJ_CH` | Internal object number of the batch classification | CUOBJ_CH | — | NUMC | 18 | 0 |
| `VERID` | Production Version | VERID | MKAL | CHAR | 4 | 0 |
| `SA_AUFNR` | Run schedule header number | SA_AUFNR | SAFK | CHAR | 12 | 0 |
| `KUNNR` | Customer (Ship-To Party) | QKUNWE | KNA1 | CHAR | 10 | 0 |
| `LIFNR` | Vendor Account Number | ELIFN | LFA1 | CHAR | 10 | 0 |
| `HERSTELLER` | Number of Manufacturer | QLIFNR | LFA1 | CHAR | 10 | 0 |
| `EMATNR` | Material Number Corresponding to Manufacturer Part Number | EMATN | MARA | CHAR | 18 | 0 |
| `MATNR` | Material Number | MATNR | MARA | CHAR | 18 | 0 |
| `REVLV` | Revision Level | REVLV | — | CHAR | 2 | 0 |
| `XCHPF` | Batch management requirement indicator | XCHPF | — | CHAR | 1 | 0 |
| `CHARG` | Batch Number | CHARG_D | MCH1 | CHAR | 10 | 0 |
| `LAGORTCHRG` | Storage Location | LGORT_D | MCHB | CHAR | 4 | 0 |
| `ZEUGNISBIS` | Valid-To Date for The Batch Certificate | QZEUGBIS | — | DATS | 8 | 0 |
| `VFDAT` | Shelf Life Expiration or Best-Before Date | VFDAT | — | DATS | 8 | 0 |
| `LICHN` | Vendor Batch Number | LICHN | — | CHAR | 15 | 0 |
| `SOBKZ` | Special Stock Indicator | SOBKZ | T148 | CHAR | 1 | 0 |
| `PS_PSP_PNR` | Valuated Sales Order Stock WBS Element | MAT_PSPNR | PRPS | NUMC | 8 | 0 |
| `KDAUF` | Sales Order Number of Valuated Sales Order Stock | MAT_KDAUF | VBUK | CHAR | 10 | 0 |
| `KDPOS` | Sales Order Item of Valuated Sales Order Stock | MAT_KDPOS | — | NUMC | 6 | 0 |
| `EKORG` | Purchasing Organization | EKORG | T024E | CHAR | 4 | 0 |
| `EBELN` | Purchasing Document Number | EBELN | EKKO | CHAR | 10 | 0 |
| `EBELP` | Item Number of Purchasing Document | EBELP | EKPO | NUMC | 5 | 0 |
| `ETENR` | Delivery Schedule Line Counter | EETEN | EKET | NUMC | 4 | 0 |
| `BLART` | Document Type | BLART | T003 | CHAR | 2 | 0 |
| `MJAHR` | Material Document Year | MJAHR | — | NUMC | 4 | 0 |
| `MBLNR` | Number of Material Document | MBLNR | — | CHAR | 10 | 0 |
| `ZEILE` | Item in Material Document | MBLPO | — | NUMC | 4 | 0 |
| `BUDAT` | Posting Date in the Document | BUDAT | — | DATS | 8 | 0 |
| `BWART` | Movement Type (Inventory Management) | BWART | T156 | CHAR | 3 | 0 |
| `WERKVORG` | Plant Where Stock for Inspection Lot Is Held | QWERKVORG | T001W | CHAR | 4 | 0 |
| `LAGORTVORG` | Storage Location for Inspection Lot Stock | QLGORTVORG | T001L | CHAR | 4 | 0 |
| `LGNUM` | Warehouse Number / Warehouse Complex | LGNUM | T300 | CHAR | 3 | 0 |
| `LGTYP` | Storage Type | LGTYP | T301 | CHAR | 3 | 0 |
| `LGPLA` | Storage Bin | LGPLA | LAGP | CHAR | 10 | 0 |
| `LS_KDAUF` | Sales Order Number | KDAUF | VBUK | CHAR | 10 | 0 |
| `LS_KDPOS` | Item Number in Sales Order | KDPOS | — | NUMC | 6 | 0 |
| `LS_VBELN` | Delivery | VBELN_VL | VBUK | CHAR | 10 | 0 |
| `LS_POSNR` | Delivery Item | POSNR_VL | VBUP | NUMC | 6 | 0 |
| `LS_ABRVW` | Delivery Category | QABRVW | TVLV | CHAR | 3 | 0 |
| `LS_ROUTE` | Route | ROUTE | TVRO | CHAR | 6 | 0 |
| `LS_LLAND` | Country of Destination | LLAND | T005 | CHAR | 3 | 0 |
| `LS_KUNAG` | Sold-to party | KUNAG | KNA1 | CHAR | 10 | 0 |
| `LS_VKORG` | Sales Organization | VKORG | TVKO | CHAR | 4 | 0 |
| `LS_KDMAT` | Material belonging to the customer | KDMAT | — | CHAR | 35 | 0 |
| `SPRACHE` | Language Key | SPRAS | T002 | LANG | 1 | 0 |
| `KTEXTLOS` | Short Text | QKURZTEXT | — | CHAR | 40 | 0 |
| `LTEXTKZ` | Long Text Exists For Inspection Lot | QLTEXTLOS | — | CHAR | 1 | 0 |
| `KTEXTMAT` | Short Text for Inspection Object | QKTEXTOBJ | — | CHAR | 40 | 0 |
| `ZUSMKZAEHL` | Number of Characteristics Recorded Additionally | QZUSMKZHL | — | INT2 | 5 | 0 |
| `OFFENNLZMK` | Number of Outstanding Short-Term Chars Which Require Conf. | QOFFENLZMK | — | INT2 | 5 | 0 |
| `OFFEN_LZMK` | Number of Outstanding Long-Term Chars Which Require Conf. | QOFFELZMK | — | INT2 | 5 | 0 |
| `LOSMENGE` | Inspection Lot Quantity | QLOSMENGE | — | QUAN | 13 | 3 |
| `MENGENEINH` | Base Unit of Measure for The Inspection Lot Quantity | QLOSMENGEH | T006 | UNIT | 3 | 0 |
| `ANZGEB` | QM - No. of Containers | QANZGEB | — | QUAN | 6 | 3 |
| `GEBEH` | Lot Container | QGEBEH | T006 | UNIT | 3 | 0 |
| `LVS_STIKZ` | Indicator: what has happened to insp.sample (QM) in WM | LVS_STIKZ | — | CHAR | 1 | 0 |
| `LVS_STIMG` | Sample in base unit of measure provided by WM | LVS_STIMG | — | QUAN | 13 | 3 |
| `GESSTICHPR` | Sample Size | QGESTICH | — | QUAN | 13 | 3 |
| `EINHPROBE` | Base Unit of Measure for the Sample Unit | QPROBEMGEH | T006 | UNIT | 3 | 0 |
| `DYNREGEL` | Dynamic Modification Rule | QDYNREGEL | QDDR | CHAR | 3 | 0 |
| `STAT44` | Time of Dynamic Modification in Inspection Lot | QDYNTIME | — | CHAR | 1 | 0 |
| `PRSTUFE` | Inspection Stage | QPRSTUFE | QDPS | NUMC | 4 | 0 |
| `PRSCHAERFE` | Inspection Severity | QPRSCHAERF | QDEP | NUMC | 3 | 0 |
| `LMENGE01` | Quantity Posted to Unrestricted-Use Stock | QLMENGE01F | — | QUAN | 13 | 3 |
| `LMENGE02` | Quantity Posted to Scrap | QLMENGE02F | — | QUAN | 13 | 3 |
| `LMENGE03` | Quantity Posted to Sample | QLMENGE03F | — | QUAN | 13 | 3 |
| `LMENGE04` | Quantity Posted to Blocked Stock | QLMENGE04F | — | QUAN | 13 | 3 |
| `LMENGE05` | Quantity Posted to Reserves | QLMENGE05F | — | QUAN | 13 | 3 |
| `LMENGE06` | Quantity Posted to Another Material | QLMENGE06F | — | QUAN | 13 | 3 |
| `MATNRNEU` | Material Number to Which the Quantity is Posted | QMATNRNEU | MARA | CHAR | 18 | 0 |
| `CHARGNEU` | Batch to Which Goods Are Transferred | QCHARGNEU | MCH1 | CHAR | 10 | 0 |
| `LMENGE07` | Quantity Returned to Vendor | QLMENGE07F | — | QUAN | 13 | 3 |
| `LMENGE08` | Other Quantity Posted from Inspection Lot Stock | QLMENGE08F | — | QUAN | 13 | 3 |
| `LMENGE09` | Other Quantity (2) Posted from Inspection Lot Stock | QLMENGE09F | — | QUAN | 13 | 3 |
| `LMENGEZUB` | Quantity That Must Be Posted | QLMENGEZUB | — | QUAN | 13 | 3 |
| `LMENGELZ` | Sample Quantity for Long-Term Characteristics | QLMENGELZ | — | QUAN | 13 | 3 |
| `LMENGEPR` | Quantity Actually Inspected | QLMENGEPR | — | QUAN | 13 | 3 |
| `LMENGEZER` | Quantity Destroyed During Inspection | QLMENGEZER | — | QUAN | 13 | 3 |
| `LMENGEIST` | Actual Lot Quantity | QLMENGEIST | — | QUAN | 13 | 3 |
| `LMENGESCH` | Defective Quantity in Inspected Quantity | QLMENGESCH | — | QUAN | 13 | 3 |
| `LTEXTKZBB` | Logs Exist for Usage Decision | QLTEXTKZBB | — | CHAR | 1 | 0 |
| `ANTEIL` | Share of Scrap in Inspection Lot | QAUSANTEIL | — | FLTP | 16 | 16 |
| `QKZVERF` | Procedure for Calculating Quality Score | QKZVERF | TQ06 | CHAR | 2 | 0 |
| `STAT03` | Usage Decision Mmode (UD Origin) | QMODUS_UD | — | CHAR | 1 | 0 |
| `QPMATLOS` | Allowed Share of Scrap | QPMATLOS | — | FLTP | 16 | 16 |
| `AUFNR_CO` | Order Number for Recording Appraisal Costs | QAUFNR_CO | AUFK | CHAR | 12 | 0 |
| `KZVBR` | Consumption Posting | KZVBR | — | CHAR | 1 | 0 |
| `KNTTP` | Account Assignment Category | KNTTP | T163K | CHAR | 1 | 0 |
| `PSTYP` | Item Category in Purchasing Document | PSTYP | T163 | CHAR | 1 | 0 |
| `STAT05` | Account Assignment Key: Inspection Lot | QKZQALSKNT | — | CHAR | 1 | 0 |
| `KOSTL` | Cost Center | KOSTL | CSKS | CHAR | 10 | 0 |
| `AUFPS` | Item Number of Reservation/Dependent Requirement | RSPOS | — | NUMC | 4 | 0 |
| `ANLN1` | Main Asset Number | ANLN1 | ANLH | CHAR | 12 | 0 |
| `ANLN2` | Asset Subnumber | ANLN2 | ANLA | CHAR | 4 | 0 |
| `KONT_PSPNR` | Work Breakdown Structure Element (WBS Element) | PS_PSP_PNR | PRPS | NUMC | 8 | 0 |
| `NPLNR` | Network Number for Account Assignment | NPLNR | AUFK | CHAR | 12 | 0 |
| `APLZL` | Internal counter | CIM_COUNT | — | NUMC | 8 | 0 |
| `KONT_KDAUF` | Sales Order Number | KDAUF | VBUK | CHAR | 10 | 0 |
| `KONT_KDPOS` | Item Number in Sales Order | KDPOS | — | NUMC | 6 | 0 |
| `IMKEY` | Internal Key for Real Estate Object | IMKEY | — | CHAR | 8 | 0 |
| `DABRZ` | Reference Date for Settlement | DABRBEZ | — | DATS | 8 | 0 |
| `KSTRG` | Cost Object | KSTRG | CKPH | CHAR | 12 | 0 |
| `PAOBJNR` | Profitability Segment Number (CO-PA) | RKEOBJNR | — | NUMC | 10 | 0 |
| `PRCTR` | Profit Center | PRCTR | CEPC | CHAR | 10 | 0 |
| `GSBER` | Business Area | GSBER | TGSB | CHAR | 4 | 0 |
| `KONTO` | G/L Account Number | SAKNR | SKA1 | CHAR | 10 | 0 |
| `KOKRS` | Controlling Area | KOKRS | TKA01 | CHAR | 4 | 0 |
| `BUKRS` | Company Code | BUKRS | T001 | CHAR | 4 | 0 |
| `SERNP` | Serial Number Profile | SERAIL | T377P | CHAR | 4 | 0 |
| `LOS_REF` | Inspection Lot Number Which Is Referenced | QLOS_REF | QALS | NUMC | 12 | 0 |
| `BEARBSTATU` | Field Not Used as of 3.0 Field Reserved for SAP | Q_UNUSED02 | — | CHAR | 2 | 0 |
| `STAT32` | Inspection lot for stability study | QSTABI | — | CHAR | 1 | 0 |
| `STAT33` | Indicator: Multiple Specifications | Q_MS_FLG | — | CHAR | 1 | 0 |
| `STAT36` | Field Not Used as of 3.0 Field Reserved for SAP | Q_UNUSED01 | — | CHAR | 1 | 0 |
| `STAT37` | Field Not Used as of 3.0 Field Reserved for SAP | Q_UNUSED01 | — | CHAR | 1 | 0 |
| `STAT38` | Field Not Used as of 3.0 Field Reserved for SAP | Q_UNUSED01 | — | CHAR | 1 | 0 |
| `STAT39` | Field Not Used as of 3.0 Field Reserved for SAP | Q_UNUSED01 | — | CHAR | 1 | 0 |
| `STAT40` | Field Not Used as of 3.0 Field Reserved for SAP | Q_UNUSED01 | — | CHAR | 1 | 0 |
| `STAT41` | Field Not Used as of 3.0 Field Reserved for SAP | Q_UNUSED01 | — | CHAR | 1 | 0 |
| `STAT42` | Field Not Used as of 3.0 Field Reserved for SAP | Q_UNUSED01 | — | CHAR | 1 | 0 |
| `STAT43` | Field Not Used as of 3.0 Field Reserved for SAP | Q_UNUSED01 | — | CHAR | 1 | 0 |
| `MENGU` | Field Not Used as of 3.0 Field Reserved for SAP | Q_UNUSED01 | — | CHAR | 1 | 0 |
| `KZPZADR` | Field Not Used as of 3.0 Field Reserved for SAP | Q_UNUSED01 | — | CHAR | 1 | 0 |
| `KZPRADR` | Field Not Used as of 3.0 Field Reserved for SAP | Q_UNUSED01 | — | CHAR | 1 | 0 |
| `ZUSCH` | Field Not Used as of 3.0 Field Reserved for SAP | Q_UNUSED01 | — | CHAR | 1 | 0 |
| `ZUSTD` | Field Not Used as of 3.0 Field Reserved for SAP | Q_UNUSED01 | — | CHAR | 1 | 0 |
| `KZERSTLIEF` | Field Not Used as of 3.0 Field Reserved for SAP | Q_UNUSED01 | — | CHAR | 1 | 0 |
| `KZERSTMUST` | Field Not Used as of 3.0 Field Reserved for SAP | Q_UNUSED01 | — | CHAR | 1 | 0 |
| `ADDON_DUMMY` | Dummy Field for ADDON Structures in QM | QDUMMY | — | CHAR | 1 | 0 |
| `WARPL` | Maintenance Plan | WARPL | MPLA | CHAR | 12 | 0 |
| `WAPOS` | Maintenance item | WAPOS | — | CHAR | 16 | 0 |
| `ABNUM` | Maintenance Plan Call Number | ABNUM | — | INT4 | 10 | 0 |
| `STRAT` | Maintenance strategy | STRAT | T351 | CHAR | 6 | 0 |
| `TRIALID` | Trial Number | RMXTE_TRIALID | — | CHAR | 12 | 0 |
| `RESPONSIBLE` | Responsible | ESEREALO | — | CHAR | 45 | 0 |
| `INSP_DOC_NUMBER` | Inspection Document Number from External System | QINSP_DOC_NUMBER | — | CHAR | 30 | 0 |
| `LOG_SYSTEM` | Logical system | LOGSYS | — | CHAR | 10 | 0 |
| `GESSTICHPR_EXT` | Sample Size from External System | QGESTICH_EXT | — | QUAN | 13 | 3 |
| `EINHPROBE_EXT` | Unit of Measure of External Sample | QPROBEMGEH_EXT | — | UNIT | 3 | 0 |
| `PRIO_PUNKTE` | Priority Points | QPRIO_PUNKTE | — | INT4 | 10 | 0 |
| `SIGN_TYPE_RR` | Signature Type: Inspection Lot Results Recording | SIGN_TYPE_RR | — | CHAR | 1 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `LFA1` | `SELLIFNR`, `SELHERST`, `LIFNR`, `HERSTELLER` |
| `MARA` | `SELMATNR`, `EMATNR`, `MATNR`, `MATNRNEU` |
| `VBUK` | `KDAUF`, `LS_KDAUF`, `LS_VBELN`, `KONT_KDAUF` |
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
