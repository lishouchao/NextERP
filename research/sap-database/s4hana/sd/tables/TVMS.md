# TVMS — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table TVMS.

- **字段总数**: 18
- **主键字段**: 2
- **所属模块**: SD 销售与分销
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `VMSTA` | Distribution-chain-specific material status | CHAR | 2 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `VMSTA` | Distribution-chain-specific material status | CHAR | 2 | 0 | — | VMSTA |
|  | `SPVBA` | Blocked for inquiry | CHAR | 1 | 0 | — | SPVBA |
|  | `SPVBB` | Blocked for quotation | CHAR | 1 | 0 | — | SPVBB |
|  | `SPVBC` | Blocked for sales order | CHAR | 1 | 0 | — | SPVBC |
|  | `SPVBD` | Blocked for product proposal | CHAR | 1 | 0 | — | SPVBD |
|  | `SPVBE` | Blocked for scheduling agreement | CHAR | 1 | 0 | — | SPVBE |
|  | `SPVBF` | Blocked for value contract | CHAR | 1 | 0 | — | SPVBF_VMS |
|  | `SPVBG` | Blocked for contract | CHAR | 1 | 0 | — | SPVBG |
|  | `SPVBH` | Blocked for returns | CHAR | 1 | 0 | — | SPVBH |
|  | `SPVBI` | Blocked for free of charge delivery | CHAR | 1 | 0 | — | SPVBI |
|  | `SPVBJ` | Blocked for delivery | CHAR | 1 | 0 | — | SPVBJ |
|  | `SPVBK` | Blocked for credit memo request | CHAR | 1 | 0 | — | SPVBK |
|  | `SPVBL` | Blocked for debit memo request | CHAR | 1 | 0 | — | SPVBL |
|  | `LIFSP` | Schedule Line Blocked for Delivery | CHAR | 2 | 0 | TVLS | LIFSP_EP |
|  | `WAUFT` | Blocked for allocation table | CHAR | 1 | 0 | — | WAUFT |
|  | `WREPL` | Blocked for Replenishment | CHAR | 1 | 0 | — | WREPL |
|  | `WSTOR` | Blocked for store order | CHAR | 1 | 0 | — | WSTOR |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `TVLS` | `LIFSP` |
