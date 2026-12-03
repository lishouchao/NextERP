# AUFK — SAP ECC 表结构

- **字段总数**: 103
- **所属模块**: ECC fi-co
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `AUFNR` | Order Number | AUFNR | — | CHAR | 12 | 0 |
| `AUART` | Order Type | AUFART | T003O | CHAR | 4 | 0 |
| `AUTYP` | Order category | AUFTYP | — | NUMC | 2 | 0 |
| `REFNR` | Reference order number | AUFREFNR | AUFK | CHAR | 12 | 0 |
| `ERNAM` | Entered by | AUFERFNAM | — | CHAR | 12 | 0 |
| `ERDAT` | Created on | AUFERFDAT | — | DATS | 8 | 0 |
| `AENAM` | Last changed by | AUFAENAM | — | CHAR | 12 | 0 |
| `AEDAT` | Change date for Order Master | AUFAEDAT | — | DATS | 8 | 0 |
| `KTEXT` | Description | AUFTEXT | — | CHAR | 40 | 0 |
| `LTEXT` | Long Text Exists | AUFLTEXT | — | CHAR | 1 | 0 |
| `BUKRS` | Company Code | BUKRS | T001 | CHAR | 4 | 0 |
| `WERKS` | Plant | WERKS_D | T001W | CHAR | 4 | 0 |
| `GSBER` | Business Area | GSBER | TGSB | CHAR | 4 | 0 |
| `KOKRS` | Controlling Area | KOKRS | TKA01 | CHAR | 4 | 0 |
| `CCKEY` | Cost collector key | CCKEY | — | CHAR | 23 | 0 |
| `KOSTV` | Responsible cost center | AUFKOSTV | CSKS | CHAR | 10 | 0 |
| `STORT` | Location | AUFSTORT | T499S | CHAR | 10 | 0 |
| `SOWRK` | Location plant | AUFSOWRK | T001W | CHAR | 4 | 0 |
| `ASTKZ` | Identifier for statistical order | AUFSTKZ | — | CHAR | 1 | 0 |
| `WAERS` | Order Currency | AUFWAERS | TCURC | CUKY | 5 | 0 |
| `ASTNR` | Order status | AUFASTNR | — | NUMC | 2 | 0 |
| `STDAT` | Date of last status change | AUFSTDAT | — | DATS | 8 | 0 |
| `ESTNR` | Status reached so far | AUFESTNR | TKO03 | NUMC | 2 | 0 |
| `PHAS0` | Phase "Order created" | AUFPHAS0 | — | CHAR | 1 | 0 |
| `PHAS1` | Phase "Order released" | AUFPHAS1 | — | CHAR | 1 | 0 |
| `PHAS2` | Phase "order completed" | AUFPHAS2 | — | CHAR | 1 | 0 |
| `PHAS3` | Phase "order closed" | AUFPHAS3 | — | CHAR | 1 | 0 |
| `PDAT1` | Planned release date | AUFPDAT1 | — | DATS | 8 | 0 |
| `PDAT2` | Planned completion date | AUFPDAT2 | — | DATS | 8 | 0 |
| `PDAT3` | Planned closing date | AUFPDAT3 | — | DATS | 8 | 0 |
| `IDAT1` | Release date | AUFIDAT1 | — | DATS | 8 | 0 |
| `IDAT2` | Technical completion date | AUFIDAT2 | — | DATS | 8 | 0 |
| `IDAT3` | Close date | AUFIDAT3 | — | DATS | 8 | 0 |
| `OBJID` | Object ID | CCOBJID | — | CHAR | 1 | 0 |
| `VOGRP` | Group of disallowed transactions | AUFSPSET | TKAVG | CHAR | 4 | 0 |
| `LOEKZ` | Deletion flag | AUFLOEKZ | — | CHAR | 1 | 0 |
| `PLGKZ` | Identifier for planning with line items | PLGKZ | — | CHAR | 1 | 0 |
| `KVEWE` | Usage of the condition table | KVEWE | T681V | CHAR | 1 | 0 |
| `KAPPL` | Application | KAPPL | T681A | CHAR | 2 | 0 |
| `KALSM` | Costing Sheet | AUFKALSM | T683 | CHAR | 6 | 0 |
| `ZSCHL` | Overhead key | AUFZSCHL | — | CHAR | 6 | 0 |
| `ABKRS` | Processing group | AUFABKRS | TKO08 | NUMC | 2 | 0 |
| `KSTAR` | Settlement cost element | AUFKSTAR | CSKB | CHAR | 10 | 0 |
| `KOSTL` | Cost center for basic settlement | AUFKOSTL | CSKS | CHAR | 10 | 0 |
| `SAKNR` | G/L account for basic settlement | AUFSAKNR | SKB1 | CHAR | 10 | 0 |
| `SETNM` | Allocation set | AUFSETNM | — | CHAR | 12 | 0 |
| `CYCLE` | Cost center to which costs are actually posted | ST_KOSTL | CSKS | CHAR | 10 | 0 |
| `SDATE` | Start Date | SDATE | — | DATS | 8 | 0 |
| `SEQNR` | Sequence number | AUFSEQNR | — | NUMC | 4 | 0 |
| `USER0` | Applicant | AUFUSER0 | — | CHAR | 20 | 0 |
| `USER1` | Applicant's telephone number | AUFUSER1 | — | CHAR | 20 | 0 |
| `USER2` | Person responsible | AUFUSER2 | — | CHAR | 20 | 0 |
| `USER3` | Telephone number of person in charge | AUFUSER3 | — | CHAR | 20 | 0 |
| `USER4` | Estimated total costs of order | AUFUSER4 | — | CURR | 11 | 2 |
| `USER5` | Application Date | AUFUSER5 | — | DATS | 8 | 0 |
| `USER6` | Department | AUFUSER6 | — | CHAR | 15 | 0 |
| `USER7` | Work Start | AUFUSER7 | — | DATS | 8 | 0 |
| `USER8` | End of Work | AUFUSER8 | — | DATS | 8 | 0 |
| `USER9` | Identifier for work permit issued | AUFUSER9 | — | CHAR | 1 | 0 |
| `OBJNR` | Object number | J_OBJNR | ONR00 | CHAR | 22 | 0 |
| `PRCTR` | Profit Center | PRCTR | CEPC | CHAR | 10 | 0 |
| `PSPEL` | Work breakdown structure element (WBS element) | PS_PSP_ELE | PRPS | NUMC | 8 | 0 |
| `AWSLS` | Variance Key | AWSLS | TKV01 | CHAR | 6 | 0 |
| `ABGSL` | Results Analysis Key | ABGR_SCHL | TKKAA | CHAR | 6 | 0 |
| `TXJCD` | Tax Jurisdiction | TXJCD | TTXJ | CHAR | 15 | 0 |
| `FUNC_AREA` | Functional Area | FKBER | TFKB | CHAR | 16 | 0 |
| `SCOPE` | Object Class | SCOPE_CV | — | CHAR | 2 | 0 |
| `PLINT` | Indicator for Integrated Planning | PLINT | — | CHAR | 1 | 0 |
| `KDAUF` | Sales Order Number | KDAUF | VBUK | CHAR | 10 | 0 |
| `KDPOS` | Item Number in Sales Order | KDPOS | — | NUMC | 6 | 0 |
| `AUFEX` | External order number | AUFEX | — | CHAR | 20 | 0 |
| `IVPRO` | Investment measure profile | IM_PROFIL | TAPRF | CHAR | 6 | 0 |
| `LOGSYSTEM` | Logical System | LOGSYSTEM | TBDLS | CHAR | 10 | 0 |
| `FLG_MLTPS` | Order with multiple items | CO_MLTPS | — | CHAR | 1 | 0 |
| `ABUKR` | Requesting company code | IM_ABUKRS | T001 | CHAR | 4 | 0 |
| `AKSTL` | Requesting cost center | PS_AKSTL | CSKS | CHAR | 10 | 0 |
| `SIZECL` | Scale of investment objects | IM_SIZECL | TAIF5 | CHAR | 2 | 0 |
| `IZWEK` | Reason for investment | IZWEK | T087I | CHAR | 2 | 0 |
| `UMWKZ` | Reason for environmental investment | AM_UMWKZ | T087K | CHAR | 5 | 0 |
| `KSTEMPF` | Indicator: Direct cost collector | CO_KSTEMPF | — | CHAR | 1 | 0 |
| `ZSCHM` | Interest Profile for Project/Order Interest Calculation | PS_ZSCHM | TPI01 | CHAR | 7 | 0 |
| `PKOSA` | Cost collector for production process PROCNR | PKOSA_D | — | CHAR | 12 | 0 |
| `ANFAUFNR` | Requesting order | AUFANFNR | AUFK | CHAR | 12 | 0 |
| `PROCNR` | Production Process | CKML_F_PROCNR | — | NUMC | 12 | 0 |
| `PROTY` | Process Category (Procurement/Consumption) | CKML_PROZESS_TYP | — | CHAR | 4 | 0 |
| `RSORD` | Refurbishment order indicator (PM) | RSORD | — | CHAR | 1 | 0 |
| `BEMOT` | Accounting Indicator | BEMOT | TBMOT | CHAR | 2 | 0 |
| `ADRNRA` | Address number | AD_ADDRNUM | — | CHAR | 10 | 0 |
| `ERFZEIT` | Time created | CO_INS_TIME | — | TIMS | 6 | 0 |
| `AEZEIT` | Changed at | CO_CHG_TIME | — | TIMS | 6 | 0 |
| `CSTG_VRNT` | Costing Variant | CK_KLVAR | — | CHAR | 4 | 0 |
| `COSTESTNR` | Cost Estimate Number for Cost Est. w/o Qty Structure | CK_KALNR | — | NUMC | 12 | 0 |
| `VERAA_USER` | Person Responsible for CO Internal Order | VERAA_USER | USR02 | CHAR | 12 | 0 |
| `DUMMY_CI_AUFK` | Single-Character Indicator | CHAR1 | — | CHAR | 1 | 0 |
| `VNAME` | Joint Venture | JV_NAME | T8JV | CHAR | 6 | 0 |
| `RECID` | Recovery Indicator | JV_RECIND | T8JJ | CHAR | 2 | 0 |
| `ETYPE` | Equity type | JV_ETYPE | T8JG | CHAR | 3 | 0 |
| `OTYPE` | Joint Venture Object Type | JV_OTYPE | — | CHAR | 4 | 0 |
| `JV_JIBCL` | JIB/JIBE Class | JV_JIBCL | T8J6A | CHAR | 3 | 0 |
| `JV_JIBSA` | JIB/JIBE Subclass A | JV_JIBSA | T8J6C | CHAR | 5 | 0 |
| `JV_OCO` | JV original cost object | JV_OR_CO | — | CHAR | 1 | 0 |
| `CPD_UPDAT` | Time Stamp | /CPD/PFP_TSTMP | — | DEC | 15 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `CSKS` | `KOSTV`, `KOSTL`, `CYCLE`, `AKSTL` |
| `AUFK` | `REFNR`, `ANFAUFNR` |
| `T001` | `BUKRS`, `ABUKR` |
| `T001W` | `WERKS`, `SOWRK` |
| `CEPC` | `PRCTR` |
| `CSKB` | `KSTAR` |
| `ONR00` | `OBJNR` |
| `PRPS` | `PSPEL` |
| `SKB1` | `SAKNR` |
| `T000` | `MANDT` |
| `T003O` | `AUART` |
| `T087I` | `IZWEK` |
| `T087K` | `UMWKZ` |
| `T499S` | `STORT` |
| `T681A` | `KAPPL` |
| `T681V` | `KVEWE` |
| `T683` | `KALSM` |
| `T8J6A` | `JV_JIBCL` |
| `T8J6C` | `JV_JIBSA` |
| `T8JG` | `ETYPE` |
| `T8JJ` | `RECID` |
| `T8JV` | `VNAME` |
| `TAIF5` | `SIZECL` |
| `TAPRF` | `IVPRO` |
| `TBDLS` | `LOGSYSTEM` |
| `TBMOT` | `BEMOT` |
| `TCURC` | `WAERS` |
| `TFKB` | `FUNC_AREA` |
| `TGSB` | `GSBER` |
| `TKA01` | `KOKRS` |
| `TKAVG` | `VOGRP` |
| `TKKAA` | `ABGSL` |
| `TKO03` | `ESTNR` |
| `TKO08` | `ABKRS` |
| `TKV01` | `AWSLS` |
| `TPI01` | `ZSCHM` |
| `TTXJ` | `TXJCD` |
| `USR02` | `VERAA_USER` |
| `VBUK` | `KDAUF` |
