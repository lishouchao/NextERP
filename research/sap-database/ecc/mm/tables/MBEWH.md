# MBEWH — SAP ECC 表结构

- **字段总数**: 15
- **所属模块**: ECC mm
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | — | CLNT | 3 | 0 |
| `MATNR` | Material Number | MATNR | — | CHAR | 18 | 0 |
| `BWKEY` | Valuation Area | BWKEY | T001K | CHAR | 4 | 0 |
| `BWTAR` | Valuation Type | BWTAR_D | — | CHAR | 10 | 0 |
| `LFGJA` | Fiscal Year of Current Period | LFGJA | — | NUMC | 4 | 0 |
| `LFMON` | Current period (posting period) | LFMON | — | NUMC | 2 | 0 |
| `LBKUM` | Total Valuated Stock | LBKUM | — | QUAN | 13 | 3 |
| `SALK3` | Value of Total Valuated Stock | SALK3 | — | CURR | 13 | 2 |
| `VPRSV` | Price control indicator | VPRSV | — | CHAR | 1 | 0 |
| `VERPR` | Moving Average Price/Periodic Unit Price | VERPR | — | CURR | 11 | 2 |
| `STPRS` | Standard price | STPRS | — | CURR | 11 | 2 |
| `PEINH` | Price Unit | PEINH | — | DEC | 5 | 0 |
| `BKLAS` | Valuation Class | BKLAS | — | CHAR | 4 | 0 |
| `SALKV` | Value based on moving average price (only with price ctrl S) | SALKV | — | CURR | 13 | 2 |
| `VKSAL` | Value of Total Valuated Stock at Sales Price | VKSAL | — | CURR | 13 | 2 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T001K` | `BWKEY` |
