# TVAU — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table TVAU.

- **字段总数**: 4
- **主键字段**: 2
- **所属模块**: SD 销售与分销
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `AUGRU` | Order Reason (Reason for the Business Transaction) | CHAR | 3 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | — | MANDT |
| 🔑 | `AUGRU` | Order Reason (Reason for the Business Transaction) | CHAR | 3 | 0 | — | AUGRU |
|  | `VAUNA` | Use of Order Reason for Retroactive Billing | CHAR | 1 | 0 | — | VAUNA |
|  | `VAUGV` | Value Item for Self-Billing | CHAR | 1 | 0 | — | VAUGV |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
