# T5D1B — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T5D1B.

- **字段总数**: 5
- **主键字段**: 4
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `SVSPA` | SI Division | CHAR | 1 |
| 3 | `SONRE` | Special SI rule | CHAR | 2 |
| 4 | `ENDDA` | End Date | DATS | 8 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `SVSPA` | SI Division | CHAR | 1 | 0 | — | SVSPA |
| 🔑 | `SONRE` | Special SI rule | CHAR | 2 | 0 | — | SONSV |
| 🔑 | `ENDDA` | End Date | DATS | 8 | 0 | — | ENDDA |
|  | `BEGDA` | Start Date | DATS | 8 | 0 | — | BEGDA |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
