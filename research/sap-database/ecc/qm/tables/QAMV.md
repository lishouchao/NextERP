# QAMV — SAP ECC 表结构

- **字段总数**: 137
- **所属模块**: ECC qm
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDANT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `PRUEFLOS` | Inspection Lot Number | QPLOS | QALS | NUMC | 12 | 0 |
| `VORGLFNR` | Current Node Number from Order Counter APLZL | QLFNKN | — | NUMC | 8 | 0 |
| `MERKNR` | Inspection Characteristic Number | QMERKNRP | — | NUMC | 4 | 0 |
| `ERSTELLER` | Name of User Who Created the Data Record | QERSTELLER | — | CHAR | 12 | 0 |
| `ERSTELLDAT` | Date on Which the Data Record Was Created | QDATUMERST | — | DATS | 8 | 0 |
| `AENDERER` | Name of User who Most Recently Changed the Data Record | QAENDERER | — | CHAR | 12 | 0 |
| `AENDERDAT` | Date on Which Data Record Was Changed | QDATUMAEND | — | DATS | 8 | 0 |
| `PHYSPROBE` | Number of the Partial Sample | QPHYSPROBE | — | NUMC | 6 | 0 |
| `SATZSTATUS` | Specification Record Status | QSTATUS | TQ76 | CHAR | 1 | 0 |
| `STEUERKZ` | Cntrl Indicator String for Insp. Char./Master Insp. Char. | QMKCONTROL | — | CHAR | 30 | 0 |
| `TSTICHPRKZ` | Partial Samples Possible | QTSTICHPRO | — | CHAR | 1 | 0 |
| `NOINPUTKZ` | Results Are Calculated Internally | QNOINPUT | — | CHAR | 1 | 0 |
| `NIPLANMKKZ` | Unplanned Characteristic | QNIPLANMK | — | CHAR | 1 | 0 |
| `AKTPPKT` | Use of Unplanned Characteristics (Inspection Pt. Processing) | QAKTPPKT | — | CHAR | 1 | 0 |
| `PPKTUNGEMK` | Unplanned Characteristic Was Created with this Sample No. | QPKTUNGEMK | QASV | NUMC | 6 | 0 |
| `QMTB_WERKS` | Plant | WERKS_D | T001W | CHAR | 4 | 0 |
| `PMETHODE` | Inspection Method | QPMETHODE | QMTB | CHAR | 8 | 0 |
| `PMTVERSION` | Version Number of the Inspection Method | QVERSNRPM | — | CHAR | 6 | 0 |
| `ATINN` | Internal characteristic | ATINN | — | NUMC | 10 | 0 |
| `ABW_CODES` | Deviating Valuation of Codes | QABW_CODES | — | CHAR | 1 | 0 |
| `QPMK_REF` | Type of Master Insp. Characteristic Ref. Results Recording | QKZ_REF_EE | — | CHAR | 1 | 0 |
| `QPMK_WERKS` | Plant for the Master Inspection Characteristic | QZAEHLER | — | CHAR | 4 | 0 |
| `VERWMERKM` | Master Inspection Characteristics | QMERKNR | QPMK | CHAR | 8 | 0 |
| `MKVERSION` | Version Number of the Master Inspection Characteristic | QVERSNRMK | — | CHAR | 6 | 0 |
| `MERKGEW` | Weighting of the Characteristic | QMERKGEW | TQ17A | CHAR | 2 | 0 |
| `KURZTEXT` | Short Text for the Inspection Characteristic | QMKKURZTXT | — | CHAR | 40 | 0 |
| `LTEXTKZ` | Inspection Characteristic Long Text Exists | QLTEXTKZ | — | CHAR | 1 | 0 |
| `LTEXTSPR` | Language Key | SPRAS | T002 | LANG | 1 | 0 |
| `LTEXTEKZ` | Physical-Sample-Drawing Text Exists | QKZPRZIEH | — | CHAR | 1 | 0 |
| `LTXTENTSPR` | Language Key | SPRAS | T002 | LANG | 1 | 0 |
| `PRUEFQUALI` | Inspector Qualification | QPRQUALIF | TQ11 | CHAR | 5 | 0 |
| `FORMEL1` | Formula Field | QFORMEL | — | CHAR | 60 | 0 |
| `FORMEL2` | Formula Field | QFORMEL | — | CHAR | 60 | 0 |
| `DUMMY10` | Text Line for Additional Information | QTXT10 | — | CHAR | 10 | 0 |
| `DUMMY20` | Text Line for Additional Information | QTXT20 | — | CHAR | 20 | 0 |
| `DUMMY40` | Text Line for Additional Information | QTXT40 | — | CHAR | 40 | 0 |
| `CODEGR9U` | Defect Code Group for Rejection at Lower Tolerance | QCODEGRPU | — | CHAR | 8 | 0 |
| `CODE9U` | Defect Code for Rejection at Lower Specification Limit | QCODEU | — | CHAR | 4 | 0 |
| `CODEVR9U` | Version Number | QVERSNR | — | CHAR | 6 | 0 |
| `CODEGR9O` | Defect Code Group for Rejection at Upper Tolerance | QCODEGRPO | — | CHAR | 8 | 0 |
| `CODE9O` | Defect Code for Rejection at Upper Specification Limit | QCODEO | — | CHAR | 4 | 0 |
| `CODEVR9O` | Version Number | QVERSNR | — | CHAR | 6 | 0 |
| `KATAB1` | Catalog Entry Is a Selected Set | QKTTAB | — | CHAR | 1 | 0 |
| `KATALGART1` | Catalog Type of Assigned Code Group or Selected Set | QKATAUSW | TQ15 | CHAR | 1 | 0 |
| `AUSWMENGE1` | Assigned Code Group or Selected Set | QCGRAUSW | — | CHAR | 8 | 0 |
| `AUSWMGWRK1` | Plant of the Assigned Selected Set | QWERKAUSW | T001W | CHAR | 4 | 0 |
| `AUSWVERS1` | Version Number | QVERSNR | — | CHAR | 6 | 0 |
| `AUSWDAT1` | Key Date for Version Selection | QVERSDAT | — | DATS | 8 | 0 |
| `KATAB2` | Catalog Entry Is a Selected Set | QKTTAB | — | CHAR | 1 | 0 |
| `KATALGART2` | Catalog Type of Assigned Code Group or Selected Set | QKATAUSW | TQ15 | CHAR | 1 | 0 |
| `AUSWMENGE2` | Assigned Code Group or Selected Set | QCGRAUSW | — | CHAR | 8 | 0 |
| `AUSWMGWRK2` | Plant of the Assigned Selected Set | QWERKAUSW | T001W | CHAR | 4 | 0 |
| `AUSWVERS2` | Version Number | QVERSNR | — | CHAR | 6 | 0 |
| `AUSWDAT2` | Key Date for Version Selection | QVERSDAT | — | DATS | 8 | 0 |
| `KATAB3` | Catalog Entry Is a Selected Set | QKTTAB | — | CHAR | 1 | 0 |
| `KATALGART3` | Catalog Type of Assigned Code Group or Selected Set | QKATAUSW | TQ15 | CHAR | 1 | 0 |
| `AUSWMENGE3` | Assigned Code Group or Selected Set | QCGRAUSW | — | CHAR | 8 | 0 |
| `AUSWMGWRK3` | Plant of the Assigned Selected Set | QWERKAUSW | T001W | CHAR | 4 | 0 |
| `AUSWVERS3` | Version Number | QVERSNR | — | CHAR | 6 | 0 |
| `AUSWDAT3` | Key Date for Version Selection | QVERSDAT | — | DATS | 8 | 0 |
| `KATAB4` | Catalog Entry Is a Selected Set | QKTTAB | — | CHAR | 1 | 0 |
| `KATALGART4` | Catalog Type of Assigned Code Group or Selected Set | QKATAUSW | TQ15 | CHAR | 1 | 0 |
| `AUSWMENGE4` | Assigned Code Group or Selected Set | QCGRAUSW | — | CHAR | 8 | 0 |
| `AUSWMGWRK4` | Plant of the Assigned Selected Set | QWERKAUSW | T001W | CHAR | 4 | 0 |
| `AUSWVERS4` | Version Number | QVERSNR | — | CHAR | 6 | 0 |
| `AUSWDAT4` | Key Date for Version Selection | QVERSDAT | — | DATS | 8 | 0 |
| `KATAB5` | Catalog Entry Is a Selected Set | QKTTAB | — | CHAR | 1 | 0 |
| `KATALGART5` | Catalog Type of Assigned Code Group or Selected Set | QKATAUSW | TQ15 | CHAR | 1 | 0 |
| `AUSWMENGE5` | Assigned Code Group or Selected Set | QCGRAUSW | — | CHAR | 8 | 0 |
| `AUSWMGWRK5` | Plant of the Assigned Selected Set | QWERKAUSW | T001W | CHAR | 4 | 0 |
| `AUSWVERS5` | Version Number | QVERSNR | — | CHAR | 6 | 0 |
| `AUSWDAT5` | Key Date for Version Selection | QVERSDAT | — | DATS | 8 | 0 |
| `STELLEN` | Number of Places to the Right of a Decimal Point (Accuracy) | QSTELLEN | — | INT1 | 3 | 0 |
| `MASSEINHSW` | Unit of Measurement, in Which Quantitative Data Is Stored | QMASSEH | T006 | UNIT | 3 | 0 |
| `SOLLWERT` | Target Value for a Quantitative Characteristic | QSOLLWERTE | — | FLTP | 16 | 16 |
| `SOLLWNI` | Value Not Initial if Set | QNINITIAL | — | CHAR | 1 | 0 |
| `TOLERANZOB` | Upper Specification Limit | QTOLOB | — | FLTP | 16 | 16 |
| `TOLOBNI` | Value Not Initial if Set | QNINITIAL | — | CHAR | 1 | 0 |
| `TOLERANZUN` | Lower Tolerance Limit | QTOLUN | — | FLTP | 16 | 16 |
| `TOLUNNI` | Value Not Initial if Set | QNINITIAL | — | CHAR | 1 | 0 |
| `TOLERWKZ` | Tolerance Change Is Active | QTOLERWKZ | — | CHAR | 1 | 0 |
| `GRENZEOB1` | First Upper Specification Limit | QGRENZOB1 | — | FLTP | 16 | 16 |
| `GRENZOB1NI` | Value Not Initial if Set | QNINITIAL | — | CHAR | 1 | 0 |
| `GRENZEUN1` | First Lower Specification Limit | QGRENZUN1 | — | FLTP | 16 | 16 |
| `GRENZUN1NI` | Value Not Initial if Set | QNINITIAL | — | CHAR | 1 | 0 |
| `GRENZEOB2` | Second Upper Specification Limit | QGRENZOB2 | — | FLTP | 16 | 16 |
| `GRENZOB2NI` | Value Not Initial if Set | QNINITIAL | — | CHAR | 1 | 0 |
| `GRENZEUN2` | Second Lower Specification Limit | QGRENZUN2 | — | FLTP | 16 | 16 |
| `GRENZUN2NI` | Value Not Initial if Set | QNINITIAL | — | CHAR | 1 | 0 |
| `PLAUSIOBEN` | Upper Plausibility Limit | QPLAUSIOB | — | FLTP | 16 | 16 |
| `PLAUSIOBNI` | Value Not Initial if Set | QNINITIAL | — | CHAR | 1 | 0 |
| `PLAUSIUNTE` | Lower Plausibility Limit | QPLAUSIUN | — | FLTP | 16 | 16 |
| `PLAUSIUNNI` | Value Not Initial if Set | QNINITIAL | — | CHAR | 1 | 0 |
| `KLASANZAHL` | Number of Value Classes for Inspection Results | QKLASSZAHL | — | INT1 | 3 | 0 |
| `KLASBREITE` | Class Width | QKLASSBR | — | FLTP | 16 | 16 |
| `KLASBRNI` | Value Not Initial if Set | QNINITIAL | — | CHAR | 1 | 0 |
| `KLASMITTE` | Class Midpoint | QKLASSMIT | — | FLTP | 16 | 16 |
| `KLASMINI` | Value Not Initial if Set | QNINITIAL | — | CHAR | 1 | 0 |
| `PRZIEHVERF` | Sample-Drawing Procedure | QPRZIEHVER | QPRVP | CHAR | 8 | 0 |
| `VERSION` | Version No. of the Sample-Drawing Procedure | QVERSNPRZV | — | CHAR | 6 | 0 |
| `POSNRPRZV` | Item Number in Sample-Drawing Procedure | QZAEHLPRZV | — | NUMC | 4 | 0 |
| `LOSGEBEH` | Lot Container | QGEBEH | T006 | UNIT | 3 | 0 |
| `PROBNRPL` | Highest Partial Sample No. Valid for Instruction | QPROBNRBIS | — | NUMC | 3 | 0 |
| `STICHPRVER` | Sampling Procedure in Inspection Characteristic | QSTICHVERF | QDSV | CHAR | 8 | 0 |
| `FAKPLANME` | Factor for Converting MatUnitOfMeasure to SampUnitOfMeasure | QUMREN | — | FLTP | 16 | 16 |
| `FAKPROBME` | Factor for Converting SampUnitOfMeasure to MatUnitOfMeasure | QUMRENPME | — | FLTP | 16 | 16 |
| `ANTVERF` | Fraction Calculation | QEANTVERF | TQ72 | CHAR | 2 | 0 |
| `BEWREGEL` | Valuation Rule | QBEWERT | QDFM | CHAR | 2 | 0 |
| `PROBMGFAK` | Sample Quantity Factor for Sample(Mult. Sample Unit of Msr.) | QPROBEFAK | — | DEC | 5 | 2 |
| `PROBEMGEH` | Sample Unit of Measure | QPROBME | T006 | UNIT | 3 | 0 |
| `SOLLSTPUMF` | Sample Size that Has to Be Inspected for a Characteristic | QGESUMF | — | INT4 | 10 | 0 |
| `PRUEFUMF` | Quantity to Be Inspected | QPRUEFUMF | — | QUAN | 13 | 3 |
| `MENGENEINH` | Base Unit of Measure for the Sample Unit | QPROBEMGEH | T006 | UNIT | 3 | 0 |
| `HPZ` | 100% Inspection | QHPZ | — | CHAR | 1 | 0 |
| `SOLLSTPANZ` | Number of Planned Partial Samples | QSOSTPANZ | — | INT2 | 5 | 0 |
| `ANTEILKZ` | Take Share Estimate into Account | QANTEILKZ | — | CHAR | 1 | 0 |
| `RUECKMELNR` | Confirmation Number for Inspection Characteristic | QRUECKNR | — | NUMC | 8 | 0 |
| `KZEINSTELL` | Characteristic Type | QKZEINSTMK | — | CHAR | 1 | 0 |
| `ZAEHL` | Internal counter | CIM_COUNT | — | NUMC | 8 | 0 |
| `QDYNREGEL` | Dynamic Modification Rule | QDYNREGEL | QDDR | CHAR | 3 | 0 |
| `KZDYNAUT` | Time of Dynamic Modification in Inspection Lot | QDYNTIME | — | CHAR | 1 | 0 |
| `DYNKRIT` | String for Dynamic Modification Criteria (Database Relevant) | QDYNSTRING | — | CHAR | 10 | 0 |
| `DYNMERKREF` | Characteristic (in Plan) whose Q-Level Will Be Copied | QMERKDYN | — | NUMC | 4 | 0 |
| `KZDYNR` | Dynamic Modification Rule Available | QKZDYNR | — | CHAR | 1 | 0 |
| `ZAEHLERQL` | Sequential Counter for Different Quality Levels | QZAEHLERQL | — | INT4 | 10 | 0 |
| `FORMELSL` | Check and Calculate Formula in QM | QFORMELSL | — | CHAR | 1 | 0 |
| `PZLFH` | Assigned Test Equipment | QPZLFH | — | NUMC | 8 | 0 |
| `CODEGRQUAL` | Defect Code Group for General Rejection | QCODEGRPQL | — | CHAR | 8 | 0 |
| `CODEQUAL` | Defect Code for Rejection: General | QCODEQL | — | CHAR | 4 | 0 |
| `KZRAST` | Indicator: Sampling Procedure for Inspection Points | QKZRAST | — | CHAR | 1 | 0 |
| `RASTER` | Inspection Frequency (Only for Inspection with Insp. Points) | QRASTER | — | NUMC | 3 | 0 |
| `PPANZPRUE` | Number of Insp. Point Inspections Without Characteristic | QPPANZPRUE | — | INT4 | 10 | 0 |
| `SPCKRIT` | SPC Criterion | QSPCKRIT | QPSP | CHAR | 3 | 0 |
| `CHARACT_ID1` | Characteristic Description for Quality Data Exchange | QCHARACT_ID1 | — | CHAR | 40 | 0 |
| `QERGDATH` | Planned Results Data Origin | QERGDATHPL | TQ73 | CHAR | 2 | 0 |
| `INPPROC` | Parameters for Input Processing in QM Results Recording | QINPPROC | — | CHAR | 3 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T001W` | `QMTB_WERKS`, `AUSWMGWRK1`, `AUSWMGWRK2`, `AUSWMGWRK3`, `AUSWMGWRK4`, `AUSWMGWRK5` |
| `TQ15` | `KATALGART1`, `KATALGART2`, `KATALGART3`, `KATALGART4`, `KATALGART5` |
| `T006` | `MASSEINHSW`, `LOSGEBEH`, `PROBEMGEH`, `MENGENEINH` |
| `T002` | `LTEXTSPR`, `LTXTENTSPR` |
| `QALS` | `PRUEFLOS` |
| `QASV` | `PPKTUNGEMK` |
| `QDDR` | `QDYNREGEL` |
| `QDFM` | `BEWREGEL` |
| `QDSV` | `STICHPRVER` |
| `QMTB` | `PMETHODE` |
| `QPMK` | `VERWMERKM` |
| `QPRVP` | `PRZIEHVERF` |
| `QPSP` | `SPCKRIT` |
| `T000` | `MANDANT` |
| `TQ11` | `PRUEFQUALI` |
| `TQ17A` | `MERKGEW` |
| `TQ72` | `ANTVERF` |
| `TQ73` | `QERGDATH` |
| `TQ76` | `SATZSTATUS` |
