# CRMC_ISX_BCDETR — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table CRMC_ISX_BCDETR.

- **字段总数**: 5
- **主键字段**: 2
- **所属模块**: PP 生产计划
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `CLIENT` | Client | CLNT | 3 |
| 2 | `RULE_ID` | Billing Cycle Determination Rule ID | CHAR | 4 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `CLIENT` | Client | CLNT | 3 | 0 | — | MANDT |
| 🔑 | `RULE_ID` | Billing Cycle Determination Rule ID | CHAR | 4 | 0 | — | CRM_ISX_CYCLE_RULE |
|  | `IS_DEFAULT` | Default Billing Cycle Determination Rule | CHAR | 1 | 0 | — | CRMT_ISX_DEFAULT_RULE |
|  | `RULE_CYCLE` | Billing Cycle | CHAR | 4 | 0 | TFK2607 | CYCLE_KK |
|  | `RULE_DET_CLASS` | Implementation Class for Billing Cycle Determination | CHAR | 30 | 0 | — | CRMT_ISX_RULE_DET_CLASS |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `TFK2607` | `RULE_CYCLE` |
