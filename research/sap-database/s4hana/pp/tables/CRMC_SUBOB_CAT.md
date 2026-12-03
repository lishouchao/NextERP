# CRMC_SUBOB_CAT — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table CRMC_SUBOB_CAT.

- **字段总数**: 2
- **主键字段**: 1
- **所属模块**: PP 生产计划
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `SUBOBJ_CATEGORY` | Business Transaction Category | CHAR | 10 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `SUBOBJ_CATEGORY` | Business Transaction Category | CHAR | 10 | 0 | — | CRMT_SUBOBJECT_CATEGORY |
|  | `APPLICATION` | Assigned Application of Business Transaction Category | CHAR | 4 | 0 | — | CRMT_APPLICATION |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
