# CRMS4C_TEAM_PROF — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table CRMS4C_TEAM_PROF.

- **字段总数**: 4
- **主键字段**: 2
- **所属模块**: PP 生产计划
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `CLIENT` | Client | CLNT | 3 |
| 2 | `PROFILE` | Service Team Profile | CHAR | 12 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `CLIENT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `PROFILE` | Service Team Profile | CHAR | 12 | 0 | — | CRMS4_SERVICE_TEAM_PROFILID |
|  | `AUTO_RE_DET` | Auto Redetermination | CHAR | 1 | 0 | — | CRMS4_AUTO_REDETERMINATION |
|  | `DET_RULE` | Service Team Determination Rule | CHAR | 10 | 0 | CRMS4C_TEAM_RULE | CRMS4_SERVICE_TEAM_DET_RULE |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `CRMS4C_TEAM_RULE` | `DET_RULE` |
| `T000` | `CLIENT` |
