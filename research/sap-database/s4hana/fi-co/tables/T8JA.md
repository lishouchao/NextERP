# T8JA — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T8JA.

- **字段总数**: 10
- **主键字段**: 2
- **所属模块**: FI/CO 财务会计与管理会计
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `BILIND` | Billing Indicator | CHAR | 2 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `BILIND` | Billing Indicator | CHAR | 2 | 0 | — | JV_BILIND |
|  | `PRODETAIL` | JV Project Detail | CHAR | 1 | 0 | — | JV_PROJDTL |
|  | `TAXABLE` | Taxable | CHAR | 1 | 0 | — | JV_TAXABLE |
|  | `TAXLINE` | Taxline | CHAR | 1 | 0 | — | JV_TAXLINE |
|  | `CLEARBILID` | JV Clearing Billing Indicator | CHAR | 2 | 0 | T8JA | JV_CLEARBI |
|  | `REVENUEID` | JV Revenue Indicator | CHAR | 1 | 0 | — | JV_REVENID |
|  | `CCPAY` | Cash Call Payment Indicator (CC Reclassifiaction) | CHAR | 1 | 0 | — | JV_CCPAY |
|  | `CNET` | JV Convenience Netting Indicator | CHAR | 1 | 0 | — | JV_CONVNID |
|  | `EXPENSTYPE` | JV Expense Type | CHAR | 1 | 0 | — | JV_EXPTYPE |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T8JA` | `CLEARBILID` |
