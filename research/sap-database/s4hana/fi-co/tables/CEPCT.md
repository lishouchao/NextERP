# CEPCT — SAP S/4HANA 表结构

> SAP table CEPCT has 5 primary key fields: MANDT,SPRAS,PRCTR,DATBI,KOKRS.

- **字段总数**: 8
- **主键字段**: 5
- **所属模块**: FI/CO 财务会计与管理会计
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `SPRAS` | Language Key | LANG | 1 |
| 3 | `PRCTR` | Profit Center | CHAR | 10 |
| 4 | `DATBI` | Valid To Date | DATS | 8 |
| 5 | `KOKRS` | Controlling Area | CHAR | 4 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `SPRAS` | Language Key | LANG | 1 | 0 | T002 | SPRAS |
| 🔑 | `PRCTR` | Profit Center | CHAR | 10 | 0 | CEPC | PRCTR |
| 🔑 | `DATBI` | Valid To Date | DATS | 8 | 0 | — | DATBI |
| 🔑 | `KOKRS` | Controlling Area | CHAR | 4 | 0 | CEPC | KOKRS |
|  | `KTEXT` | General Name | CHAR | 20 | 0 | — | KTEXT |
|  | `LTEXT` | Long Text | CHAR | 40 | 0 | — | LTEXT |
|  | `MCTXT` | Search term for matchcode search | CHAR | 20 | 0 | — | MCPCT |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `CEPC` | `PRCTR`, `KOKRS` |
| `T000` | `MANDT` |
| `T002` | `SPRAS` |
