# T5D7E — SAP S/4HANA 表结构

> SAP table T5D7E has 5 primary key fields: MANDT,DAKAT,DART,UDART,ENDDA.

- **字段总数**: 6
- **主键字段**: 5
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `DAKAT` | Catalog of Service Types | CHAR | 2 |
| 3 | `DART` | Service Type (Public Service Germany) | CHAR | 2 |
| 4 | `UDART` | Service Category (Public Service Germany) | CHAR | 2 |
| 5 | `ENDDA` | End Date | DATS | 8 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `DAKAT` | Catalog of Service Types | CHAR | 2 | 0 | T5D7A | DAKAT |
| 🔑 | `DART` | Service Type (Public Service Germany) | CHAR | 2 | 0 | T5D7C | DART |
| 🔑 | `UDART` | Service Category (Public Service Germany) | CHAR | 2 | 0 | — | UDART |
| 🔑 | `ENDDA` | End Date | DATS | 8 | 0 | — | ENDDA |
|  | `BEGDA` | Start Date | DATS | 8 | 0 | — | BEGDA |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T5D7A` | `DAKAT` |
| `T5D7C` | `DART` |
