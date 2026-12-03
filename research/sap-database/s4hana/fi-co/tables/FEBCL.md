# FEBCL — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table FEBCL.

- **字段总数**: 12
- **主键字段**: 4
- **所属模块**: FI/CO 财务会计与管理会计
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `KUKEY` | Short Key for Bank Statement (Surrogate Key) | NUMC | 8 |
| 3 | `ESNUM` | Memo Record Number (Line Item Number in Bank Statement) | NUMC | 5 |
| 4 | `CSNUM` | Clearing Record Number | NUMC | 3 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `KUKEY` | Short Key for Bank Statement (Surrogate Key) | NUMC | 8 | 0 | — | KUKEY_EB |
| 🔑 | `ESNUM` | Memo Record Number (Line Item Number in Bank Statement) | NUMC | 5 | 0 | — | ESNUM_EB |
| 🔑 | `CSNUM` | Clearing Record Number | NUMC | 3 | 0 | — | CSNUM_EB |
|  | `AGBUK` | Company Code | CHAR | 4 | 0 | — | BUKRS |
|  | `KOART` | Account type | CHAR | 1 | 0 | — | KOART |
|  | `AGKON` | Account Number or Key of a Worklist | CHAR | 16 | 0 | — | AGKON |
|  | `AGUMS` | Special G/L Indicators for Selection | CHAR | 100 | 0 | — | AGUMS |
|  | `XFIFO` | Indicator: Distribute Automatically by Due Date | CHAR | 1 | 0 | — | XFIFO_F05A |
|  | `SELFD` | Field Name from the Document Index | CHAR | 5 | 0 | — | FELDN_F05A |
|  | `SELVON` | Input Field for Search Criterion for Selecting Open Items | CHAR | 25 | 0 | — | SEL01_F05A_C25 |
|  | `SELBIS` | Input Field for Search Criterion for Selecting Open Items | CHAR | 25 | 0 | — | SEL01_F05A_C25 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
