# T5N2C — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T5N2C.

- **字段总数**: 4
- **主键字段**: 3
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `SPRSL` | Language Key | LANG | 1 |
| 3 | `BGLST` | Marital Status According to Indiv. Employment Tax Statement | NUMC | 1 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `SPRSL` | Language Key | LANG | 1 | 0 | T002 | SPRAS |
| 🔑 | `BGLST` | Marital Status According to Indiv. Employment Tax Statement | NUMC | 1 | 0 | — | BGLST |
|  | `BTEXT` | Marital Status Text | CHAR | 11 | 0 | — | FSTXT |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T002` | `SPRSL` |
