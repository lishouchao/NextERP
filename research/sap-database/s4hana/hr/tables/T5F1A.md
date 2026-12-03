# T5F1A — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T5F1A.

- **字段总数**: 6
- **主键字段**: 2
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `ORGAN` | SI contribution funds | CHAR | 4 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `ORGAN` | SI contribution funds | CHAR | 4 | 0 | — | ORGA1 |
|  | `OTEXT` | Insurance Organizations | CHAR | 10 | 0 | — | ORTEX |
|  | `OLTEX` | Insurance organization text | CHAR | 25 | 0 | — | OLTEX |
|  | `CATEG` | Insur. org. category | CHAR | 3 | 0 | — | P06_CATCC |
|  | `ORG_CODE` | Official agency code | CHAR | 9 | 0 | T5F1AF | P06_ORG_CD |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T5F1AF` | `ORG_CODE` |
