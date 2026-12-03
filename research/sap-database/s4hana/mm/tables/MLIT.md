# MLIT — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table MLIT.

- **字段总数**: 44
- **主键字段**: 4
- **所属模块**: MM 物料管理
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `BELNR` | Number of a Material Ledger Document/Price Change Document | CHAR | 10 |
| 3 | `KJAHR` | Material Ledger Document/Price Change Document: Storage Year | NUMC | 4 |
| 4 | `POSNR` | Item in Material Ledger Document | NUMC | 6 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `BELNR` | Number of a Material Ledger Document/Price Change Document | CHAR | 10 | 0 | — | CK_BELNR |
| 🔑 | `KJAHR` | Material Ledger Document/Price Change Document: Storage Year | NUMC | 4 | 0 | — | CK_KJAHR |
| 🔑 | `POSNR` | Item in Material Ledger Document | NUMC | 6 | 0 | — | CK_MLPOS |
|  | `URZEILE` | Original Item in Material or Invoice Document | NUMC | 6 | 0 | — | CK_URZEILE |
|  | `MATNR` | Material Number | CHAR | 40 | 0 | MARA | MATNR |
|  | `BWTAR` | Valuation Type | CHAR | 10 | 0 | T149D | BWTAR_D |
|  | `BWKEY` | Valuation area | CHAR | 4 | 0 | T001K | BWKEY |
|  | `KALNR` | Cost Estimate Number for Cost Est. w/o Qty Structure | NUMC | 12 | 0 | — | CK_KALNR |
|  | `MEINS` | Unit of Measure for Material Valuation | UNIT | 3 | 0 | T006 | CKML_MEINS |
|  | `SPART` | Division | CHAR | 2 | 0 | TSPA | SPART |
|  | `GSBER` | Business Area | CHAR | 4 | 0 | — | GSBER |
|  | `BWMOD` | Valuation Grouping Code | CHAR | 4 | 0 | — | BWMOD |
|  | `BUKRS` | Company Code | CHAR | 4 | 0 | T001 | BUKRS |
|  | `KTOPL` | Chart of Accounts | CHAR | 4 | 0 | T004 | KTOPL |
|  | `MLAST` | Material Price Determination: Control | CHAR | 1 | 0 | — | CK_ML_ABST |
|  | `PSART` | Item Type in Material Ledger Document | CHAR | 2 | 0 | — | CK_PSART |
|  | `BELNR_EA` | Number of a Material Ledger Document/Price Change Document | CHAR | 10 | 0 | — | CK_BELNR |
|  | `KJAHR_EA` | Material Ledger Document/Price Change Document: Storage Year | NUMC | 4 | 0 | — | CK_KJAHR |
|  | `BELNR_MA` | Number of a Material Ledger Document/Price Change Document | CHAR | 10 | 0 | — | CK_BELNR |
|  | `KJAHR_MA` | Material Ledger Document/Price Change Document: Storage Year | NUMC | 4 | 0 | — | CK_KJAHR |
|  | `ASCHEMA` | Material Update Structure | CHAR | 4 | 0 | — | CKML_ASCHEMA |
|  | `PTYP` | Original Process Category | CHAR | 4 | 0 | — | CK_PTYP_ORG |
|  | `PTYP_KAT` | Process Category for Category Determination | CHAR | 4 | 0 | — | CK_PTYP_KAT |
|  | `PTYP_BVALT` | Process Category for Procurement Alt. or Consuption Alt. | CHAR | 4 | 0 | — | CK_PTYP_BVALT |
|  | `PTYP_PROC` | Process Category of the Process | CHAR | 4 | 0 | — | CK_PTYP_PROC |
|  | `BEWARTGRP` | Movement Type Group for ML Update | CHAR | 2 | 0 | — | CKML_MLBWG |
|  | `KATEGORIE` | Category in Material Update Structure | CHAR | 2 | 0 | — | CKML_KATEGORIE |
|  | `BVALT` | Procurement Alternative/Process | NUMC | 12 | 0 | — | CKML_ALPROCNR |
|  | `PROCESS` | Production Process | NUMC | 12 | 0 | — | CKML_F_PROCNR |
|  | `CSPLIT` | Apportionment Structure | CHAR | 4 | 0 | — | CSPLIT |
|  | `VBELN` | Sales and Distribution Document Number | CHAR | 10 | 0 | — | VBELN |
|  | `VBELP` | Item number of the SD document | NUMC | 6 | 0 | — | POSNR |
|  | `PSPNR` | Work Breakdown Structure Element (WBS Element) | NUMC | 8 | 0 | — | PS_PSP_PNR |
|  | `LIFNR` | Account Number of Supplier | CHAR | 10 | 0 | — | LIFNR |
|  | `KZBWS` | Valuation of Special Stock | CHAR | 1 | 0 | — | KZBWS |
|  | `XOBEW` | Vendor Stock Valuation Indicator | CHAR | 1 | 0 | — | XOBEW |
|  | `SOBKZ` | Special Stock Indicator | CHAR | 1 | 0 | — | SOBKZ |
|  | `XABRERR` | Indicates that Error(s) Occurred During Last Price Determ. | CHAR | 1 | 0 | — | CK_XABRERR |
|  | `BELNR_CONS` | Number of a Material Ledger Document/Price Change Document | CHAR | 10 | 0 | — | CK_BELNR |
|  | `KJAHR_CONS` | Material Ledger Document/Price Change Document: Storage Year | NUMC | 4 | 0 | — | CK_KJAHR |
|  | `BELNR_WIP` | Number of a Material Ledger Document/Price Change Document | CHAR | 10 | 0 | — | CK_BELNR |
|  | `KJAHR_WIP` | Material Ledger Document/Price Change Document: Storage Year | NUMC | 4 | 0 | — | CK_KJAHR |
|  | `PRCTR` | Profit Center | CHAR | 10 | 0 | — | PRCTR |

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
