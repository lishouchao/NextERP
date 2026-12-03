# SKAT — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table SKAT.

- **字段总数**: 8
- **主键字段**: 4
- **所属模块**: FI/CO 财务会计与管理会计
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `SPRAS` | Language Key | LANG | 1 |
| 3 | `KTOPL` | Chart of Accounts | CHAR | 4 |
| 4 | `SAKNR` | G/L Account Number | CHAR | 10 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `SPRAS` | Language Key | LANG | 1 | 0 | T002 | SPRAS |
| 🔑 | `KTOPL` | Chart of Accounts | CHAR | 4 | 0 | T004 | KTOPL |
| 🔑 | `SAKNR` | G/L Account Number | CHAR | 10 | 0 | SKA1 | SAKNR |
|  | `TXT20` | G/L Account Short Text | CHAR | 20 | 0 | — | TXT20_SKAT |
|  | `TXT50` | G/L Account Long Text | CHAR | 50 | 0 | — | TXT50_SKAT |
|  | `MCOD1` | Search Term for Matchcode Search | CHAR | 25 | 0 | — | MCDS1 |
|  | `LAST_CHANGED_TS` | UTC Time Stamp in Short Form (YYYYMMDDhhmmss) | DEC | 15 | 0 | — | TIMESTAMP |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `SKA1` | `SAKNR` |
| `T000` | `MANDT` |
| `T002` | `SPRAS` |
| `T004` | `KTOPL` |
