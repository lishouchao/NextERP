# CSKA — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table CSKA.

- **字段总数**: 9
- **主键字段**: 3
- **所属模块**: FI/CO 财务会计与管理会计
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `KTOPL` | Chart of Accounts | CHAR | 4 |
| 3 | `KSTAR` | Cost Element | CHAR | 10 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | — | MANDT |
| 🔑 | `KTOPL` | Chart of Accounts | CHAR | 4 | 0 | T004 | KTOPL |
| 🔑 | `KSTAR` | Cost Element | CHAR | 10 | 0 | — | KSTAR |
|  | `ERSDA` | Entered On | DATS | 8 | 0 | — | ERFDT |
|  | `USNAM` | Entered By | CHAR | 12 | 0 | — | ERFNM |
|  | `STEKZ` | Cost Element Is Tax-Relevant | CHAR | 1 | 0 | — | STEUK |
|  | `ZAHKZ` | Cost Element Affecting Payment | CHAR | 1 | 0 | — | KZZAH |
|  | `KSTSN` | Cost Element | CHAR | 10 | 0 | — | KSTSN |
|  | `FUNC_AREA` | Functional Area | CHAR | 16 | 0 | TFKB | FKBER |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T004` | `KTOPL` |
| `TFKB` | `FUNC_AREA` |
