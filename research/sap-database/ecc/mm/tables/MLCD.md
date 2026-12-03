# MLCD — SAP ECC 表结构

- **字段总数**: 19
- **所属模块**: ECC mm
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | — | CLNT | 3 | 0 |
| `KALNR` | Cost Estimate Number for Cost Est. w/o Qty Structure | CK_KALNR | — | NUMC | 12 | 0 |
| `BDATJ` | Posting Date YYYY | BDATJ | — | NUMC | 4 | 0 |
| `POPER` | Posting period | POPER | — | NUMC | 3 | 0 |
| `UNTPER` | Value Structure Type | CK_UNTPER | — | NUMC | 3 | 0 |
| `CATEG` | Category in Material Ledger Data Display | CKML_CATEG | — | CHAR | 2 | 0 |
| `PTYP` | Process category for procurement alt. or consuption alt. | CK_PTYP_BVALT | — | CHAR | 4 | 0 |
| `BVALT` | Procurement alternative/process | CKML_ALPROCNR | — | NUMC | 12 | 0 |
| `CURTP` | Currency Type and Valuation View | CURTP | — | CHAR | 2 | 0 |
| `LBKUM` | Total valuated stock | CK_LBKUM | — | QUAN | 15 | 3 |
| `MEINS` | Unit of Measure for Material Valuation | CKML_MEINS | — | UNIT | 3 | 0 |
| `SALK3` | Value of total valuated stock | CK_SALK3_1 | — | CURR | 15 | 2 |
| `ESTPRD` | Single-Level Price Differences | CKML_ESTPRD | — | CURR | 15 | 2 |
| `ESTKDM` | Single-Level Exchange Rate Differences | CKML_ESTKDM | — | CURR | 15 | 2 |
| `MSTPRD` | Multilevel Price Differences | CKML_MSTPRD | — | CURR | 15 | 2 |
| `MSTKDM` | Multilevel Exchange Rate Differences | CKML_MSTKDM | — | CURR | 15 | 2 |
| `WAERS` | Currency Key | WAERS | — | CUKY | 5 | 0 |
| `TPPRD` | Price Differences from Transfer Prices | CKML_TPPRD | — | CURR | 15 | 2 |
| `ESTKDM_ST` | Exchange Rate Differences Not Relevant to Inventory | CKML_ESTKDM_ST | — | CURR | 15 | 2 |
