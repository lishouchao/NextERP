# TKO03 — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table TKO03.

- **字段总数**: 13
- **主键字段**: 3
- **所属模块**: FI/CO 财务会计与管理会计
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `CLIENT` | Client | CLNT | 3 |
| 2 | `ART` | Order Type | CHAR | 4 |
| 3 | `ASTNR` | Order Status | NUMC | 2 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `CLIENT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `ART` | Order Type | CHAR | 4 | 0 | T003O | AUFART |
| 🔑 | `ASTNR` | Order Status | NUMC | 2 | 0 | — | AUFASTNR |
|  | `NSTNR` | Lowest Order Status | NUMC | 2 | 0 | TKO03 | AUFNSTNR |
|  | `HSTNR` | Highest Order Status | NUMC | 2 | 0 | TKO03 | AUFHSTNR |
|  | `DEFST` | Default Status | CHAR | 1 | 0 | — | AUFDEFST |
|  | `PLGKZ` | Identifier for Planning with Line Items | CHAR | 1 | 0 | — | PLGKZ |
|  | `LOEKZ` | Indicator "Setting Delete Flag Is Allowed" | CHAR | 1 | 0 | — | AUFLOEVM |
|  | `VOGRP` | Group of Allowed Transactions | CHAR | 4 | 0 | * | AUFVOSET |
|  | `PHAS0` | Phase "Order Created" | CHAR | 1 | 0 | — | AUFPHAS0 |
|  | `PHAS1` | Phase "Order Released" | CHAR | 1 | 0 | — | AUFPHAS1 |
|  | `PHAS2` | Phase "Order Completed" | CHAR | 1 | 0 | — | AUFPHAS2 |
|  | `PHAS3` | Phase "Order Closed" | CHAR | 1 | 0 | — | AUFPHAS3 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `TKO03` | `NSTNR`, `HSTNR` |
| `T000` | `CLIENT` |
| `T003O` | `ART` |
