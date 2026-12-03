# T5D1H — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T5D1H.

- **字段总数**: 17
- **主键字段**: 4
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `SVSPA` | Social Insurance Division | CHAR | 1 |
| 3 | `SVVER` | Supplementary SI | CHAR | 8 |
| 4 | `ENDDA` | End Date | DATS | 8 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `SVSPA` | Social Insurance Division | CHAR | 1 | 0 | — | SVZSP |
| 🔑 | `SVVER` | Supplementary SI | CHAR | 8 | 0 | — | SVVER |
| 🔑 | `ENDDA` | End Date | DATS | 8 | 0 | — | ENDDA |
|  | `BEGDA` | Start Date | DATS | 8 | 0 | — | BEGDA |
|  | `TXT01` | Short Text for SI Supplementary Insurance | CHAR | 20 | 0 | — | DZVTXT |
|  | `TXT02` | Fund description | CHAR | 25 | 0 | — | TXTKR |
|  | `TXT03` | Fund description | CHAR | 25 | 0 | — | TXTKR |
|  | `TXT04` | Street and House Number | CHAR | 30 | 0 | — | STRAS |
|  | `PSTLZ` | Postal Code | CHAR | 10 | 0 | — | PSTLZ |
|  | `ORT01` | City | CHAR | 25 | 0 | — | ORT01 |
|  | `TELNR` | Telephone Number | CHAR | 14 | 0 | — | TELNR |
|  | `BANKS` | Country/Region Key of Bank | CHAR | 3 | 0 | T005 | BANKS |
|  | `BLZZS` | Bank Number | CHAR | 15 | 0 | — | BANKL |
|  | `KNRZS` | Account Number of Health Insurance Fund | CHAR | 10 | 0 | — | KNRZS |
|  | `ZLSCH` | Payment method | CHAR | 1 | 0 | T042Z | P01_ZLSCH |
|  | `IBAN` | IBAN (International Bank Account Number) | CHAR | 34 | 0 | — | IBAN |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T005` | `BANKS` |
| `T042Z` | `ZLSCH` |
