# BSET — SAP S/4HANA 表结构

> SAP table BSET has 5 primary key fields: MANDT,BUKRS,BELNR,GJAHR,BUZEI.

- **字段总数**: 43
- **主键字段**: 5
- **所属模块**: FI/CO 财务会计与管理会计
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `BUKRS` | Company Code | CHAR | 4 |
| 3 | `BELNR` | Document Number of an Accounting Document | CHAR | 10 |
| 4 | `GJAHR` | Fiscal Year | NUMC | 4 |
| 5 | `BUZEI` | Number of Line Item Within Accounting Document | NUMC | 3 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `BUKRS` | Company Code | CHAR | 4 | 0 | T001 | BUKRS |
| 🔑 | `BELNR` | Document Number of an Accounting Document | CHAR | 10 | 0 | — | BELNR_D |
| 🔑 | `GJAHR` | Fiscal Year | NUMC | 4 | 0 | — | GJAHR |
| 🔑 | `BUZEI` | Number of Line Item Within Accounting Document | NUMC | 3 | 0 | — | BUZEI |
|  | `TAX_COUNTRY` | Tax Reporting Country/Region | CHAR | 3 | 0 | — | FOT_TAX_COUNTRY |
|  | `MWSKZ` | Tax on sales/purchases code | CHAR | 2 | 0 | T007A | MWSKZ |
|  | `TXDAT_FROM` | Valid-From Date of the Tax Rate | DATS | 8 | 0 | — | FOT_TXDAT_FROM |
|  | `HKONT` | General Ledger Account | CHAR | 10 | 0 | SKB1 | HKONT |
|  | `TXGRP` | Group Indicator for Tax Line Items | NUMC | 3 | 0 | — | TXGRP |
|  | `SHKZG` | Debit/Credit Indicator | CHAR | 1 | 0 | — | SHKZG |
|  | `HWBAS` | Tax Base Amount in Local Currency | CURR | 23 | 2 | — | HWBAS_BSES |
|  | `FWBAS` | Tax Base Amount in Document Currency | CURR | 23 | 2 | — | FWBAS_BSES |
|  | `HWSTE` | Tax Amount in Local Currency | CURR | 23 | 2 | — | HWSTE |
|  | `FWSTE` | Tax Amount in Document Currency | CURR | 23 | 2 | — | FWSTE |
|  | `KTOSL` | Transaction Key | CHAR | 3 | 0 | — | KTOSL |
|  | `KNUMH` | Number of the Condition Record | CHAR | 10 | 0 | — | KNUMH |
|  | `STCEG` | VAT Registration Number | CHAR | 20 | 0 | — | STCEG |
|  | `EGBLD` | Country/Region of Destination for Delivery of Goods | CHAR | 3 | 0 | — | EGBLD |
|  | `EGLLD` | Supplying Country/Region for Delivery of Goods | CHAR | 3 | 0 | — | EGLLD |
|  | `TXJCD` | Tax Jurisdiction | CHAR | 15 | 0 | TTXJ | TXJCD |
|  | `H2STE` | Tax Amount in Local Currency 2 | CURR | 23 | 2 | — | H2STE |
|  | `H3STE` | Tax Amount in Local Currency 3 | CURR | 23 | 2 | — | H3STE |
|  | `H2BAS` | Tax Base Amount in Local Currency 2 | CURR | 23 | 2 | — | H2BAS_BSES |
|  | `H3BAS` | Tax Base Amount in Local Currency 3 | CURR | 23 | 2 | — | H3BAS_BSES |
|  | `KSCHL` | Condition Type | CHAR | 4 | 0 | T685 | KSCHL |
|  | `STMDT` | Date on Which the Tax Return Was Made | DATS | 8 | 0 | — | STMDT_BSET |
|  | `STMTI` | Time of Program Run for the Tax Return | CHAR | 6 | 0 | — | STMTI_BSET |
|  | `MLDDT` | Reporting Date for Tax Report | DATS | 8 | 0 | — | MLDDT_BSET |
|  | `KBETR` | Tax Rate | CURR | 23 | 2 | — | KBETR_TAX |
|  | `STBKZ` | Posting indicator | CHAR | 1 | 0 | — | STBKZ_007B |
|  | `LSTML` | Country/Region for Tax Report | CHAR | 3 | 0 | — | LAND1_STML |
|  | `LWSTE` | Tax Amount in Reporting Currency | CURR | 23 | 2 | — | LWSTE_BSET |
|  | `LWBAS` | Tax Base in Reporting Currency | CURR | 23 | 2 | — | LWBAS_BSET |
|  | `TXDAT` | Date for Determining Tax Rates | DATS | 8 | 0 | — | TXDAT |
|  | `BUPLA` | Business Place | CHAR | 4 | 0 | — | BUPLA |
|  | `TXJDP` | Tax Jurisdiction Code - Jurisdiction for Lowest Level Tax | CHAR | 15 | 0 | — | TXJCD_DEEP |
|  | `TXJLV` | Tax jurisdiction code level | CHAR | 1 | 0 | — | TXJCD_LEVEL |
|  | `TAXPS` | Tax document item number | NUMC | 6 | 0 | — | TAX_POSNR |
|  | `TXMOD` | Tax Result Has Been Modified Manually | INT1 | 3 | 0 | — | TAX_MOD |
|  | `_DATAAGING` | Data Filter Value for Data Aging | DATS | 8 | 0 | — | DATA_TEMPERATURE |
|  | `FIWTIN_CHN` | Challan Number | CHAR | 12 | 0 | — | FIWTIN_CHN |
|  | `FIWTIN_CHD` | Challan Date | DATS | 8 | 0 | — | FIWTIN_CHD |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `SKB1` | `HKONT` |
| `T000` | `MANDT` |
| `T001` | `BUKRS` |
| `T007A` | `MWSKZ` |
| `T685` | `KSCHL` |
| `TTXJ` | `TXJCD` |
