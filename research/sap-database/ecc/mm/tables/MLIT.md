# MLIT — SAP ECC 表结构

- **字段总数**: 43
- **所属模块**: ECC mm
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `BELNR` | Number of a Material Ledger Document/Price Change Document | CK_BELNR | — | CHAR | 10 | 0 |
| `KJAHR` | Material Ledger Document/Price Change Document: Storage Year | CK_KJAHR | — | NUMC | 4 | 0 |
| `POSNR` | Item in Material Ledger Document | CK_MLPOS | — | NUMC | 6 | 0 |
| `URZEILE` | Original item in material or invoice document | CK_URZEILE | — | NUMC | 6 | 0 |
| `MATNR` | Material Number | MATNR | MARA | CHAR | 18 | 0 |
| `BWTAR` | Valuation Type | BWTAR_D | T149D | CHAR | 10 | 0 |
| `BWKEY` | Valuation Area | BWKEY | T001K | CHAR | 4 | 0 |
| `KALNR` | Cost Estimate Number for Cost Est. w/o Qty Structure | CK_KALNR | — | NUMC | 12 | 0 |
| `MEINS` | Unit of Measure for Material Valuation | CKML_MEINS | T006 | UNIT | 3 | 0 |
| `SPART` | Division | SPART | TSPA | CHAR | 2 | 0 |
| `GSBER` | Business Area | GSBER | — | CHAR | 4 | 0 |
| `BWMOD` | Valuation Grouping Code | BWMOD | — | CHAR | 4 | 0 |
| `BUKRS` | Company Code | BUKRS | T001 | CHAR | 4 | 0 |
| `KTOPL` | Chart of Accounts | KTOPL | T004 | CHAR | 4 | 0 |
| `MLAST` | Material Price Determination: Control | CK_ML_ABST | — | CHAR | 1 | 0 |
| `PSART` | Item type in material ledger document | CK_PSART | — | CHAR | 2 | 0 |
| `BELNR_EA` | Number of a Material Ledger Document/Price Change Document | CK_BELNR | — | CHAR | 10 | 0 |
| `KJAHR_EA` | Material Ledger Document/Price Change Document: Storage Year | CK_KJAHR | — | NUMC | 4 | 0 |
| `BELNR_MA` | Number of a Material Ledger Document/Price Change Document | CK_BELNR | — | CHAR | 10 | 0 |
| `KJAHR_MA` | Material Ledger Document/Price Change Document: Storage Year | CK_KJAHR | — | NUMC | 4 | 0 |
| `ASCHEMA` | Material Update Structure | CKML_ASCHEMA | — | CHAR | 4 | 0 |
| `PTYP` | Original process category | CK_PTYP_ORG | — | CHAR | 4 | 0 |
| `PTYP_KAT` | Process category for category determination | CK_PTYP_KAT | — | CHAR | 4 | 0 |
| `PTYP_BVALT` | Process category for procurement alt. or consuption alt. | CK_PTYP_BVALT | — | CHAR | 4 | 0 |
| `PTYP_PROC` | Process category of the process | CK_PTYP_PROC | — | CHAR | 4 | 0 |
| `BEWARTGRP` | Movement Type Group for ML Update | CKML_MLBWG | — | CHAR | 2 | 0 |
| `KATEGORIE` | Category in Material Update Structure | CKML_KATEGORIE | — | CHAR | 2 | 0 |
| `BVALT` | Procurement alternative/process | CKML_ALPROCNR | — | NUMC | 12 | 0 |
| `PROCESS` | Production Process | CKML_F_PROCNR | — | NUMC | 12 | 0 |
| `CSPLIT` | Apportionment Structure | CSPLIT | — | CHAR | 4 | 0 |
| `VBELN` | Sales and Distribution Document Number | VBELN | — | CHAR | 10 | 0 |
| `VBELP` | Item number of the SD document | POSNR | — | NUMC | 6 | 0 |
| `PSPNR` | Work Breakdown Structure Element (WBS Element) | PS_PSP_PNR | — | NUMC | 8 | 0 |
| `LIFNR` | Account Number of Vendor or Creditor | LIFNR | — | CHAR | 10 | 0 |
| `KZBWS` | Valuation of Special Stock | KZBWS | — | CHAR | 1 | 0 |
| `XOBEW` | Vendor Stock Valuation Indicator | XOBEW | — | CHAR | 1 | 0 |
| `SOBKZ` | Special Stock Indicator | SOBKZ | — | CHAR | 1 | 0 |
| `XABRERR` | Indicates that error(s) occurred during last price determ. | CK_XABRERR | — | CHAR | 1 | 0 |
| `BELNR_CONS` | Number of a Material Ledger Document/Price Change Document | CK_BELNR | — | CHAR | 10 | 0 |
| `KJAHR_CONS` | Material Ledger Document/Price Change Document: Storage Year | CK_KJAHR | — | NUMC | 4 | 0 |
| `BELNR_WIP` | Number of a Material Ledger Document/Price Change Document | CK_BELNR | — | CHAR | 10 | 0 |
| `KJAHR_WIP` | Material Ledger Document/Price Change Document: Storage Year | CK_KJAHR | — | NUMC | 4 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `MARA` | `MATNR` |
| `T000` | `MANDT` |
| `T001` | `BUKRS` |
| `T001K` | `BWKEY` |
| `T004` | `KTOPL` |
| `T006` | `MEINS` |
| `T149D` | `BWTAR` |
| `TSPA` | `SPART` |
