# CRMC_CHKLST_PF — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table CRMC_CHKLST_PF.

- **字段总数**: 4
- **主键字段**: 2
- **所属模块**: PP 生产计划
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `CLIENT` | Client | CLNT | 3 |
| 2 | `CHKLST_PF_ID` | Checklist Profile | CHAR | 8 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `CLIENT` | Client | CLNT | 3 | 0 | — | MANDT |
| 🔑 | `CHKLST_PF_ID` | Checklist Profile | CHAR | 8 | 0 | — | CRM_CHKLST_PF |
|  | `RULE_MODELER_PF` | Service Manager Profile ID | CHAR | 16 | 0 | CRMC_ER_SM_PROF | CRM_ER_SM_PROFID |
|  | `ENABLE_WRKFLW` | Enable Workflow for Checklist | CHAR | 1 | 0 | — | CRM_CHKLST_ENABLE_WRKFLW |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `CRMC_ER_SM_PROF` | `RULE_MODELER_PF` |
