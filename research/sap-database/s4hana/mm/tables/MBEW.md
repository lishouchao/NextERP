# MBEW — SAP S/4HANA 表结构

> MBEW is closely related to MBEWH (Material Valuation: History), as they both deal with material valuation but serve different purposes:

- **字段总数**: 110
- **主键字段**: 4
- **所属模块**: MM 物料管理
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `MATNR` | Material Number | CHAR | 40 |
| 3 | `BWKEY` | Valuation area | CHAR | 4 |
| 4 | `BWTAR` | Valuation Type | CHAR | 10 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `MATNR` | Material Number | CHAR | 40 | 0 | MARA | MATNR |
| 🔑 | `BWKEY` | Valuation area | CHAR | 4 | 0 | T001K | BWKEY |
| 🔑 | `BWTAR` | Valuation Type | CHAR | 10 | 0 | — | BWTAR_D |
|  | `LVORM` | Deletion flag for all material data of a valuation type | CHAR | 1 | 0 | — | LVOBA |
|  | `LBKUM` | Total Valuated Stock | QUAN | 13 | 3 | — | LBKUM |
|  | `SALK3` | Value of Total Valuated Stock | CURR | 13 | 2 | — | SALK3 |
|  | `VPRSV` | Price control indicator | CHAR | 1 | 0 | — | VPRSV |
|  | `VERPR` | Moving Average Price/Periodic Unit Price | CURR | 11 | 2 | — | VERPR |
|  | `STPRS` | Standard price | CURR | 11 | 2 | — | STPRS |
|  | `PEINH` | Price unit | DEC | 5 | 0 | — | PEINH |
|  | `BKLAS` | Valuation Class | CHAR | 4 | 0 | T025 | BKLAS |
|  | `SALKV` | Value based on moving average price (only with price ctrl S) | CURR | 13 | 2 | — | SALKV |
|  | `VMKUM` | Total valuated stock in previous period | QUAN | 13 | 3 | — | VMKUM |
|  | `VMSAL` | Value of total valuated stock in previous period | CURR | 13 | 2 | — | VMSAL |
|  | `VMVPR` | Price Control Indicator in Previous Period | CHAR | 1 | 0 | — | VMVPR |
|  | `VMVER` | Moving Average Price/Periodic Unit Price in Previous Period | CURR | 11 | 2 | — | VMVER |
|  | `VMSTP` | Standard price in the previous period | CURR | 11 | 2 | — | VMSTP |
|  | `VMPEI` | Price unit of previous period | DEC | 5 | 0 | — | VMPEI |
|  | `VMBKL` | Valuation Class in Previous Period | CHAR | 4 | 0 | T025 | VMBKL |
|  | `VMSAV` | Value based on moving average price (previous period) | CURR | 13 | 2 | — | VMSAV |
|  | `VJKUM` | Total Valuated Stock in Previous Year | QUAN | 13 | 3 | — | VJKUM |
|  | `VJSAL` | Value of total valuated stock in previous year | CURR | 13 | 2 | — | VJSAL |
|  | `VJVPR` | Price Control Indicator in Previous Year | CHAR | 1 | 0 | — | VJVPR |
|  | `VJVER` | Moving Average Price/Periodic Unit Price in Previous Year | CURR | 11 | 2 | — | VJVER |
|  | `VJSTP` | Standard price in previous year | CURR | 11 | 2 | — | VJSTP |
|  | `VJPEI` | Price unit of previous year | DEC | 5 | 0 | — | VJPEI |
|  | `VJBKL` | Valuation Class in Previous Year | CHAR | 4 | 0 | T025 | VJBKL |
|  | `VJSAV` | Value based on moving average price (previous year) | CURR | 13 | 2 | — | VJSAV |
|  | `LFGJA` | Fiscal Year of Current Period | NUMC | 4 | 0 | — | LFGJA |
|  | `LFMON` | Current period (posting period) | NUMC | 2 | 0 | — | LFMON |
|  | `BWTTY` | Valuation Category | CHAR | 1 | 0 | T149 | BWTTY_D |
|  | `STPRV` | Previous Price | CURR | 11 | 2 | — | STPRV |
|  | `LAEPR` | Date of Last Price Change | DATS | 8 | 0 | — | LAEPR |
|  | `ZKPRS` | Future Price | CURR | 11 | 2 | — | DZKPRS |
|  | `ZKDAT` | Date as of which the price is valid | DATS | 8 | 0 | — | DZKDAT |
|  | `TIMESTAMP` | UTC Time Stamp in Short Form (YYYYMMDDhhmmss) | DEC | 15 | 0 | — | TIMESTAMP |
|  | `BWPRS` | Valuation price based on tax law: level 1 | CURR | 11 | 2 | — | BWPRS |
|  | `BWPRH` | Valuation price based on commercial law: level 1 | CURR | 11 | 2 | — | BWPRH |
|  | `VJBWS` | Valuation price based on tax law: level 3 | CURR | 11 | 2 | — | VJBWS |
|  | `VJBWH` | Valuation price based on commercial law: level 3 | CURR | 11 | 2 | — | VJBWH |
|  | `VVJSL` | Value of total valuated stock in year before last | CURR | 13 | 2 | — | VVJSL |
|  | `VVJLB` | Total valuated stock in year before last | QUAN | 13 | 3 | — | VVJLB |
|  | `VVMLB` | Total valuated stock in period before last | QUAN | 13 | 3 | — | VVMLB |
|  | `VVSAL` | Value of total valuated stock in period before last | CURR | 13 | 2 | — | VVSAL |
|  | `ZPLPR` | Future planned price | CURR | 11 | 2 | — | DZPLPR |
|  | `ZPLP1` | Future Planned Price 1 | CURR | 11 | 2 | — | DZPLP1 |
|  | `ZPLP2` | Future Planned Price 2 | CURR | 11 | 2 | — | DZPLP2 |
|  | `ZPLP3` | Future Planned Price 3 | CURR | 11 | 2 | — | DZPLP3 |
|  | `ZPLD1` | Date from Which Future Planned Price 1 Is Valid | DATS | 8 | 0 | — | DZPLD1 |
|  | `ZPLD2` | Date from Which Future Planned Price 2 Is Valid | DATS | 8 | 0 | — | DZPLD2 |
|  | `ZPLD3` | Date from Which Future Planned Price 3 Is Valid | DATS | 8 | 0 | — | DZPLD3 |
|  | `PPERZ` | Period for future standard cost estimate (deactivated) | ACCP | 6 | 0 | — | PPERZ |
|  | `PPERL` | Period for current standard cost estimate (deactivated) | ACCP | 6 | 0 | — | PPERL |
|  | `PPERV` | Period for previous standard cost estimate (deactivated) | ACCP | 6 | 0 | — | PPERV |
|  | `KALKZ` | Indicator: standard cost estimate for future period | CHAR | 1 | 0 | — | KAXKZ |
|  | `KALKL` | Standard Cost Estimate for Current Period | CHAR | 1 | 0 | — | KALKL |
|  | `KALKV` | Indicator: Standard Cost Estimate for Previous Period | CHAR | 1 | 0 | — | KALKV |
|  | `KALSC` | Overhead key (deactivated) | CHAR | 6 | 0 | — | KALSC |
|  | `XLIFO` | LIFO/FIFO-Relevant | CHAR | 1 | 0 | — | XLIFO |
|  | `MYPOL` | Pool number for LIFO valuation | CHAR | 4 | 0 | TPOOL | MYPOOL |
|  | `BWPH1` | Valuation price based on commercial law: level 2 | CURR | 11 | 2 | — | BWPH1 |
|  | `BWPS1` | Valuation price based on tax law: level 2 | CURR | 11 | 2 | — | BWPS1 |
|  | `ABWKZ` | Lowest value: devaluation indicator | NUMC | 2 | 0 | — | ABWKZ |
|  | `PSTAT` | Maintenance status | CHAR | 15 | 0 | — | PSTAT_D |
|  | `KALN1` | Cost Estimate Number - Product Costing | NUMC | 12 | 0 | * | CK_KALNR1 |
|  | `KALNR` | Cost Estimate Number for Cost Est. w/o Qty Structure | NUMC | 12 | 0 | * | CK_KALNR |
|  | `BWVA1` | Valuation Variant for Future Standard Cost Estimate | CHAR | 3 | 0 | TCK05 | CK_BWVA1 |
|  | `BWVA2` | Valuation Variant for Current Standard Cost Estimate | CHAR | 3 | 0 | TCK05 | CK_BWVA2 |
|  | `BWVA3` | Valuation Variant for Previous Standard Cost Estimate | CHAR | 3 | 0 | TCK05 | CK_BWVA3 |
|  | `VERS1` | Costing Version of Future Standard Cost Estimate | NUMC | 2 | 0 | — | CK_TVERS1 |
|  | `VERS2` | Costing Version of Current Standard Cost Estimate | NUMC | 2 | 0 | — | CK_TVERS2 |
|  | `VERS3` | Costing Version of Previous Standard Cost Estimate | NUMC | 2 | 0 | — | CK_TVERS3 |
|  | `HRKFT` | Origin Group as Subdivision of Cost Element | CHAR | 4 | 0 | TKKH1 | HRKFT |
|  | `KOSGR` | Costing Overhead Group | CHAR | 10 | 0 | TCK14 | CK_KOSGR |
|  | `PPRDZ` | Period of Future Standard Cost Estimate | NUMC | 3 | 0 | — | CK_PPRDZ |
|  | `PPRDL` | Period of Current Standard Cost Estimate | NUMC | 3 | 0 | — | CK_PPRDL |
|  | `PPRDV` | Period of Previous Standard Cost Estimate | NUMC | 3 | 0 | — | CK_PPRDV |
|  | `PDATZ` | Fiscal Year of Future Standard Cost Estimate | NUMC | 4 | 0 | — | CK_PDATZ |
|  | `PDATL` | Fiscal Year of Current Standard Cost Estimate | NUMC | 4 | 0 | — | CK_PDATL |
|  | `PDATV` | Fiscal Year of Previous Standard Cost Estimate | NUMC | 4 | 0 | — | CK_PDATV |
|  | `EKALR` | Material Is Costed with Quantity Structure | CHAR | 1 | 0 | — | CK_EKALREL |
|  | `VPLPR` | Previous Planned Price | CURR | 11 | 2 | — | VPLPR |
|  | `MLMAA` | Material Ledger Activated at Material Level | CHAR | 1 | 0 | — | CK_ML_MAAC |
|  | `MLAST` | Material Price Determination: Control | CHAR | 1 | 0 | — | CK_ML_ABST |
|  | `LPLPR` | Current Planned Price | CURR | 11 | 2 | — | CK_LPLPR |
|  | `VKSAL` | Value of Total Valuated Stock at Sales Price | CURR | 13 | 2 | — | VKSAL |
|  | `HKMAT` | Material-related origin | CHAR | 1 | 0 | — | HKMAT |
|  | `SPERW` | Physical Inventory Blocking Indicator | CHAR | 1 | 0 | — | SPERR |
|  | `KZIWL` | Phys. inventory indicator for  value-only material | CHAR | 3 | 0 | — | KZIWL |
|  | `WLINL` | Date of Last Posted Count | DATS | 8 | 0 | — | DLINL |
|  | `ABCIW` | Physical Inventory Indicator for Cycle Counting | CHAR | 1 | 0 | * | ABCIN |
|  | `BWSPA` | Valuation margin | DEC | 6 | 2 | — | BWSPA |
|  | `LPLPX` | Fixed Portion of Current Planned Price | CURR | 11 | 2 | — | CK_LPLPX |
|  | `VPLPX` | Fixed Portion of Previous Planned Price | CURR | 11 | 2 | — | CK_VPLPX |
|  | `FPLPX` | Fixed Portion of Future Planned Price | CURR | 11 | 2 | — | CK_ZPLPX |
|  | `LBWST` | Val. Strat. for Current Plan Price, Sales Order/Proj. Stock | CHAR | 1 | 0 | — | CK_LBWST |
|  | `VBWST` | Valuation Strategy for Previous Planned Price, Special Stock | CHAR | 1 | 0 | — | CK_VBWST |
|  | `FBWST` | Valuation Strategy for Future Planned Price, Special Stock | CHAR | 1 | 0 | — | CK_ZBWST |
|  | `EKLAS` | Valuation Class for Sales Order Stock | CHAR | 4 | 0 | T025 | EKLAS |
|  | `QKLAS` | Valuation Class for Project Stock | CHAR | 4 | 0 | T025 | QKLAS |
|  | `MTUSE` | Usage of the material | CHAR | 1 | 0 | — | J_1BMATUSE |
|  | `MTORG` | Origin of the material | CHAR | 1 | 0 | — | J_1BMATORG |
|  | `OWNPR` | Produced in-house | CHAR | 1 | 0 | — | J_1BOWNPRO |
|  | `XBEWM` | Valuation based on the batch-specific unit of measure | CHAR | 1 | 0 | — | XBEWW |
|  | `BWPEI` | Price unit for valuation prices based on tax/commercial law | DEC | 5 | 0 | — | BWPEI |
|  | `MBRUE` | MBEWH rec. already exists for per. before last of MBEW per. | CHAR | 1 | 0 | — | MBRUE |
|  | `OKLAS` | Valuation Class for Special Stock at the Vendor | CHAR | 4 | 0 | T025 | OKLAS |
|  | `DUMMY_VAL_INCL_EEW_PS` | MD Product valuation extension field element | CHAR | 1 | 0 | — | VAL_INCL_EEW |
|  | `OIPPINV` | Prepaid Inventory Flag for Material Valuation Type Segment | CHAR | 1 | 0 | — | JV_PPINV |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T025` | `BKLAS`, `VMBKL`, `VJBKL`, `EKLAS`, `QKLAS`, `OKLAS` |
| `TCK05` | `BWVA1`, `BWVA2`, `BWVA3` |
| `MARA` | `MATNR` |
| `T000` | `MANDT` |
| `T001K` | `BWKEY` |
| `T149` | `BWTTY` |
| `TCK14` | `KOSGR` |
| `TKKH1` | `HRKFT` |
| `TPOOL` | `MYPOL` |
