# COTPLLINETYPE — SAP ECC 表结构

- **字段总数**: 14
- **所属模块**: ECC fi-co
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `LINETYPE` | Template Row Types | COTPL_LINETYPE | — | CHAR | 1 | 0 |
| `OBJ_DATATYPE` | Name of Dictionary Type | TYPENAME | — | CHAR | 30 | 0 |
| `OBJ_CONV` | Conversion Routine | CONVEXIT | — | CHAR | 5 | 0 |
| `OBJ_F4HELP` | Name of Function Module | RS38L_FNAM | — | CHAR | 30 | 0 |
| `OBJ_SELECT` | Name of Function Module | RS38L_FNAM | — | CHAR | 30 | 0 |
| `OBJ_GET_DETAIL` | Name of Function Module | RS38L_FNAM | — | CHAR | 30 | 0 |
| `OBJ_SEL_STRUC` | Table Name | TABNAME | — | CHAR | 30 | 0 |
| `OBJ_SUBENV` | Template Subenvironment | COTPL_SCLASS | — | CHAR | 3 | 0 |
| `OBJ_FORMULA` | Name of Function Module | RS38L_FNAM | — | CHAR | 30 | 0 |
| `TEMP_USE` | General Flag | FLAG | — | CHAR | 1 | 0 |
| `FUNC_USE` | General Flag | FLAG | — | CHAR | 1 | 0 |
| `F4_ONLY` | General Flag | FLAG | — | CHAR | 1 | 0 |
| `USE_SUB_ENV` | CO-OM-ABC: Item Validity Area | ABC_SUBENV | — | CHAR | 5 | 0 |
| `USE_ORG_OBJ` | Object Row Type | OBJ_LINETYPE | COTPLLINETYPE | CHAR | 1 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `COTPLLINETYPE` | `USE_ORG_OBJ` |
