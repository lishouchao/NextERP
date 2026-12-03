# T8J6C — SAP S/4HANA 表结构

> SAP table T8J6C has 4 primary key fields: MANDT,BUKRS,CLASS,SUBCLASS.

- **字段总数**: 4
- **主键字段**: 4
- **所属模块**: FI/CO 财务会计与管理会计
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `BUKRS` | Company Code | CHAR | 4 |
| 3 | `CLASS` | JIB/JIBE Class | CHAR | 3 |
| 4 | `SUBCLASS` | JIB/JIBE Subclass A | CHAR | 5 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `BUKRS` | Company Code | CHAR | 4 | 0 | T001 | BUKRS |
| 🔑 | `CLASS` | JIB/JIBE Class | CHAR | 3 | 0 | T8J6A | JV_JIBCL |
| 🔑 | `SUBCLASS` | JIB/JIBE Subclass A | CHAR | 5 | 0 | — | JV_JIBSA |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T001` | `BUKRS` |
| `T8J6A` | `CLASS` |
