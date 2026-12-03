# UKM_ITEM — SAP S/4HANA 表结构

> SAP table UKM_ITEM has 4 primary key fields: CLIENT,PARTNER,CREDIT_SGMNT,IGUID.

- **字段总数**: 18
- **主键字段**: 4
- **所属模块**: FI/CO 财务会计与管理会计
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `CLIENT` | Client | CLNT | 3 |
| 2 | `PARTNER` | Business Partner Number | CHAR | 10 |
| 3 | `CREDIT_SGMNT` | Credit Segment | CHAR | 10 |
| 4 | `IGUID` | ID of Line Item | CHAR | 32 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `CLIENT` | Client | CLNT | 3 | 0 | — | MANDT |
| 🔑 | `PARTNER` | Business Partner Number | CHAR | 10 | 0 | — | BU_PARTNER |
| 🔑 | `CREDIT_SGMNT` | Credit Segment | CHAR | 10 | 0 | UKMCRED_SGM0C | UKM_CREDIT_SGMNT |
| 🔑 | `IGUID` | ID of Line Item | CHAR | 32 | 0 | — | UKM_ITEM_GUID |
|  | `TMSTMP` | UTC Time Stamp in Short Form (YYYYMMDDhhmmss) | DEC | 15 | 0 | — | TIMESTAMP |
|  | `COMM_TYP` | Credit Exposure Category | CHAR | 3 | 0 | * | UKM_COMM_TYP |
|  | `SUM_TYP` | Type of Totaling | CHAR | 1 | 0 | — | UKM_SUM_TYP |
|  | `AMOUNT` | Commitment in Reporting Currency | CURR | 15 | 2 | — | UKM_COMM_ACTUAL_ITEM |
|  | `AMOUNT_SEC` | Hedged Liability (Message Currency) | CURR | 15 | 2 | — | UKM_COMM_SECURED |
|  | `CURRENCY` | Currency Key | CUKY | 5 | 0 | * | WAERS |
|  | `PMTYP` | Partner Message Category | CHAR | 1 | 0 | — | UKM_PARTNER_MSG_TYPE |
|  | `PMKEY` | Partner Message ID | CHAR | 32 | 0 | — | UKM_PARTNER_MSG_KEY |
|  | `PGUID` | ID of Preceding Document | CHAR | 32 | 0 | — | UKM_PREDEC_GUID |
|  | `SGUID` | ID of Succeeding Document | CHAR | 32 | 0 | — | UKM_SUCCEED_GUID |
|  | `STATUS` | Object status | CHAR | 5 | 0 | — | J_STATUS |
|  | `MSG_PARTNER` | Original Business Partner from XI Message | CHAR | 10 | 0 | * | UKM_MSG_PARTNER |
|  | `MSG_SGMNT` | Original Credit Segment | CHAR | 10 | 0 | * | UKM_MSG_SGMNT |
|  | `LOG_HNDL` | Application Log: Log Handle | CHAR | 22 | 0 | — | BALLOGHNDL |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `UKMCRED_SGM0C` | `CREDIT_SGMNT` |
