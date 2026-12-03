# T5N9D — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T5N9D.

- **字段总数**: 3
- **主键字段**: 3
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `SOORT` | Type of Authority | CHAR | 2 |
| 3 | `CDMDG` | Notification code | CHAR | 2 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `SOORT` | Type of Authority | CHAR | 2 | 0 | T5N9C | P05_SOORT |
| 🔑 | `CDMDG` | Notification code | CHAR | 2 | 0 | — | P05_CDMDG |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T5N9C` | `SOORT` |
