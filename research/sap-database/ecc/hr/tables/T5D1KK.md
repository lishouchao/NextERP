# T5D1KK — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T5D1KK.

- **字段总数**: 10
- **主键字段**: 3
- **所属模块**: ECC hr
- **数据来源**: datapanda.eu（公开 DDIC 参考）
- **备注**: leanx 无此表字段页，字段结构回填自 datapanda（S/4 口径，跨版本大概率一致，需以 SE11 为准）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `KVSCH` | HI Fund Key for Compulsory Health Insurance Fund | CHAR | 8 |
| 3 | `LFDNR` | Account Data Key | NUMC | 4 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `KVSCH` | HI Fund Key for Compulsory Health Insurance Fund | CHAR | 8 | 0 | T5D11 | KVSCH |
| 🔑 | `LFDNR` | Account Data Key | NUMC | 4 | 0 | — | P01_KDLFD |
|  | `BLZZS` | Bank Number | CHAR | 15 | 0 | — | BANKL |
|  | `KNRZS` | Account Number of Health Insurance Fund | CHAR | 10 | 0 | — | KNRZS |
|  | `IBAN` | IBAN (International Bank Account Number) | CHAR | 34 | 0 | — | IBAN |
|  | `SWIFT` | SWIFT/BIC for International Payments | CHAR | 11 | 0 | — | SWIFT |
|  | `INVAL` | Invalid | CHAR | 1 | 0 | — | P01_INVAL |
|  | `BANKS` | Country/Region Key of Bank | CHAR | 3 | 0 | T005 | BANKS |
|  | `BANKL` | Bank Keys | CHAR | 15 | 0 | — | BANKK |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T005` | `BANKS` |
| `T5D11` | `KVSCH` |
