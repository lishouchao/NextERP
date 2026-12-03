# FINSTS_SLALITTY — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table FINSTS_SLALITTY.

- **字段总数**: 2
- **主键字段**: 1
- **所属模块**: FI/CO 财务会计与管理会计
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `SLALITTYPE` | Subledger-Specific Line Item Type | NUMC | 5 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `SLALITTYPE` | Subledger-Specific Line Item Type | NUMC | 5 | 0 | — | SLALITTYPE |
|  | `APPL_COMPONENT` | Application component ID | CHAR | 24 | 0 | — | UFPS_POSID |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
