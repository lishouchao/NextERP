# CRMC_AUTH_DOM — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table CRMC_AUTH_DOM.

- **字段总数**: 3
- **主键字段**: 2
- **所属模块**: PP 生产计划
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `CLIENT` | Client | CLNT | 3 |
| 2 | `AUTH_DOM` | Authorization Domain | CHAR | 16 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `CLIENT` | Client | CLNT | 3 | 0 | — | MANDT |
| 🔑 | `AUTH_DOM` | Authorization Domain | CHAR | 16 | 0 | — | CRM_AUTH_DOM |
|  | `AUTH_HANDLER_CLS` | Service Authorization Handler Class | CHAR | 30 | 0 | — | CRM_AUTH_HANDLER_CLASS |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
