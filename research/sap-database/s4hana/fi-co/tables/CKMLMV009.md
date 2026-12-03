# CKMLMV009 — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table CKMLMV009.

- **字段总数**: 6
- **主键字段**: 1
- **所属模块**: FI/CO 财务会计与管理会计
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `PTYP` | Process Category (Procurement/Consumption) | CHAR | 4 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `PTYP` | Process Category (Procurement/Consumption) | CHAR | 4 | 0 | — | CKML_PROZESS_TYP |
|  | `FLG_ZUGANG` | Receipts | CHAR | 1 | 0 | — | CKML_FLG_ZUGANG |
|  | `FLG_MSTUF` | Multi-Level Process | CHAR | 1 | 0 | — | CKML_FLG_MSTUF |
|  | `FLG_DEFVER` | Default Procurement / Usage | CHAR | 1 | 0 | — | CKML_FLG_DEFVERS |
|  | `FLG_MASK` | Masking | CHAR | 1 | 0 | — | CKML_FLG_MASK |
|  | `PTYP_PAR` | Partner - Process Category | CHAR | 4 | 0 | CKMLMV009 | CKML_PAR_PROZESS_TYP |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `CKMLMV009` | `PTYP_PAR` |
