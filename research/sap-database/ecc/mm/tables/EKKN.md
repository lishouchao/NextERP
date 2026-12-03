# EKKN — SAP ECC 表结构

- **字段总数**: 68
- **所属模块**: ECC mm
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `EBELN` | Purchasing Document Number | EBELN | EKKO | CHAR | 10 | 0 |
| `EBELP` | Item Number of Purchasing Document | EBELP | EKPO | NUMC | 5 | 0 |
| `ZEKKN` | Sequential Number of Account Assignment | DZEKKN | — | NUMC | 2 | 0 |
| `LOEKZ` | Deletion Indicator: Purchasing Document Account Assignment | KLOEK | — | CHAR | 1 | 0 |
| `AEDAT` | Date on Which Record Was Created | ERDAT | — | DATS | 8 | 0 |
| `KFLAG` | Change flag: Purchasing (currently not used) | EFLAG | — | CHAR | 1 | 0 |
| `MENGE` | Quantity | MENGE_D | — | QUAN | 13 | 3 |
| `VPROZ` | Distribution Percentage in Case of Multiple Account Assgt | VPROZ | — | DEC | 3 | 1 |
| `NETWR` | Net Order Value in PO Currency | BWERT | — | CURR | 13 | 2 |
| `SAKTO` | G/L Account Number | SAKNR | SKA1 | CHAR | 10 | 0 |
| `GSBER` | Business Area | GSBER | TGSB | CHAR | 4 | 0 |
| `KOSTL` | Cost Center | KOSTL | CSKS | CHAR | 10 | 0 |
| `PROJN` | Old: Project number : No longer used --> PS_POSNR | PROJN | — | CHAR | 16 | 0 |
| `VBELN` | Sales and Distribution Document Number | VBELN_CO | VBUK | CHAR | 10 | 0 |
| `VBELP` | Sales Document Item | POSNR_CO | VBUP | NUMC | 6 | 0 |
| `VETEN` | Delivery Schedule Line Number | ETENR | VBEP | NUMC | 4 | 0 |
| `KZBRB` | Gross requirements indicator | KZBRB | — | CHAR | 1 | 0 |
| `ANLN1` | Main Asset Number | ANLN1 | ANLH | CHAR | 12 | 0 |
| `ANLN2` | Asset Subnumber | ANLN2 | ANLA | CHAR | 4 | 0 |
| `AUFNR` | Order Number | AUFNR | AUFK | CHAR | 12 | 0 |
| `WEMPF` | Goods Recipient/Ship-To Party | WEMPF | — | CHAR | 12 | 0 |
| `ABLAD` | Unloading Point | ABLAD | — | CHAR | 25 | 0 |
| `KOKRS` | Controlling Area | KOKRS | TKA01 | CHAR | 4 | 0 |
| `XBKST` | Posting to cost center? | XBKST | — | CHAR | 1 | 0 |
| `XBAUF` | Post To Order | XBAUF | — | CHAR | 1 | 0 |
| `XBPRO` | Post to project | XBPRO | — | CHAR | 1 | 0 |
| `EREKZ` | Final Invoice Indicator | EREKZ | — | CHAR | 1 | 0 |
| `KSTRG` | Cost Object | KSTRG | — | CHAR | 12 | 0 |
| `PAOBJNR` | Profitability Segment Number (CO-PA) | RKEOBJNR | — | NUMC | 10 | 0 |
| `PRCTR` | Profit Center | PRCTR | — | CHAR | 10 | 0 |
| `PS_PSP_PNR` | Work Breakdown Structure Element (WBS Element) | PS_PSP_PNR | PRPS | NUMC | 8 | 0 |
| `NPLNR` | Network Number for Account Assignment | NPLNR | AUFK | CHAR | 12 | 0 |
| `AUFPL` | Routing number of operations in the order | CO_AUFPL | — | NUMC | 10 | 0 |
| `IMKEY` | Internal Key for Real Estate Object | IMKEY | — | CHAR | 8 | 0 |
| `APLZL` | Internal counter | CIM_COUNT | — | NUMC | 8 | 0 |
| `VPTNR` | Partner account number | JV_PART | KNA1 | CHAR | 10 | 0 |
| `FIPOS` | Commitment Item | FIPOS | FMFPO | CHAR | 14 | 0 |
| `RECID` | Recovery Indicator | JV_RECIND | — | CHAR | 2 | 0 |
| `FISTL` | Funds Center | FISTL | — | CHAR | 16 | 0 |
| `GEBER` | Fund | BP_GEBER | — | CHAR | 10 | 0 |
| `FKBER` | Functional Area | FKBER | — | CHAR | 16 | 0 |
| `DABRZ` | Reference Date for Settlement | DABRBEZ | — | DATS | 8 | 0 |
| `AUFPL_ORD` | Routing number of operations in the order | CO_AUFPL | — | NUMC | 10 | 0 |
| `APLZL_ORD` | General counter for order | CO_APLZL | — | NUMC | 8 | 0 |
| `MWSKZ` | Tax on sales/purchases code | MWSKZ | — | CHAR | 2 | 0 |
| `TXJCD` | Tax Jurisdiction | TXJCD | — | CHAR | 15 | 0 |
| `NAVNW` | Non-deductible input tax | NAVNW | — | CURR | 13 | 2 |
| `KBLNR` | Document Number for Earmarked Funds | KBLNR | — | CHAR | 10 | 0 |
| `KBLPOS` | Earmarked Funds: Document Item | KBLPOS | — | NUMC | 3 | 0 |
| `LSTAR` | Activity Type | LSTAR | CSLA | CHAR | 6 | 0 |
| `PRZNR` | Business Process | CO_PRZNR | CBPR | CHAR | 12 | 0 |
| `GRANT_NBR` | Grant | GM_GRANT_NBR | — | CHAR | 20 | 0 |
| `BUDGET_PD` | FM: Budget Period | FM_BUDGET_PERIOD | — | CHAR | 10 | 0 |
| `FM_SPLIT_BATCH` | Batch to group results from an PSM assignment distribution | FMSP_SPLIT_BATCH | — | NUMC | 3 | 0 |
| `FM_SPLIT_BEGRU` | Authorization group for PSM account assignment distribution | FMSP_SPLIT_AUTG | — | CHAR | 4 | 0 |
| `AA_FINAL_IND` | Final Account Assignment Indicator | AA_FINAL_IND | — | CHAR | 1 | 0 |
| `AA_FINAL_REASON` | Final Account Assignment Reason Code | AA_FINAL_REASON | T163RC | CHAR | 2 | 0 |
| `AA_FINAL_QTY` | Final Account Assignment Quantity | AA_FINAL_QTY | — | QUAN | 13 | 3 |
| `AA_FINAL_QTY_F` | Final Account Assignment Quantity (Floating Point Number) | AA_FINAL_QTY_F | — | FLTP | 16 | 16 |
| `MENGE_F` | Quantity (Floating Point Number - Internal Field) | MENGE_F | — | FLTP | 16 | 16 |
| `EGRUP` | Equity group | JV_EGROUP | — | CHAR | 3 | 0 |
| `VNAME` | Joint Venture | JV_NAME | — | CHAR | 6 | 0 |
| `TCOBJNR` | Object number | J_OBJNR | — | CHAR | 22 | 0 |
| `DATEOFSERVICE` | Date of Service | VVBEACTDATE | — | DATS | 8 | 0 |
| `NOTAXCORR` | Do Not Consider Item in Input Tax Correction | VVREITNOTAXCORR | — | CHAR | 1 | 0 |
| `DIFFOPTRATE` | Real estate option rate | POPTSATZ | — | DEC | 9 | 6 |
| `HASDIFFOPTRATE` | Use Different Option Rate | VVREITUSEDIFFOPTRATE | — | CHAR | 1 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `AUFK` | `AUFNR`, `NPLNR` |
| `ANLA` | `ANLN2` |
| `ANLH` | `ANLN1` |
| `CBPR` | `PRZNR` |
| `CSKS` | `KOSTL` |
| `CSLA` | `LSTAR` |
| `EKKO` | `EBELN` |
| `EKPO` | `EBELP` |
| `FMFPO` | `FIPOS` |
| `KNA1` | `VPTNR` |
| `PRPS` | `PS_PSP_PNR` |
| `SKA1` | `SAKTO` |
| `T000` | `MANDT` |
| `T163RC` | `AA_FINAL_REASON` |
| `TGSB` | `GSBER` |
| `TKA01` | `KOKRS` |
| `VBEP` | `VETEN` |
| `VBUK` | `VBELN` |
| `VBUP` | `VBELP` |
