# CRMS4C_TEAM_RULE — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table CRMS4C_TEAM_RULE.

- **字段总数**: 2
- **主键字段**: 2
- **所属模块**: PP 生产计划
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `CLIENT` | Client | CLNT | 3 |
| 2 | `DET_RULE` | Service Team Determination Rule | CHAR | 10 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `CLIENT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `DET_RULE` | Service Team Determination Rule | CHAR | 10 | 0 | — | CRMS4_SERVICE_TEAM_DET_RULE |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `CLIENT` |
