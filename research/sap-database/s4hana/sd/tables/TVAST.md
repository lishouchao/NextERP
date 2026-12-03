# TVAST — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table TVAST.

- **字段总数**: 4
- **主键字段**: 3
- **所属模块**: SD 销售与分销
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `SPRAS` | Language Key | LANG | 1 |
| 3 | `AUFSP` | Indicator for Order Block | CHAR | 2 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `SPRAS` | Language Key | LANG | 1 | 0 | T002 | SPRAS |
| 🔑 | `AUFSP` | Indicator for Order Block | CHAR | 2 | 0 | — | AUFSP |
|  | `VTEXT` | Description | CHAR | 20 | 0 | — | VTEXT |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T002` | `SPRAS` |
