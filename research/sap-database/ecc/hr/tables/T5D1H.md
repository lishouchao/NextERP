# T5D1H — SAP ECC 表结构

- **字段总数**: 17
- **所属模块**: ECC hr
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `SVSPA` | Social Insurance Division | SVZSP | — | CHAR | 1 | 0 |
| `SVVER` | Supplementary SI | SVVER | — | CHAR | 8 | 0 |
| `ENDDA` | End Date | ENDDA | — | DATS | 8 | 0 |
| `BEGDA` | Start Date | BEGDA | — | DATS | 8 | 0 |
| `TXT01` | Short Text for SI Supplementary Insurance | DZVTXT | — | CHAR | 20 | 0 |
| `TXT02` | Fund description | TXTKR | — | CHAR | 25 | 0 |
| `TXT03` | Fund description | TXTKR | — | CHAR | 25 | 0 |
| `TXT04` | House number and street | STRAS | — | CHAR | 30 | 0 |
| `PSTLZ` | Postal Code | PSTLZ | — | CHAR | 10 | 0 |
| `ORT01` | City | ORT01 | — | CHAR | 25 | 0 |
| `TELNR` | Telephone Number | TELNR | — | CHAR | 14 | 0 |
| `BANKS` | Bank country key | BANKS | T005 | CHAR | 3 | 0 |
| `BLZZS` | Bank number | BANKL | — | CHAR | 15 | 0 |
| `KNRZS` | Account Number of Health Insurance Fund | KNRZS | — | CHAR | 10 | 0 |
| `ZLSCH` | Payment method | P01_ZLSCH | T042Z | CHAR | 1 | 0 |
| `IBAN` | IBAN (International Bank Account Number) | IBAN | — | CHAR | 34 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T005` | `BANKS` |
| `T042Z` | `ZLSCH` |
