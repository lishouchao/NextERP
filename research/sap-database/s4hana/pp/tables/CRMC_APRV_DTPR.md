# CRMC_APRV_DTPR — SAP S/4HANA 表结构

> SAP table CRMC_APRV_DTPR has 3 primary key fields: CLIENT,APRV_DET_PROC_ID,APRV_PROC_DET_CH.

- **字段总数**: 5
- **主键字段**: 3
- **所属模块**: PP 生产计划
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `CLIENT` | Client | CLNT | 3 |
| 2 | `APRV_DET_PROC_ID` | Approval Determination Procedure ID | CHAR | 8 |
| 3 | `APRV_PROC_DET_CH` | Approval Procedure Determination Choice | CHAR | 1 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `CLIENT` | Client | CLNT | 3 | 0 | — | MANDT |
| 🔑 | `APRV_DET_PROC_ID` | Approval Determination Procedure ID | CHAR | 8 | 0 | — | CRMT_APRV_DET_PROC |
| 🔑 | `APRV_PROC_DET_CH` | Approval Procedure Determination Choice | CHAR | 1 | 0 | — | CRMT_APRV_PROC_DET_CHOICE |
|  | `PRIORITY` | Approval Procedure Determination Priority | INT1 | 3 | 0 | — | CRMT_APRV_PROC_DET_PRIORITY |
|  | `RULE_MODELER_PF` | Service Manager Profile ID | CHAR | 16 | 0 | CRMC_ER_SM_PROF | CRM_ER_SM_PROFID |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `CRMC_ER_SM_PROF` | `RULE_MODELER_PF` |
