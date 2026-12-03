# COTPLCLASS — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table COTPLCLASS.

- **字段总数**: 4
- **主键字段**: 1
- **所属模块**: FI/CO 财务会计与管理会计
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `CLASS` | Template Environment | CHAR | 3 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `CLASS` | Template Environment | CHAR | 3 | 0 | — | COTPL_CLASS |
|  | `MAIN_CLASS` | General Flag | CHAR | 1 | 0 | — | FLAG |
|  | `APPLICATION` | Template Applications | CHAR | 3 | 0 | COTPLAPPL | COTPL_APPL |
|  | `DEFAULT_LINE` | Template Row Types | CHAR | 1 | 0 | COTPLLINETYPE | COTPL_LINETYPE |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `COTPLAPPL` | `APPLICATION` |
| `COTPLLINETYPE` | `DEFAULT_LINE` |
