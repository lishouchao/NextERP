# EKPO — SAP ECC 表结构

- **字段总数**: 255
- **所属模块**: ECC mm
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `EBELN` | Purchasing Document Number | EBELN | EKKO | CHAR | 10 | 0 |
| `EBELP` | Item Number of Purchasing Document | EBELP | — | NUMC | 5 | 0 |
| `LOEKZ` | Deletion Indicator in Purchasing Document | ELOEK | — | CHAR | 1 | 0 |
| `STATU` | RFQ status | ASTAT | — | CHAR | 1 | 0 |
| `AEDAT` | Purchasing Document Item Change Date | PAEDT | — | DATS | 8 | 0 |
| `TXZ01` | Short Text | TXZ01 | — | CHAR | 40 | 0 |
| `MATNR` | Material Number | MATNR | MARA | CHAR | 18 | 0 |
| `EMATN` | Material Number | EMATNR | MARA | CHAR | 18 | 0 |
| `BUKRS` | Company Code | BUKRS | T001 | CHAR | 4 | 0 |
| `WERKS` | Plant | EWERK | T001W | CHAR | 4 | 0 |
| `LGORT` | Storage Location | LGORT_D | T001L | CHAR | 4 | 0 |
| `BEDNR` | Requirement Tracking Number | BEDNR | — | CHAR | 10 | 0 |
| `MATKL` | Material Group | MATKL | T023 | CHAR | 9 | 0 |
| `INFNR` | Number of Purchasing Info Record | INFNR | EINA | CHAR | 10 | 0 |
| `IDNLF` | Material Number Used by Vendor | IDNLF | — | CHAR | 35 | 0 |
| `KTMNG` | Target Quantity | KTMNG | — | QUAN | 13 | 3 |
| `MENGE` | Purchase Order Quantity | BSTMG | — | QUAN | 13 | 3 |
| `MEINS` | Purchase Order Unit of Measure | BSTME | T006 | UNIT | 3 | 0 |
| `BPRME` | Order Price Unit (Purchasing) | BBPRM | T006 | UNIT | 3 | 0 |
| `BPUMZ` | Numerator for Conversion of Order Price Unit into Order Unit | BPUMZ | — | DEC | 5 | 0 |
| `BPUMN` | Denominator for Conv. of Order Price Unit into Order Unit | BPUMN | — | DEC | 5 | 0 |
| `UMREZ` | Numerator for Conversion of Order Unit to Base Unit | UMBSZ | — | DEC | 5 | 0 |
| `UMREN` | Denominator for Conversion of Order Unit to Base Unit | UMBSN | — | DEC | 5 | 0 |
| `NETPR` | Net Price in Purchasing Document (in Document Currency) | BPREI | — | CURR | 11 | 2 |
| `PEINH` | Price Unit | EPEIN | — | DEC | 5 | 0 |
| `NETWR` | Net Order Value in PO Currency | BWERT | — | CURR | 13 | 2 |
| `BRTWR` | Gross order value in PO currency | BBWERT | — | CURR | 13 | 2 |
| `AGDAT` | Deadline for Submission of Bid/Quotation | ANGAB | — | DATS | 8 | 0 |
| `WEBAZ` | Goods Receipt Processing Time in Days | WEBAZ | — | DEC | 3 | 0 |
| `MWSKZ` | Tax on sales/purchases code | MWSKZ | T007A | CHAR | 2 | 0 |
| `BONUS` | Settlement Group 1 (Purchasing) | EBONU | — | CHAR | 2 | 0 |
| `INSMK` | Stock Type | INSMK | — | CHAR | 1 | 0 |
| `SPINF` | Indicator: Update Info Record | SPINF | — | CHAR | 1 | 0 |
| `PRSDR` | Price Printout | PRSDR | — | CHAR | 1 | 0 |
| `SCHPR` | Indicator: Estimated Price | SCHPR | — | CHAR | 1 | 0 |
| `MAHNZ` | Number of Reminders/Expediters | MAHNZ | — | DEC | 3 | 0 |
| `MAHN1` | Number of Days for First Reminder/Expediter | MAHN1 | — | DEC | 3 | 0 |
| `MAHN2` | Number of Days for Second Reminder/Expediter | MAHN2 | — | DEC | 3 | 0 |
| `MAHN3` | Number of Days for Third Reminder/Expediter | MAHN3 | — | DEC | 3 | 0 |
| `UEBTO` | Overdelivery Tolerance Limit | UEBTO | — | DEC | 3 | 1 |
| `UEBTK` | Indicator: Unlimited Overdelivery Allowed | UEBTK | — | CHAR | 1 | 0 |
| `UNTTO` | Underdelivery Tolerance Limit | UNTTO | — | DEC | 3 | 1 |
| `BWTAR` | Valuation Type | BWTAR_D | T149D | CHAR | 10 | 0 |
| `BWTTY` | Valuation Category | BWTTY_D | T149C | CHAR | 1 | 0 |
| `ABSKZ` | Rejection Indicator | ABSKZ | — | CHAR | 1 | 0 |
| `AGMEM` | Internal Comment on Quotation | AGMEM | TMAM | CHAR | 3 | 0 |
| `ELIKZ` | "Delivery Completed" Indicator | ELIKZ | — | CHAR | 1 | 0 |
| `EREKZ` | Final Invoice Indicator | EREKZ | — | CHAR | 1 | 0 |
| `PSTYP` | Item Category in Purchasing Document | PSTYP | T163 | CHAR | 1 | 0 |
| `KNTTP` | Account Assignment Category | KNTTP | T163K | CHAR | 1 | 0 |
| `KZVBR` | Consumption Posting | KZVBR | — | CHAR | 1 | 0 |
| `VRTKZ` | Distribution indicator for multiple account assignment | VRTKZ | — | CHAR | 1 | 0 |
| `TWRKZ` | Partial Invoice Indicator | TWRKZ | — | CHAR | 1 | 0 |
| `WEPOS` | Goods Receipt Indicator | WEPOS | — | CHAR | 1 | 0 |
| `WEUNB` | Goods Receipt, Non-Valuated | WEUNB | — | CHAR | 1 | 0 |
| `REPOS` | Invoice Receipt Indicator | REPOS | — | CHAR | 1 | 0 |
| `WEBRE` | Indicator: GR-Based Invoice Verification | WEBRE | — | CHAR | 1 | 0 |
| `KZABS` | Order Acknowledgment Requirement | KZABS | — | CHAR | 1 | 0 |
| `LABNR` | Order Acknowledgment Number | LABNR | — | CHAR | 20 | 0 |
| `KONNR` | Number of Principal Purchase Agreement | KONNR | EKKO | CHAR | 10 | 0 |
| `KTPNR` | Item Number of Principal Purchase Agreement | KTPNR | EKPO | NUMC | 5 | 0 |
| `ABDAT` | Reconciliation Date for Agreed Cumulative Quantity | ABDAT | — | DATS | 8 | 0 |
| `ABFTZ` | Agreed Cumulative Quantity | ABFTZ | — | QUAN | 13 | 3 |
| `ETFZ1` | Firm Zone (Go-Ahead for Production) | ETFZ1 | — | DEC | 3 | 0 |
| `ETFZ2` | Trade-Off Zone (Go-Ahead for Materials Procurement) | ETFZ2 | — | DEC | 3 | 0 |
| `KZSTU` | Firm/Trade-Off Zones Binding with Regard to Mat. Planning | MRPRE | — | CHAR | 1 | 0 |
| `NOTKZ` | Exclusion in Outline Agreement Item with Material Class | NOTKZ | — | CHAR | 1 | 0 |
| `LMEIN` | Base Unit of Measure | LAGME | T006 | UNIT | 3 | 0 |
| `EVERS` | Shipping Instructions | EVERS | T027A | CHAR | 2 | 0 |
| `ZWERT` | Target Value for Outline Agreement in Document Currency | DZWERT | — | CURR | 13 | 2 |
| `NAVNW` | Non-deductible input tax | NAVNW | — | CURR | 13 | 2 |
| `ABMNG` | Standard release order quantity | NORAM | — | QUAN | 13 | 3 |
| `PRDAT` | Date of Price Determination | PREDT | — | DATS | 8 | 0 |
| `BSTYP` | Purchasing Document Category | BSTYP | — | CHAR | 1 | 0 |
| `EFFWR` | Effective value of item | EFFWR | — | CURR | 13 | 2 |
| `XOBLR` | Item affects commitments | XOBLR | — | CHAR | 1 | 0 |
| `KUNNR` | Customer | EKUNNR | KNA1 | CHAR | 10 | 0 |
| `ADRNR` | Manual address number in purchasing document item | ADRNR_MM | ADRC | CHAR | 10 | 0 |
| `EKKOL` | Condition Group with Vendor | EKKOG | — | CHAR | 4 | 0 |
| `SKTOF` | Item Does Not Qualify for Cash Discount | ESKTOF | — | CHAR | 1 | 0 |
| `STAFO` | Update group for statistics update | STAFO | — | CHAR | 6 | 0 |
| `PLIFZ` | Planned Delivery Time in Days | EPLIF | — | DEC | 3 | 0 |
| `NTGEW` | Net Weight | ENTGE | — | QUAN | 13 | 3 |
| `GEWEI` | Unit of Weight | EGEWE | T006 | UNIT | 3 | 0 |
| `TXJCD` | Tax Jurisdiction | TXJCD | TTXJ | CHAR | 15 | 0 |
| `ETDRK` | Indicator: Print-relevant schedule lines exist | ETDRK | — | CHAR | 1 | 0 |
| `SOBKZ` | Special Stock Indicator | SOBKZ | T148 | CHAR | 1 | 0 |
| `ARSNR` | Settlement reservation number | ARSNR | — | NUMC | 10 | 0 |
| `ARSPS` | Item number of the settlement reservation | ARSPS | — | NUMC | 4 | 0 |
| `INSNC` | Quality inspection indicator cannot be changed | INSNC | — | CHAR | 1 | 0 |
| `SSQSS` | Control Key for Quality Management in Procurement | QSSPUR | TQ08 | CHAR | 8 | 0 |
| `ZGTYP` | Certificate Type | QZGTYP | TQ05 | CHAR | 4 | 0 |
| `EAN11` | International Article Number (EAN/UPC) | EAN11 | — | CHAR | 18 | 0 |
| `BSTAE` | Confirmation Control Key | BSTAE | T163L | CHAR | 4 | 0 |
| `REVLV` | Revision Level | REVLV | — | CHAR | 2 | 0 |
| `GEBER` | Fund | BP_GEBER | — | CHAR | 10 | 0 |
| `FISTL` | Funds Center | FISTL | — | CHAR | 16 | 0 |
| `FIPOS` | Commitment Item | FIPOS | FMFPO | CHAR | 14 | 0 |
| `KO_GSBER` | Business area reported to the partner | GSBER_GP | — | CHAR | 4 | 0 |
| `KO_PARGB` | assumed business area of the business partner | PARGB_GP | — | CHAR | 4 | 0 |
| `KO_PRCTR` | Profit Center | PRCTR | CEPC | CHAR | 10 | 0 |
| `KO_PPRCTR` | Partner Profit Center | PPRCTR | CEPC | CHAR | 10 | 0 |
| `MEPRF` | Price Determination (Pricing) Date Control | MEPRF | — | CHAR | 1 | 0 |
| `BRGEW` | Gross Weight | BRGEW | — | QUAN | 13 | 3 |
| `VOLUM` | Volume | VOLUM | — | QUAN | 13 | 3 |
| `VOLEH` | Volume unit | VOLEH | T006 | UNIT | 3 | 0 |
| `INCO1` | Incoterms (Part 1) | INCO1 | TINC | CHAR | 3 | 0 |
| `INCO2` | Incoterms (Part 2) | INCO2 | — | CHAR | 28 | 0 |
| `VORAB` | Advance procurement: project stock | VORAB | — | CHAR | 1 | 0 |
| `KOLIF` | Prior Vendor | KOLIF | LFA1 | CHAR | 10 | 0 |
| `LTSNR` | Vendor Subrange | LTSNR | WYT1 | CHAR | 6 | 0 |
| `PACKNO` | Package number | PACKNO | ESLH | NUMC | 10 | 0 |
| `FPLNR` | Invoicing plan number | IPLNR | — | CHAR | 10 | 0 |
| `GNETWR` | Currently not used | GNETWR | — | CURR | 13 | 2 |
| `STAPO` | Item is statistical | STAPO | — | CHAR | 1 | 0 |
| `UEBPO` | Higher-Level Item in Purchasing Documents | UEBPO | EKPO | NUMC | 5 | 0 |
| `LEWED` | Latest Possible Goods Receipt | LEWED | — | DATS | 8 | 0 |
| `EMLIF` | Vendor to be supplied/who is to receive delivery | EMLIF | LFA1 | CHAR | 10 | 0 |
| `LBLKZ` | Subcontracting vendor | LBLKZ | — | CHAR | 1 | 0 |
| `SATNR` | Cross-Plant Configurable Material | SATNR | MARA | CHAR | 18 | 0 |
| `ATTYP` | Material Category | ATTYP | — | CHAR | 2 | 0 |
| `VSART` | Shipping type | VERSART | — | CHAR | 2 | 0 |
| `HANDOVERLOC` | Location for a physical handover of goods | HANDOVER_LOC | — | CHAR | 10 | 0 |
| `KANBA` | Kanban Indicator | KBNKZ | — | CHAR | 1 | 0 |
| `ADRN2` | Number of delivery address | ADRN2 | ADRC | CHAR | 10 | 0 |
| `CUOBJ` | Configuration (internal object number) | CUOBJ | — | NUMC | 18 | 0 |
| `XERSY` | Evaluated Receipt Settlement (ERS) | XERSY | — | CHAR | 1 | 0 |
| `EILDT` | Start Date for GR-Based Settlement | EILDT | — | DATS | 8 | 0 |
| `DRDAT` | Last Transmission | DRDAT | — | DATS | 8 | 0 |
| `DRUHR` | Time | DRUHR | — | TIMS | 6 | 0 |
| `DRUNR` | Sequential Number | DRUNR | — | NUMC | 4 | 0 |
| `AKTNR` | Promotion | WAKTION | WAKH | CHAR | 10 | 0 |
| `ABELN` | Allocation Table Number | ABELN | AUKO | CHAR | 10 | 0 |
| `ABELP` | Item number of allocation table | ABELP | — | NUMC | 5 | 0 |
| `ANZPU` | Number of Points | ANZPU | — | QUAN | 13 | 3 |
| `PUNEI` | Points unit | PUNEI | T006 | UNIT | 3 | 0 |
| `SAISO` | Season Category | SAISO | T6WSP | CHAR | 4 | 0 |
| `SAISJ` | Season Year | SAISJ | — | CHAR | 4 | 0 |
| `EBON2` | Settlement Group 2 (Rebate Settlement, Purchasing) | EBON2 | — | CHAR | 2 | 0 |
| `EBON3` | Settlement Group 3 (Rebate Settlement, Purchasing) | EBON3 | — | CHAR | 2 | 0 |
| `EBONF` | Item Relevant to Subsequent (Period-End Rebate) Settlement | EBONY | — | CHAR | 1 | 0 |
| `MLMAA` | Material ledger activated at material level | CK_ML_MAAC | — | CHAR | 1 | 0 |
| `MHDRZ` | Minimum Remaining Shelf Life | MHDRZ | — | DEC | 4 | 0 |
| `ANFNR` | RFQ Number | ANFNR | EKKO | CHAR | 10 | 0 |
| `ANFPS` | Item Number of RFQ | ANFPS | EKPO | NUMC | 5 | 0 |
| `KZKFG` | Origin of Configuration | KZCUH | — | CHAR | 1 | 0 |
| `USEQU` | Quota arrangement usage | USEQU | TMQ2 | CHAR | 1 | 0 |
| `UMSOK` | Special Stock Indicator for Physical Stock Transfer | UMSOK | — | CHAR | 1 | 0 |
| `BANFN` | Purchase Requisition Number | BANFN | — | CHAR | 10 | 0 |
| `BNFPO` | Item Number of Purchase Requisition | BNFPO | EBAN | NUMC | 5 | 0 |
| `MTART` | Material Type | MTART | T134 | CHAR | 4 | 0 |
| `UPTYP` | Subitem Category, Purchasing Document | UPTYP | TMSI1 | CHAR | 1 | 0 |
| `UPVOR` | Subitems Exist | UPVOR | — | CHAR | 1 | 0 |
| `KZWI1` | Subtotal 1 from pricing procedure for condition | KZWI1 | — | CURR | 13 | 2 |
| `KZWI2` | Subtotal 2 from pricing procedure for condition | KZWI2 | — | CURR | 13 | 2 |
| `KZWI3` | Subtotal 3 from pricing procedure for condition | KZWI3 | — | CURR | 13 | 2 |
| `KZWI4` | Subtotal 4 from pricing procedure for condition | KZWI4 | — | CURR | 13 | 2 |
| `KZWI5` | Subtotal 5 from pricing procedure for condition | KZWI5 | — | CURR | 13 | 2 |
| `KZWI6` | Subtotal 6 from pricing procedure for condition | KZWI6 | — | CURR | 13 | 2 |
| `SIKGR` | Processing key for sub-items | SIKGR | TMSI2 | CHAR | 3 | 0 |
| `MFZHI` | Maximum Cumulative Material Go-Ahead Quantity | MFZHI | — | QUAN | 15 | 3 |
| `FFZHI` | Maximum Cumulative Production Go-Ahead Quantity | FFZHI | — | QUAN | 15 | 3 |
| `RETPO` | Returns Item | RETPO | — | CHAR | 1 | 0 |
| `AUREL` | Relevant to Allocation Table | AUREL | — | CHAR | 1 | 0 |
| `BSGRU` | Reason for Ordering | BSGRU | TBSG | CHAR | 3 | 0 |
| `LFRET` | Delivery Type for Returns to Vendors | LFRET | TVLK | CHAR | 4 | 0 |
| `MFRGR` | Material freight group | MFRGR | TMFG | CHAR | 8 | 0 |
| `NRFHG` | Material qualifies for discount in kind | NRFHG | — | CHAR | 1 | 0 |
| `J_1BNBM` | Brazilian NCM Code | J_1BNBMCO1 | T604F | CHAR | 16 | 0 |
| `J_1BMATUSE` | Usage of the material | J_1BMATUSE | — | CHAR | 1 | 0 |
| `J_1BMATORG` | Origin of the material | J_1BMATORG | — | CHAR | 1 | 0 |
| `J_1BOWNPRO` | Produced in-house | J_1BOWNPRO | — | CHAR | 1 | 0 |
| `J_1BINDUST` | Material CFOP category | J_1BINDUS3 | — | CHAR | 2 | 0 |
| `ABUEB` | Release Creation Profile | ABUEB | T163P | CHAR | 4 | 0 |
| `NLABD` | Next Forecast Delivery Schedule Transmission | NLABD | — | DATS | 8 | 0 |
| `NFABD` | Next JIT Delivery Schedule Transmission | NFABD | — | DATS | 8 | 0 |
| `KZBWS` | Valuation of Special Stock | KZBWS | — | CHAR | 1 | 0 |
| `BONBA` | Rebate basis 1 | BONBA | — | CURR | 13 | 2 |
| `FABKZ` | Indicator: Item Relevant to JIT Delivery Schedules | FABKZ | — | CHAR | 1 | 0 |
| `J_1AINDXP` | Inflation Index | J_1AINDXP | J_1AINFT20 | CHAR | 5 | 0 |
| `J_1AIDATEP` | Inflation Index Date | J_1AIDATEP | — | DATS | 8 | 0 |
| `MPROF` | Manufacturer Part Profile | MPROF | — | CHAR | 4 | 0 |
| `EGLKZ` | "Outward Delivery Completed" Indicator | EGLKZ | — | CHAR | 1 | 0 |
| `KZTLF` | Partial Delivery at Item Level (Stock Transfer) | KZTUL | — | CHAR | 1 | 0 |
| `KZFME` | Units of measure usage | KZWSO | — | CHAR | 1 | 0 |
| `RDPRF` | Rounding Profile | RDPRF | RDPR | CHAR | 4 | 0 |
| `TECHS` | Parameter Variant/Standard Variant | TECHS | — | CHAR | 12 | 0 |
| `CHG_SRV` | Configuration changed | CHG_SRV | — | CHAR | 1 | 0 |
| `CHG_FPLNR` | No invoice for this item although not free of charge | CHG_FPLNR | — | CHAR | 1 | 0 |
| `MFRPN` | Manufacturer Part Number | MFRPN | — | CHAR | 40 | 0 |
| `MFRNR` | Number of a Manufacturer | MFRNR | LFA1 | CHAR | 10 | 0 |
| `EMNFR` | External manufacturer code name or number | EMNFR | — | CHAR | 10 | 0 |
| `NOVET` | Item blocked for SD delivery | NOVET | — | CHAR | 1 | 0 |
| `AFNAM` | Name of Requisitioner/Requester | AFNAM | — | CHAR | 12 | 0 |
| `TZONRC` | Time zone of recipient location | TSEGZONREC | — | CHAR | 6 | 0 |
| `IPRKZ` | Period Indicator for Shelf Life Expiration Date | DATTP | — | CHAR | 1 | 0 |
| `LEBRE` | Indicator for Service-Based Invoice Verification | LEBRE | — | CHAR | 1 | 0 |
| `BERID` | MRP Area | BERID | MDLV | CHAR | 10 | 0 |
| `XCONDITIONS` | Conditions for item although no invoice | XCONDITIONS | — | CHAR | 1 | 0 |
| `APOMS` | APO as Planning System | APOMS | — | CHAR | 1 | 0 |
| `CCOMP` | Posting Logic in the Case of Stock Transfers | MMPUR_CCOMP | — | CHAR | 1 | 0 |
| `GRANT_NBR` | Grant | GM_GRANT_NBR | — | CHAR | 20 | 0 |
| `FKBER` | Functional Area | FKBER | — | CHAR | 16 | 0 |
| `STATUS` | Status of Purchasing Document Item | EPSTATU | — | CHAR | 1 | 0 |
| `RESLO` | Issuing Storage Location for Stock Transport Order | RESLO | T001L | CHAR | 4 | 0 |
| `KBLNR` | Document Number for Earmarked Funds | KBLNR | — | CHAR | 10 | 0 |
| `KBLPOS` | Earmarked Funds: Document Item | KBLPOS | — | NUMC | 3 | 0 |
| `WEORA` | Acceptance At Origin | WEORA | — | CHAR | 1 | 0 |
| `SRV_BAS_COM` | Service-Based Commitment | SRV_BAS_COM | — | CHAR | 1 | 0 |
| `PRIO_URG` | Requirement Urgency | PRIO_URG | PURG | NUMC | 2 | 0 |
| `PRIO_REQ` | Requirement Priority | PRIO_REQ | PREQ | NUMC | 3 | 0 |
| `EMPST` | Receiving point | EMPST | — | CHAR | 25 | 0 |
| `DIFF_INVOICE` | Differential Invoicing | DIFF_INVOICE | — | CHAR | 2 | 0 |
| `TRMRISK_RELEVANT` | Risk Relevancy in Purchasing | PUR_TRM_RISK_RELEVANCY | — | CHAR | 2 | 0 |
| `SPE_ABGRU` | Reason for rejection of quotations and sales orders | ABGRU | — | CHAR | 2 | 0 |
| `SPE_CRM_SO` | CRM Sales Order Number for TPOP Process | /SPE/VBELN_CRM | — | CHAR | 10 | 0 |
| `SPE_CRM_SO_ITEM` | CRM Sales Order Item Number in TPOP Process | /SPE/POSNR_CRM | — | NUMC | 6 | 0 |
| `SPE_CRM_REF_SO` | CRM Reference Order Number for TPOP Process | /SPE/REF_VBELN_CRM | — | CHAR | 35 | 0 |
| `SPE_CRM_REF_ITEM` | CRM Reference Sales Order Item Number in TPOP Process | /SPE/REF_POSNR_CRM | — | CHAR | 6 | 0 |
| `SPE_CRM_FKREL` | Billing Relevance CRM | /SPE/FKREL_CRM | — | CHAR | 1 | 0 |
| `SPE_CHNG_SYS` | Last Changer's System Type | /SPE/INB_CHNG_SYS | — | CHAR | 1 | 0 |
| `SPE_INSMK_SRC` | Stock Type of Source Storage Location in STO | /SPE/INSMK_SRC | — | CHAR | 1 | 0 |
| `SPE_CQ_CTRLTYPE` | CQ Control Type | /SPE/CQ_CONTROL_TYPE | — | CHAR | 1 | 0 |
| `SPE_CQ_NOCQ` | No Transmission of Cumulative Quantities in SA Release | /SPE/CQ_NOCQ | — | CHAR | 1 | 0 |
| `REASON_CODE` | Goods Receipt Reason Code | /SAPPSPRO/_GR_REASON_CODE | — | CHAR | 4 | 0 |
| `CQU_SAR` | Cumulative Goods Receipts from Redirected Purchase Orders | CQU_SAR | — | QUAN | 15 | 3 |
| `ANZSN` | Number of serial numbers | ANZSN | — | INT4 | 10 | 0 |
| `SPE_EWM_DTC` | EWM Delivery Based Tolerance Check | /SPE/EWM_DTC | — | CHAR | 1 | 0 |
| `EXLIN` | Item Number Length | EXLIN | — | CHAR | 40 | 0 |
| `EXSNR` | External Sorting | EXSNR | — | NUMC | 5 | 0 |
| `EHTYP` | External Hierarchy Category | EHTYP | TMSRM_EHTYP | CHAR | 4 | 0 |
| `RETPC` | Retention in Percent | RETPZ | — | DEC | 5 | 2 |
| `DPTYP` | Down Payment Indicator | ME_DPTYP | — | CHAR | 4 | 0 |
| `DPPCT` | Down Payment Percentage | ME_DPPCNT | — | DEC | 5 | 2 |
| `DPAMT` | Down Payment Amount in Document Currency | ME_DPAMNT | — | CURR | 11 | 2 |
| `DPDAT` | Due Date for Down Payment | ME_DPDDAT | — | DATS | 8 | 0 |
| `FLS_RSTO` | Store Return with Inbound and Outbound Delivery | FLS_RSTO | — | CHAR | 1 | 0 |
| `EXT_RFX_NUMBER` | Document Number of External Document | ME_PUR_EXT_DOC_ID | — | CHAR | 35 | 0 |
| `EXT_RFX_ITEM` | Item Number of External Document | ME_PUR_EXT_DOC_ITEM_ID | — | CHAR | 10 | 0 |
| `EXT_RFX_SYSTEM` | Logical System | LOGSYSTEM | — | CHAR | 10 | 0 |
| `SRM_CONTRACT_ID` | Central Contract | SRM_CONTRACT_ID | — | CHAR | 10 | 0 |
| `SRM_CONTRACT_ITM` | Central Contract Item Number | SRM_CONTRACT_ITEM | — | NUMC | 10 | 0 |
| `BLK_REASON_ID` | Blocking Reason - ID | BLK_REASON_ID | — | CHAR | 4 | 0 |
| `BLK_REASON_TXT` | Blocking Reason - Text | BLK_REASON_TXT | — | CHAR | 40 | 0 |
| `ITCONS` | Real-Time Consumption Posting of Subcontracting Components | ME_IR_CO_ORDER | — | CHAR | 1 | 0 |
| `FIXMG` | Delivery Date and Quantity Fixed | ME_FIXMG | — | CHAR | 1 | 0 |
| `WABWE` | Indicator for GI-based goods receipt | WABWE | — | CHAR | 1 | 0 |
| `TC_AUT_DET` | Tax Code Automatically Determined | J_1BTC_AUT_DET | — | CHAR | 2 | 0 |
| `MANUAL_TC_REASON` | Manual Tax Code Reason | J_1BMANUAL_TC_REASON | — | CHAR | 2 | 0 |
| `FISCAL_INCENTIVE` | Tax Incentive Type | J_1BFISCAL_INCENTIVE_CODE | — | CHAR | 4 | 0 |
| `FISCAL_INCENTIVE_ID` | Incentive ID | J_1BFISCAL_INCENTIVE_ID | — | CHAR | 4 | 0 |
| `ADVCODE` | Advice Code | /ISDFPS/ADVCODE | — | CHAR | 2 | 0 |
| `BUDGET_PD` | FM: Budget Period | FM_BUDGET_PERIOD | — | CHAR | 10 | 0 |
| `EXCPE` | Acceptance Period | EXCPE | — | NUMC | 2 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T006` | `MEINS`, `BPRME`, `LMEIN`, `GEWEI`, `VOLEH`, `PUNEI` |
| `EKKO` | `EBELN`, `KONNR`, `ANFNR` |
| `EKPO` | `KTPNR`, `UEBPO`, `ANFPS` |
| `LFA1` | `KOLIF`, `EMLIF`, `MFRNR` |
| `MARA` | `MATNR`, `EMATN`, `SATNR` |
| `ADRC` | `ADRNR`, `ADRN2` |
| `CEPC` | `KO_PRCTR`, `KO_PPRCTR` |
| `T001L` | `LGORT`, `RESLO` |
| `AUKO` | `ABELN` |
| `EBAN` | `BNFPO` |
| `EINA` | `INFNR` |
| `ESLH` | `PACKNO` |
| `FMFPO` | `FIPOS` |
| `J_1AINFT20` | `J_1AINDXP` |
| `KNA1` | `KUNNR` |
| `MDLV` | `BERID` |
| `PREQ` | `PRIO_REQ` |
| `PURG` | `PRIO_URG` |
| `RDPR` | `RDPRF` |
| `T000` | `MANDT` |
| `T001` | `BUKRS` |
| `T001W` | `WERKS` |
| `T007A` | `MWSKZ` |
| `T023` | `MATKL` |
| `T027A` | `EVERS` |
| `T134` | `MTART` |
| `T148` | `SOBKZ` |
| `T149C` | `BWTTY` |
| `T149D` | `BWTAR` |
| `T163` | `PSTYP` |
| `T163K` | `KNTTP` |
| `T163L` | `BSTAE` |
| `T163P` | `ABUEB` |
| `T604F` | `J_1BNBM` |
| `T6WSP` | `SAISO` |
| `TBSG` | `BSGRU` |
| `TINC` | `INCO1` |
| `TMAM` | `AGMEM` |
| `TMFG` | `MFRGR` |
| `TMQ2` | `USEQU` |
| `TMSI1` | `UPTYP` |
| `TMSI2` | `SIKGR` |
| `TMSRM_EHTYP` | `EHTYP` |
| `TQ05` | `ZGTYP` |
| `TQ08` | `SSQSS` |
| `TTXJ` | `TXJCD` |
| `TVLK` | `LFRET` |
| `WAKH` | `AKTNR` |
| `WYT1` | `LTSNR` |
