# T8JA — SAP ECC 表结构

- **字段总数**: 10
- **所属模块**: ECC fi-co
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `BILIND` | Payroll Type | JV_BILIND | — | CHAR | 2 | 0 |
| `PRODETAIL` | JV Project Detail | JV_PROJDTL | — | CHAR | 1 | 0 |
| `TAXABLE` | Taxable | JV_TAXABLE | — | CHAR | 1 | 0 |
| `TAXLINE` | Taxline | JV_TAXLINE | — | CHAR | 1 | 0 |
| `CLEARBILID` | JV Clearing Billing Indicator | JV_CLEARBI | T8JA | CHAR | 2 | 0 |
| `REVENUEID` | JV Revenue Indicator | JV_REVENID | — | CHAR | 1 | 0 |
| `CCPAY` | Cash Call Payment Indicator (CC Reclassifiaction) | JV_CCPAY | — | CHAR | 1 | 0 |
| `CNET` | JV Convenience Netting Indicator | JV_CONVNID | — | CHAR | 1 | 0 |
| `EXPENSTYPE` | JV Expense Type | JV_EXPTYPE | — | CHAR | 1 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T8JA` | `CLEARBILID` |
