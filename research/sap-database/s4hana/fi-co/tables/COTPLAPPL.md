# COTPLAPPL — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table COTPLAPPL.

- **字段总数**: 5
- **主键字段**: 1
- **所属模块**: FI/CO 财务会计与管理会计
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `APPLICATION` | Template Applications | CHAR | 3 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `APPLICATION` | Template Applications | CHAR | 3 | 0 | — | COTPL_APPL |
|  | `SOURCE_REP` | Template: Name of Reference Report | CHAR | 40 | 0 | * | ABC_S_REP |
|  | `COLDEF_REP` | Template: Name of Include for Column Definition | CHAR | 40 | 0 | * | COLDEF_REP |
|  | `POSCALL_REP` | Template: Name of Include for Executing Row Type | CHAR | 40 | 0 | * | POSCALL_REF |
|  | `CONST_REP` | Template: Name of Constants Include | CHAR | 40 | 0 | — | CONST_REP |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
