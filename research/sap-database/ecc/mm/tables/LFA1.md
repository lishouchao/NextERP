# LFA1 — SAP ECC 表结构

- **字段总数**: 44
- **所属模块**: ECC mm
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `LIFNR` | Account Number of Vendor or Creditor | LIFNR | — | CHAR | 10 | 0 |
| `LAND1` | Country Key | LAND1_GP | T005 | CHAR | 3 | 0 |
| `NAME1` | Name 1 | NAME1_GP | — | CHAR | 35 | 0 |
| `NAME2` | Name 2 | NAME2_GP | — | CHAR | 35 | 0 |
| `NAME3` | Name 3 | NAME3_GP | — | CHAR | 35 | 0 |
| `NAME4` | Name 4 | NAME4_GP | — | CHAR | 35 | 0 |
| `ORT01` | City | ORT01_GP | — | CHAR | 35 | 0 |
| `ORT02` | District | ORT02_GP | — | CHAR | 35 | 0 |
| `PFACH` | PO Box | PFACH | — | CHAR | 10 | 0 |
| `PSTL2` | P.O. Box Postal Code | PSTL2 | — | CHAR | 10 | 0 |
| `PSTLZ` | Postal Code | PSTLZ | — | CHAR | 10 | 0 |
| `REGIO` | Region (State, Province, County) | REGIO | T005S | CHAR | 3 | 0 |
| `SORTL` | Sort field | SORTL | — | CHAR | 10 | 0 |
| `STRAS` | House number and street | STRAS_GP | — | CHAR | 35 | 0 |
| `ADRNR` | Address | ADRNR | — | CHAR | 10 | 0 |
| `MCOD1` | Search term for matchcode search | MCDK1 | — | CHAR | 25 | 0 |
| `MCOD2` | Search term for matchcode search | MCDK2 | — | CHAR | 25 | 0 |
| `MCOD3` | Search term for matchcode search | MCDK3 | — | CHAR | 25 | 0 |
| `ANRED` | Title | ANRED | — | CHAR | 15 | 0 |
| `BAHNS` | Train station | BAHNS | — | CHAR | 25 | 0 |
| `BBBNR` | International location number (part 1) | BBBNR | — | NUMC | 7 | 0 |
| `BBSNR` | International location number (Part 2) | BBSNR | — | NUMC | 5 | 0 |
| `BEGRU` | Authorization Group | BRGRU | — | CHAR | 4 | 0 |
| `BRSCH` | Industry key | BRSCH | T016 | CHAR | 4 | 0 |
| `BUBKZ` | Check digit for the international location number | BUBKZ | — | NUMC | 1 | 0 |
| `DATLT` | Data communication line no. | DATLT | — | CHAR | 14 | 0 |
| `DTAMS` | Indicator for Data Medium Exchange | DTAMS | — | CHAR | 1 | 0 |
| `DTAWS` | Instruction key for data medium exchange | DTAWS | — | CHAR | 2 | 0 |
| `ERDAT` | Date on which the Record Was Created | ERDAT_RF | — | DATS | 8 | 0 |
| `ERNAM` | Name of Person who Created the Object | ERNAM_RF | — | CHAR | 12 | 0 |
| `ESRNR` | ISR Subscriber Number | ESRNR | — | CHAR | 11 | 0 |
| `KONZS` | Group key | KONZS | — | CHAR | 10 | 0 |
| `KTOKK` | Vendor account group | KTOKK | T077K | CHAR | 4 | 0 |
| `KUNNR` | Customer Number | KUNNR | KNA1 | CHAR | 10 | 0 |
| `LNRZA` | Account Number of the Alternative Payee | LNRZA | LFA1 | CHAR | 10 | 0 |
| `LOEVM` | Central Deletion Flag for Master Record | LOEVM_X | — | CHAR | 1 | 0 |
| `SPERR` | Central posting block | SPERB_X | — | CHAR | 1 | 0 |
| `SPERM` | Centrally imposed purchasing block | SPERM_X | — | CHAR | 1 | 0 |
| `SPRAS` | Language Key | SPRAS | T002 | LANG | 1 | 0 |
| `STCD1` | Tax Number 1 | STCD1 | — | CHAR | 16 | 0 |
| `STCD2` | Tax Number 2 | STCD2 | — | CHAR | 11 | 0 |
| `STKZA` | Indicator: Business Partner Subject to Equalization Tax? | STKZA | — | CHAR | 1 | 0 |
| `STKZU` | Liable for VAT | STKZU | — | CHAR | 1 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `KNA1` | `KUNNR` |
| `LFA1` | `LNRZA` |
| `T000` | `MANDT` |
| `T002` | `SPRAS` |
| `T005` | `LAND1` |
| `T005S` | `REGIO` |
| `T016` | `BRSCH` |
| `T077K` | `KTOKK` |
