# LFC1 — SAP ECC 表结构

- **字段总数**: 55
- **所属模块**: ECC fi-co
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `LIFNR` | Account Number of Vendor or Creditor | LIFNR | LFA1 | CHAR | 10 | 0 |
| `BUKRS` | Company Code | BUKRS | LFB1 | CHAR | 4 | 0 |
| `GJAHR` | Fiscal Year | GJAHR | — | NUMC | 4 | 0 |
| `ERDAT` | Date on Which Record Was Created | ERDAT | — | DATS | 8 | 0 |
| `USNAM` | User name | USNAM | — | CHAR | 12 | 0 |
| `UMSAV` | Balance Carried Forward in Local Currency | UMSAV | — | CURR | 15 | 2 |
| `UM01S` | Total of the Debit Postings for the Month | UMXXS | — | CURR | 15 | 2 |
| `UM01H` | Total of the Credit Postings for the Month | UMXXH | — | CURR | 15 | 2 |
| `UM01U` | Sales in the Posting Period | UMXXU | — | CURR | 15 | 2 |
| `UM02S` | Total of the Debit Postings for the Month | UMXXS | — | CURR | 15 | 2 |
| `UM02H` | Total of the Credit Postings for the Month | UMXXH | — | CURR | 15 | 2 |
| `UM02U` | Sales in the Posting Period | UMXXU | — | CURR | 15 | 2 |
| `UM03S` | Total of the Debit Postings for the Month | UMXXS | — | CURR | 15 | 2 |
| `UM03H` | Total of the Credit Postings for the Month | UMXXH | — | CURR | 15 | 2 |
| `UM03U` | Sales in the Posting Period | UMXXU | — | CURR | 15 | 2 |
| `UM04S` | Total of the Debit Postings for the Month | UMXXS | — | CURR | 15 | 2 |
| `UM04H` | Total of the Credit Postings for the Month | UMXXH | — | CURR | 15 | 2 |
| `UM04U` | Sales in the Posting Period | UMXXU | — | CURR | 15 | 2 |
| `UM05S` | Total of the Debit Postings for the Month | UMXXS | — | CURR | 15 | 2 |
| `UM05H` | Total of the Credit Postings for the Month | UMXXH | — | CURR | 15 | 2 |
| `UM05U` | Sales in the Posting Period | UMXXU | — | CURR | 15 | 2 |
| `UM06S` | Total of the Debit Postings for the Month | UMXXS | — | CURR | 15 | 2 |
| `UM06H` | Total of the Credit Postings for the Month | UMXXH | — | CURR | 15 | 2 |
| `UM06U` | Sales in the Posting Period | UMXXU | — | CURR | 15 | 2 |
| `UM07S` | Total of the Debit Postings for the Month | UMXXS | — | CURR | 15 | 2 |
| `UM07H` | Total of the Credit Postings for the Month | UMXXH | — | CURR | 15 | 2 |
| `UM07U` | Sales in the Posting Period | UMXXU | — | CURR | 15 | 2 |
| `UM08S` | Total of the Debit Postings for the Month | UMXXS | — | CURR | 15 | 2 |
| `UM08H` | Total of the Credit Postings for the Month | UMXXH | — | CURR | 15 | 2 |
| `UM08U` | Sales in the Posting Period | UMXXU | — | CURR | 15 | 2 |
| `UM09S` | Total of the Debit Postings for the Month | UMXXS | — | CURR | 15 | 2 |
| `UM09H` | Total of the Credit Postings for the Month | UMXXH | — | CURR | 15 | 2 |
| `UM09U` | Sales in the Posting Period | UMXXU | — | CURR | 15 | 2 |
| `UM10S` | Total of the Debit Postings for the Month | UMXXS | — | CURR | 15 | 2 |
| `UM10H` | Total of the Credit Postings for the Month | UMXXH | — | CURR | 15 | 2 |
| `UM10U` | Sales in the Posting Period | UMXXU | — | CURR | 15 | 2 |
| `UM11S` | Total of the Debit Postings for the Month | UMXXS | — | CURR | 15 | 2 |
| `UM11H` | Total of the Credit Postings for the Month | UMXXH | — | CURR | 15 | 2 |
| `UM11U` | Sales in the Posting Period | UMXXU | — | CURR | 15 | 2 |
| `UM12S` | Total of the Debit Postings for the Month | UMXXS | — | CURR | 15 | 2 |
| `UM12H` | Total of the Credit Postings for the Month | UMXXH | — | CURR | 15 | 2 |
| `UM12U` | Sales in the Posting Period | UMXXU | — | CURR | 15 | 2 |
| `UM13S` | Total of the Debit Postings for the Month | UMXXS | — | CURR | 15 | 2 |
| `UM13H` | Total of the Credit Postings for the Month | UMXXH | — | CURR | 15 | 2 |
| `UM13U` | Sales in the Posting Period | UMXXU | — | CURR | 15 | 2 |
| `UM14S` | Total of the Debit Postings for the Month | UMXXS | — | CURR | 15 | 2 |
| `UM14H` | Total of the Credit Postings for the Month | UMXXH | — | CURR | 15 | 2 |
| `UM14U` | Sales in the Posting Period | UMXXU | — | CURR | 15 | 2 |
| `UM15S` | Total of the Debit Postings for the Month | UMXXS | — | CURR | 15 | 2 |
| `UM15H` | Total of the Credit Postings for the Month | UMXXH | — | CURR | 15 | 2 |
| `UM15U` | Sales in the Posting Period | UMXXU | — | CURR | 15 | 2 |
| `UM16S` | Total of the Debit Postings for the Month | UMXXS | — | CURR | 15 | 2 |
| `UM16H` | Total of the Credit Postings for the Month | UMXXH | — | CURR | 15 | 2 |
| `UM16U` | Sales in the Posting Period | UMXXU | — | CURR | 15 | 2 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `LFA1` | `LIFNR` |
| `LFB1` | `BUKRS` |
| `T000` | `MANDT` |
