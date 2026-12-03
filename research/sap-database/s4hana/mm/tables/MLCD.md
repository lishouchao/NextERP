# MLCD — SAP S/4HANA 表结构

> SAP table MLCD has 9 primary key fields: MANDT,KALNR,BDATJ,POPER,UNTPER,CATEG,PTYP,BVALT,CURTP.

- **字段总数**: 19
- **主键字段**: 9
- **所属模块**: MM 物料管理
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `KALNR` | Cost Estimate Number for Cost Est. w/o Qty Structure | NUMC | 12 |
| 3 | `BDATJ` | Posting Date YYYY | NUMC | 4 |
| 4 | `POPER` | Posting period | NUMC | 3 |
| 5 | `UNTPER` | Value Structure Type | NUMC | 3 |
| 6 | `CATEG` | Category in Material Ledger Data Display | CHAR | 2 |
| 7 | `PTYP` | Process Category for Procurement Alt. or Consuption Alt. | CHAR | 4 |
| 8 | `BVALT` | Procurement Alternative/Process | NUMC | 12 |
| 9 | `CURTP` | Currency type and valuation view | CHAR | 2 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | * | MANDT |
| 🔑 | `KALNR` | Cost Estimate Number for Cost Est. w/o Qty Structure | NUMC | 12 | 0 | * | CK_KALNR |
| 🔑 | `BDATJ` | Posting Date YYYY | NUMC | 4 | 0 | — | BDATJ |
| 🔑 | `POPER` | Posting period | NUMC | 3 | 0 | — | POPER |
| 🔑 | `UNTPER` | Value Structure Type | NUMC | 3 | 0 | — | CK_UNTPER |
| 🔑 | `CATEG` | Category in Material Ledger Data Display | CHAR | 2 | 0 | — | CKML_CATEG |
| 🔑 | `PTYP` | Process Category for Procurement Alt. or Consuption Alt. | CHAR | 4 | 0 | * | CK_PTYP_BVALT |
| 🔑 | `BVALT` | Procurement Alternative/Process | NUMC | 12 | 0 | * | CKML_ALPROCNR |
| 🔑 | `CURTP` | Currency type and valuation view | CHAR | 2 | 0 | — | CURTP |
|  | `LBKUM` | Total Valuated Stock | QUAN | 15 | 3 | — | CK_LBKUM |
|  | `MEINS` | Unit of Measure for Material Valuation | UNIT | 3 | 0 | — | CKML_MEINS |
|  | `SALK3` | Value of Total Valuated Inventory | CURR | 15 | 2 | — | CK_SALK3_1 |
|  | `ESTPRD` | Single-Level Price Differences | CURR | 15 | 2 | — | CKML_ESTPRD |
|  | `ESTKDM` | Single-Level Exchange Rate Differences | CURR | 15 | 2 | — | CKML_ESTKDM |
|  | `MSTPRD` | Multilevel Price Differences | CURR | 15 | 2 | — | CKML_MSTPRD |
|  | `MSTKDM` | Multilevel Exchange Rate Differences | CURR | 15 | 2 | — | CKML_MSTKDM |
|  | `WAERS` | Currency Key | CUKY | 5 | 0 | — | WAERS |
|  | `TPPRD` | Price Differences from Transfer Prices | CURR | 15 | 2 | — | CKML_TPPRD |
|  | `ESTKDM_ST` | Exchange Rate Differences Not Relevant to Inventory | CURR | 15 | 2 | — | CKML_ESTKDM_ST |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
