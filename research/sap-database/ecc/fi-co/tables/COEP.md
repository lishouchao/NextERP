# COEP — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table COEP.

- **字段总数**: 115
- **主键字段**: 4
- **所属模块**: ECC fi-co
- **数据来源**: datapanda.eu（公开 DDIC 参考）
- **备注**: leanx 无此表字段页，字段结构回填自 datapanda（S/4 口径，跨版本大概率一致，需以 SE11 为准）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `KOKRS` | Controlling Area | CHAR | 4 |
| 3 | `BELNR` | Document Number | CHAR | 10 |
| 4 | `BUZEI` | Posting Row | NUMC | 3 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `KOKRS` | Controlling Area | CHAR | 4 | 0 | TKA01 | KOKRS |
| 🔑 | `BELNR` | Document Number | CHAR | 10 | 0 | COBK | CO_BELNR |
| 🔑 | `BUZEI` | Posting Row | NUMC | 3 | 0 | — | CO_BUZEI |
|  | `PERIO` | Period | NUMC | 3 | 0 | — | CO_PERIO |
|  | `WTGBTR` | Total Value in Transaction Currency | CURR | 23 | 2 | — | WTGXXX |
|  | `WOGBTR` | Total Value in Object Currency | CURR | 23 | 2 | — | WOGXXX |
|  | `WKGBTR` | Total Value in Controlling Area Currency | CURR | 23 | 2 | — | WKGXXX |
|  | `WKFBTR` | Fixed Value in Controlling Area Currency | CURR | 23 | 2 | — | WKFXXX |
|  | `PAGBTR` | Total Price Variance in CO Area Currency | CURR | 23 | 2 | — | PAGXXX |
|  | `PAFBTR` | Fixed Price Variance in CO Area Currency | CURR | 23 | 2 | — | PAFXXX |
|  | `MEGBTR` | Total Quantity | QUAN | 15 | 3 | — | MEGXXX |
|  | `MEFBTR` | Fixed Quantity | QUAN | 15 | 3 | — | MEFXXX |
|  | `MBGBTR` | Total quantity entered | QUAN | 15 | 3 | — | MBGXXX |
|  | `MBFBTR` | Fixed quantity entered | QUAN | 15 | 3 | — | MBFXXX |
|  | `LEDNR` | Ledger for Controlling Objects | CHAR | 2 | 0 | — | LEDNR |
|  | `OBJNR` | Object number | CHAR | 22 | 0 | ONR00 | J_OBJNR |
|  | `GJAHR` | Fiscal Year | NUMC | 4 | 0 | — | GJAHR |
|  | `WRTTP` | Value Type | CHAR | 2 | 0 | — | CO_WRTTP |
|  | `VERSN` | Version | CHAR | 3 | 0 | TKA09 | VERSN |
|  | `KSTAR` | Cost Element | CHAR | 10 | 0 | CSKA | KSTAR |
|  | `HRKFT` | CO key subnumber | CHAR | 14 | 0 | COKEY | CO_SUBKEY |
|  | `VRGNG` | CO Business Transaction | CHAR | 4 | 0 | TJ01 | CO_VORGANG |
|  | `PAROB` | Partner Object | CHAR | 22 | 0 | ONR00 | PAROB |
|  | `PAROB1` | Partner object (always filled) | CHAR | 22 | 0 | ONR00 | PAROB1 |
|  | `USPOB` | Source Object (Cost Center/Activity Type) | CHAR | 22 | 0 | ONR00 | USPOB |
|  | `VBUND` | Company ID of Trading Partner | CHAR | 6 | 0 | T880 | RASSC |
|  | `PARGB` | Trading partner's business area | CHAR | 4 | 0 | TGSB | PARGB |
|  | `BEKNZ` | Debit/credit indicator | CHAR | 1 | 0 | — | BEKNZ |
|  | `TWAER` | Transaction Currency | CUKY | 5 | 0 | TCURC | TWAER |
|  | `OWAER` | Currency Key | CUKY | 5 | 0 | TCURC | OWAER |
|  | `MEINH` | Unit of Measure | UNIT | 3 | 0 | T006 | CO_MEINH |
|  | `MEINB` | Posted Unit of Measure | UNIT | 3 | 0 | T006 | MEINB |
|  | `MVFLG` | Quantity Complete/Incomplete | CHAR | 1 | 0 | — | CO_MVFLG |
|  | `SGTXT` | Segment text | CHAR | 50 | 0 | — | CO_SGTXT |
|  | `REFBZ` | Posting Row of Reference Document | NUMC | 3 | 0 | — | CO_REFBZ |
|  | `ZLENR` | Document Item Number | NUMC | 3 | 0 | — | DZLENR |
|  | `BW_REFBZ` | Posting Row in Operative Version | NUMC | 3 | 0 | — | BW_REFBZ |
|  | `GKONT` | Offsetting Account Number | CHAR | 10 | 0 | — | GKONT |
|  | `GKOAR` | Offsetting Account Type | CHAR | 1 | 0 | — | GKOAR |
|  | `WERKS` | Plant | CHAR | 4 | 0 | T001W | WERKS_D |
|  | `MATNR` | Material Number | CHAR | 40 | 0 | MARA | MATNR |
|  | `RBEST` | Category of Reference Purchase Order | NUMC | 3 | 0 | — | CO_RBEST |
|  | `EBELN` | Purchasing Document Number | CHAR | 10 | 0 | — | EBELN |
|  | `EBELP` | Item Number of Purchasing Document | NUMC | 5 | 0 | * | EBELP |
|  | `ZEKKN` | Sequential Number of Account Assignment | NUMC | 2 | 0 | — | DZEKKN |
|  | `ERLKZ` | Completion Indicator for Line Item | CHAR | 1 | 0 | — | KBLERLKZ |
|  | `PERNR` | Personnel Number | NUMC | 8 | 0 | — | PERNR_D |
|  | `BTRKL` | Amount Class for Value in Controlling Area Currency | NUMC | 2 | 0 | — | CO_BTRKL |
|  | `OBJNR_N1` | Auxiliary account assignment 1 | CHAR | 22 | 0 | ONR00 | OBJNR_N1 |
|  | `OBJNR_N2` | Auxiliary account assignment 2 | CHAR | 22 | 0 | ONR00 | OBJNR_N2 |
|  | `OBJNR_N3` | Auxiliary account assignment 3 | CHAR | 22 | 0 | ONR00 | OBJNR_N3 |
|  | `PAOBJNR` | Profitability Segment Number (CO-PA) | NUMC | 10 | 0 | — | RKEOBJNR |
|  | `BELTP` | Debit Type | NUMC | 1 | 0 | — | BP_INOUT |
|  | `BUKRS` | Company Code | CHAR | 4 | 0 | T001 | BUKRS |
|  | `GSBER` | Business Area | CHAR | 4 | 0 | TGSB | GSBER |
|  | `FKBER` | Functional Area | CHAR | 16 | 0 | TFKB | FKBER |
|  | `SCOPE` | Object Class | CHAR | 2 | 0 | — | SCOPE_CV |
|  | `LOGSYSO` | Logical System of Object | CHAR | 10 | 0 | TBDLS | LOGSYSO |
|  | `PKSTAR` | Cost element of partner | CHAR | 10 | 0 | * | PKSTAR |
|  | `PBUKRS` | Company Code of Partner | CHAR | 4 | 0 | T001 | PBUKRS |
|  | `PFKBER` | Partner Functional Area | CHAR | 16 | 0 | TFKB | SFKBER |
|  | `PSCOPE` | Partner object class | CHAR | 2 | 0 | — | PSCOPE_CV |
|  | `LOGSYSP` | Logical system of partner object | CHAR | 10 | 0 | TBDLS | LOGSYSP |
|  | `DABRZ` | Reference date for settlement | DATS | 8 | 0 | — | DABRBEZ |
|  | `BWSTRAT` | Strategy for Determining an Allocation Price | CHAR | 1 | 0 | — | BWSTRAT |
|  | `OBJNR_HK` | Object Number of Origin Object | CHAR | 22 | 0 | * | OBJNR_HK |
|  | `TIMESTMP` | Time created (Greenwich Meantime) | DEC | 16 | 0 | — | RKE_HZSTMP |
|  | `QMNUM` | Notification Number | CHAR | 12 | 0 | * | QMNUM |
|  | `GEBER` | Fund | CHAR | 10 | 0 | * | FM_FUND |
|  | `PGEBER` | Partner Fund | CHAR | 10 | 0 | * | FM_PFUND |
|  | `GRANT_NBR` | Grant | CHAR | 20 | 0 | — | GM_GRANT_NBR |
|  | `PGRANT_NBR` | Partner Grant | CHAR | 20 | 0 | * | GM_GRANT_PARTNER |
|  | `REFBZ_FI` | Posting Item of FI Reference Document | NUMC | 3 | 0 | — | REFBZ_FI |
|  | `SEGMENT` | Segment for Segmental Reporting | CHAR | 10 | 0 | FAGL_SEGM | FB_SEGMENT |
|  | `PSEGMENT` | Partner Segment for Segmental Reporting | CHAR | 10 | 0 | FAGL_SEGM | FB_PSEGMENT |
|  | `POSNR` | Accounting Document Line Item Number | NUMC | 10 | 0 | — | POSNR_ACC |
|  | `PRCTR` | Profit Center | CHAR | 10 | 0 | — | PRCTR |
|  | `PPRCT` | Partner Profit Center | CHAR | 10 | 0 | * | PPRCTR |
|  | `BUDGET_PD` | Budget Period | CHAR | 10 | 0 | * | FM_BUDGET_PERIOD |
|  | `PBUDGET_PD` | FM: Partner Budget Period | CHAR | 10 | 0 | * | FM_PBUDGET_PERIOD |
|  | `PRODPER` | Production Month for JVA in CO | NUMC | 6 | 0 | — | PRODPER |
|  | `AWTYP` | Reference procedure | CHAR | 5 | 0 | — | AWTYP |
|  | `AWKEY` | Reference Key | CHAR | 20 | 0 | — | AWKEY |
|  | `AWSYS` | Logical system of source document | CHAR | 10 | 0 | — | AWSYS |
|  | `KWAER` | Controlling area currency | CUKY | 5 | 0 | — | KWAER |
|  | `ACCAS` | Account Assignment | CHAR | 30 | 0 | — | ACCAS |
|  | `ACCASTY` | Object Type | CHAR | 2 | 0 | — | J_OBART |
|  | `KOSTL` | Cost Center | CHAR | 10 | 0 | — | KOSTL |
|  | `LSTAR` | Activity Type | CHAR | 6 | 0 | — | LSTAR |
|  | `AUFNR` | Order Number | CHAR | 12 | 0 | — | AUFNR |
|  | `AUTYP` | Order category | NUMC | 2 | 0 | — | AUFTYP |
|  | `PSPNR` | Work Breakdown Structure Element (WBS Element) | CHAR | 24 | 0 | — | PS_POSID |
|  | `PSPID` | Project definition | CHAR | 24 | 0 | — | PS_PSPID |
|  | `VBELN` | Sales Document | CHAR | 10 | 0 | — | VBELN_VA |
|  | `VBPOSNR` | Sales Document Item | NUMC | 6 | 0 | — | POSNR_VA |
|  | `CE4KEY` | Assignment Object Key for CO-PA Data Basis (CE4xxxx) | NUMC | 10 | 0 | — | COPA_CE4KEY |
|  | `ERKRS` | Operating concern | CHAR | 4 | 0 | — | ERKRS |
|  | `PACCAS` | Partner Account Assignment | CHAR | 30 | 0 | — | PACCAS |
|  | `PACCASTY` | Partner Object Type | CHAR | 2 | 0 | — | CO_POBART |
|  | `PKOSTL` | Partner Cost Center | CHAR | 10 | 0 | — | PAR_KOSTL |
|  | `PLSTAR` | Partner activity | CHAR | 6 | 0 | — | PAR_LSTAR |
|  | `PAUFNR` | Partner order number | CHAR | 12 | 0 | — | PAR_AUFNR |
|  | `PAUTYP` | Partner Order Category | NUMC | 2 | 0 | — | FCO_PAR_AUFTYP |
|  | `PPSPNR` | Partner Work Breakdown Structure Element | CHAR | 24 | 0 | — | FCO_PAR_POSID |
|  | `PPSPID` | Partner Project | CHAR | 24 | 0 | — | FCO_PAR_PSPID |
|  | `PVBELN` | Number of Partner Sales Order | CHAR | 10 | 0 | — | PAR_KDAUF |
|  | `PVBPOSNR` | Partner Sales Order Item | NUMC | 6 | 0 | — | PAR_KDPOS |
|  | `PCE4KEY` | Partner Assignment Object Key for CO-PA Data Basis (CE4xxxx) | NUMC | 10 | 0 | — | PCOPA_CE4KEY |
|  | `QUANT1` | Additional Quantity 1 | QUAN | 15 | 3 | — | FCO_QUAN1 |
|  | `QUANT2` | Additional Quantity 2 | QUAN | 15 | 3 | — | FCO_QUAN2 |
|  | `QUANT3` | Additional Quantity 3 | QUAN | 15 | 3 | — | FCO_QUAN3 |
|  | `QUNIT1` | Additional Unit of Measure 1 | UNIT | 3 | 0 | — | FCO_QUNIT1 |
|  | `QUNIT2` | Additional Unit of Measure 2 | UNIT | 3 | 0 | — | FCO_QUNIT2 |
|  | `QUNIT3` | Additional Unit of Measure 3 | UNIT | 3 | 0 | — | FCO_QUNIT3 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `ONR00` | `OBJNR`, `PAROB`, `PAROB1`, `USPOB`, `OBJNR_N1`, `OBJNR_N2`, `OBJNR_N3` |
| `FAGL_SEGM` | `SEGMENT`, `PSEGMENT` |
| `T001` | `BUKRS`, `PBUKRS` |
| `T006` | `MEINH`, `MEINB` |
| `TBDLS` | `LOGSYSO`, `LOGSYSP` |
| `TCURC` | `TWAER`, `OWAER` |
| `TFKB` | `FKBER`, `PFKBER` |
| `TGSB` | `PARGB`, `GSBER` |
| `COBK` | `BELNR` |
| `COKEY` | `HRKFT` |
| `CSKA` | `KSTAR` |
| `MARA` | `MATNR` |
| `T000` | `MANDT` |
| `T001W` | `WERKS` |
| `T880` | `VBUND` |
| `TJ01` | `VRGNG` |
| `TKA01` | `KOKRS` |
| `TKA09` | `VERSN` |
