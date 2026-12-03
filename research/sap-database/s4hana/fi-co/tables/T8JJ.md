# T8JJ — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T8JJ.

- **字段总数**: 8
- **主键字段**: 3
- **所属模块**: FI/CO 财务会计与管理会计
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `BUKRS` | Company Code | CHAR | 4 |
| 3 | `RECID` | Recovery Indicator | CHAR | 2 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `BUKRS` | Company Code | CHAR | 4 | 0 | T001 | BUKRS |
| 🔑 | `RECID` | Recovery Indicator | CHAR | 2 | 0 | — | JV_RECIND |
|  | `XRECR` | Indicator: recovery indicator is billable | CHAR | 1 | 0 | — | JV_RECOVER |
|  | `XINTN` | Not Used at this Time. | CHAR | 1 | 0 | — | JV_INTERN |
|  | `MAPRECID` | Suspense Recovery Indicator | CHAR | 2 | 0 | T8JJ | JV_MAPRI |
|  | `XCPAY` | Indicator: pay from corporate funding group | CHAR | 1 | 0 | — | JV_CORPPAY |
|  | `BILLB` | RI relevant for billing | CHAR | 1 | 0 | — | JV_BILLB |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T001` | `BUKRS` |
| `T8JJ` | `MAPRECID` |
