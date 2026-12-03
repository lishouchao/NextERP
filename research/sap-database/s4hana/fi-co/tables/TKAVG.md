# TKAVG — SAP S/4HANA 表结构

> SAP table TKAVG has 4 primary key fields: MANDT,OBJID,GRUPPE,ACTIVITY.

- **字段总数**: 4
- **主键字段**: 4
- **所属模块**: FI/CO 财务会计与管理会计
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `OBJID` | Object ID | CHAR | 1 |
| 3 | `GRUPPE` | Group of Allowed Transactions | CHAR | 4 |
| 4 | `ACTIVITY` | FI-SL Business Transaction | CHAR | 4 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | * | MANDT |
| 🔑 | `OBJID` | Object ID | CHAR | 1 | 0 | — | CCOBJID |
| 🔑 | `GRUPPE` | Group of Allowed Transactions | CHAR | 4 | 0 | — | AUFVOSET |
| 🔑 | `ACTIVITY` | FI-SL Business Transaction | CHAR | 4 | 0 | * | ACTI1 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
