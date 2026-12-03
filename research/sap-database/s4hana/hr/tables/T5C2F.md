# T5C2F — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T5C2F.

- **字段总数**: 4
- **主键字段**: 2
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `KANTO` | Tax canton | CHAR | 2 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `KANTO` | Tax canton | CHAR | 2 | 0 | — | P02_CQKAN |
|  | `LAND1` | Country/Region Key | CHAR | 3 | 0 | T005 | LAND1 |
|  | `REGIO` | Region (State, Province, County) | CHAR | 3 | 0 | T005S | REGIO |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T005` | `LAND1` |
| `T005S` | `REGIO` |
