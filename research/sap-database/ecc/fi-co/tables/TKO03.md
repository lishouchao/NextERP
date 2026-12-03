# TKO03 — SAP ECC 表结构

- **字段总数**: 13
- **所属模块**: ECC fi-co
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `CLIENT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `ART` | Order Type | AUFART | T003O | CHAR | 4 | 0 |
| `ASTNR` | Order status | AUFASTNR | — | NUMC | 2 | 0 |
| `NSTNR` | Lowest order status | AUFNSTNR | TKO03 | NUMC | 2 | 0 |
| `HSTNR` | Highest order status | AUFHSTNR | TKO03 | NUMC | 2 | 0 |
| `DEFST` | Default status | AUFDEFST | — | CHAR | 1 | 0 |
| `PLGKZ` | Identifier for planning with line items | PLGKZ | — | CHAR | 1 | 0 |
| `LOEKZ` | Indicator "Setting delete flag is allowed" | AUFLOEVM | — | CHAR | 1 | 0 |
| `VOGRP` | Group of allowed transactions | AUFVOSET | — | CHAR | 4 | 0 |
| `PHAS0` | Phase "Order created" | AUFPHAS0 | — | CHAR | 1 | 0 |
| `PHAS1` | Phase "Order released" | AUFPHAS1 | — | CHAR | 1 | 0 |
| `PHAS2` | Phase "order completed" | AUFPHAS2 | — | CHAR | 1 | 0 |
| `PHAS3` | Phase "order closed" | AUFPHAS3 | — | CHAR | 1 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `TKO03` | `NSTNR`, `HSTNR` |
| `T000` | `CLIENT` |
| `T003O` | `ART` |
