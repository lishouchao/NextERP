# BSET — SAP ECC 表结构

- **字段总数**: 38
- **所属模块**: ECC fi-co
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `BUKRS` | Company Code | BUKRS | T001 | CHAR | 4 | 0 |
| `BELNR` | Accounting Document Number | BELNR_D | — | CHAR | 10 | 0 |
| `GJAHR` | Fiscal Year | GJAHR | — | NUMC | 4 | 0 |
| `BUZEI` | Number of Line Item Within Accounting Document | BUZEI | — | NUMC | 3 | 0 |
| `MWSKZ` | Tax on sales/purchases code | MWSKZ | T007A | CHAR | 2 | 0 |
| `HKONT` | General Ledger Account | HKONT | SKB1 | CHAR | 10 | 0 |
| `TXGRP` | Group Indicator for Tax Line Items | TXGRP | — | NUMC | 3 | 0 |
| `SHKZG` | Debit/Credit Indicator | SHKZG | — | CHAR | 1 | 0 |
| `HWBAS` | Tax Base Amount in Local Currency | HWBAS_BSES | — | CURR | 15 | 2 |
| `FWBAS` | Tax base amount in document currency | FWBAS_BSES | — | CURR | 15 | 2 |
| `HWSTE` | Tax Amount in Local Currency | HWSTE | — | CURR | 13 | 2 |
| `FWSTE` | Tax Amount in Document Currency | FWSTE | — | CURR | 13 | 2 |
| `KTOSL` | Transaction Key | KTOSL | — | CHAR | 3 | 0 |
| `KNUMH` | Condition record number | KNUMH | — | CHAR | 10 | 0 |
| `STCEG` | VAT Registration Number | STCEG | — | CHAR | 20 | 0 |
| `EGBLD` | Country of Destination for Delivery of Goods | EGBLD | — | CHAR | 3 | 0 |
| `EGLLD` | Supplying Country for Delivery of Goods | EGLLD | — | CHAR | 3 | 0 |
| `TXJCD` | Tax Jurisdiction | TXJCD | TTXJ | CHAR | 15 | 0 |
| `H2STE` | Tax Amount in Local Currency 2 | H2STE | — | CURR | 13 | 2 |
| `H3STE` | Tax Amount in Local Currency 3 | H3STE | — | CURR | 13 | 2 |
| `H2BAS` | Tax Base Amount in Local Currency 2 | H2BAS_BSES | — | CURR | 15 | 2 |
| `H3BAS` | Tax Base Amount in Local Currency 3 | H3BAS_BSES | — | CURR | 15 | 2 |
| `KSCHL` | Condition Type | KSCHL | T685 | CHAR | 4 | 0 |
| `STMDT` | Date on Which the Tax Return Was Made | STMDT_BSET | — | DATS | 8 | 0 |
| `STMTI` | Time of Program Run for the Tax Return | STMTI_BSET | — | CHAR | 6 | 0 |
| `MLDDT` | Reporting Date for Tax Report | MLDDT_BSET | — | DATS | 8 | 0 |
| `KBETR` | Tax Rate | KBETR_TAX | — | CURR | 11 | 2 |
| `STBKZ` | Posting indicator | STBKZ_007B | — | CHAR | 1 | 0 |
| `LSTML` | Country for Tax Return | LAND1_STML | — | CHAR | 3 | 0 |
| `LWSTE` | Tax Amount in Country Currency | LWSTE_BSET | — | CURR | 13 | 2 |
| `LWBAS` | Tax Base in Country Currency | LWBAS_BSET | — | CURR | 15 | 2 |
| `TXDAT` | Date for defining tax rates | TXDAT | — | DATS | 8 | 0 |
| `BUPLA` | Business Place | BUPLA | — | CHAR | 4 | 0 |
| `TXJDP` | Tax Jurisdiction Code - Jurisdiction for Lowest Level Tax | TXJCD_DEEP | — | CHAR | 15 | 0 |
| `TXJLV` | Tax jurisdiction code level | TXJCD_LEVEL | — | CHAR | 1 | 0 |
| `TAXPS` | Tax document item number | TAX_POSNR | — | NUMC | 6 | 0 |
| `TXMOD` | Tax Result Has Been Modified Manually | TAX_MOD | — | INT1 | 3 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `SKB1` | `HKONT` |
| `T000` | `MANDT` |
| `T001` | `BUKRS` |
| `T007A` | `MWSKZ` |
| `T685` | `KSCHL` |
| `TTXJ` | `TXJCD` |
