# TCURT — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table TCURT.

- **字段总数**: 5
- **主键字段**: 3
- **所属模块**: 通用/基础数据
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `SPRAS` | Language Key | LANG | 1 |
| 3 | `WAERS` | Currency Key | CUKY | 5 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `SPRAS` | Language Key | LANG | 1 | 0 | T002 | SPRAS |
| 🔑 | `WAERS` | Currency Key | CUKY | 5 | 0 | TCURC | WAERS_CURC |
|  | `LTEXT` | Long Text | CHAR | 40 | 0 | — | LTEXT |
|  | `KTEXT` | Short text | CHAR | 15 | 0 | — | KTEXT_CURT |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T002` | `SPRAS` |
| `TCURC` | `WAERS` |
