# COTPLLINETYPE — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table COTPLLINETYPE.

- **字段总数**: 14
- **主键字段**: 1
- **所属模块**: FI/CO 财务会计与管理会计
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `LINETYPE` | Template Row Types | CHAR | 1 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `LINETYPE` | Template Row Types | CHAR | 1 | 0 | — | COTPL_LINETYPE |
|  | `OBJ_DATATYPE` | Name of Dictionary Type | CHAR | 30 | 0 | — | TYPENAME |
|  | `OBJ_CONV` | Conversion Routine | CHAR | 5 | 0 | — | CONVEXIT |
|  | `OBJ_F4HELP` | Name of Function Module | CHAR | 30 | 0 | * | RS38L_FNAM |
|  | `OBJ_SELECT` | Name of Function Module | CHAR | 30 | 0 | * | RS38L_FNAM |
|  | `OBJ_GET_DETAIL` | Name of Function Module | CHAR | 30 | 0 | * | RS38L_FNAM |
|  | `OBJ_SEL_STRUC` | Table Name | CHAR | 30 | 0 | * | TABNAME |
|  | `OBJ_SUBENV` | Template Subenvironment | CHAR | 3 | 0 | * | COTPL_SCLASS |
|  | `OBJ_FORMULA` | Name of Function Module | CHAR | 30 | 0 | * | RS38L_FNAM |
|  | `TEMP_USE` | General Flag | CHAR | 1 | 0 | — | FLAG |
|  | `FUNC_USE` | General Flag | CHAR | 1 | 0 | — | FLAG |
|  | `F4_ONLY` | General Flag | CHAR | 1 | 0 | — | FLAG |
|  | `USE_SUB_ENV` | CO-OM-ABC: Item Validity Area | CHAR | 5 | 0 | — | ABC_SUBENV |
|  | `USE_ORG_OBJ` | Object Row Type | CHAR | 1 | 0 | COTPLLINETYPE | OBJ_LINETYPE |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `COTPLLINETYPE` | `USE_ORG_OBJ` |
