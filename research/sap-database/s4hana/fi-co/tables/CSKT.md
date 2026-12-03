# CSKT — SAP S/4HANA 表结构

> SAP table CSKT has 5 primary key fields: MANDT,SPRAS,KOKRS,KOSTL,DATBI.

- **字段总数**: 8
- **主键字段**: 5
- **所属模块**: FI/CO 财务会计与管理会计
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `SPRAS` | Language Key | LANG | 1 |
| 3 | `KOKRS` | Controlling Area | CHAR | 4 |
| 4 | `KOSTL` | Cost Center | CHAR | 10 |
| 5 | `DATBI` | Valid To Date | DATS | 8 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `SPRAS` | Language Key | LANG | 1 | 0 | T002 | SPRAS |
| 🔑 | `KOKRS` | Controlling Area | CHAR | 4 | 0 | TKA01 | KOKRS |
| 🔑 | `KOSTL` | Cost Center | CHAR | 10 | 0 | CSKS | KOSTL |
| 🔑 | `DATBI` | Valid To Date | DATS | 8 | 0 | — | DATBI |
|  | `KTEXT` | General Name | CHAR | 20 | 0 | — | KTEXT |
|  | `LTEXT` | Description | CHAR | 40 | 0 | — | KLTXT |
|  | `MCTXT` | Search Term for Matchcode Use | CHAR | 20 | 0 | — | MCDS3 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `CSKS` | `KOSTL` |
| `T000` | `MANDT` |
| `T002` | `SPRAS` |
| `TKA01` | `KOKRS` |
