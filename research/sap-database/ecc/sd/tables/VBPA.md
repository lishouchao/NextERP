# VBPA — SAP ECC 表结构

- **字段总数**: 25
- **所属模块**: ECC sd
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `VBELN` | Sales and Distribution Document Number | VBELN | VBUK | CHAR | 10 | 0 |
| `POSNR` | Item number of the SD document | POSNR | VBUP | NUMC | 6 | 0 |
| `PARVW` | Partner Function | PARVW | TPAR | CHAR | 2 | 0 |
| `KUNNR` | Customer Number | KUNNR | KNA1 | CHAR | 10 | 0 |
| `LIFNR` | Account Number of Vendor or Creditor | LIFNR | LFA1 | CHAR | 10 | 0 |
| `PERNR` | Personnel Number | PERNR_D | — | NUMC | 8 | 0 |
| `PARNR` | Number of contact person | PARNR | — | NUMC | 10 | 0 |
| `ADRNR` | Address | ADRNR | — | CHAR | 10 | 0 |
| `ABLAD` | Unloading Point | ABLAD | — | CHAR | 25 | 0 |
| `LAND1` | Country Key | LAND1 | T005 | CHAR | 3 | 0 |
| `ADRDA` | Address indicator | ADRDA | — | CHAR | 1 | 0 |
| `XCPDK` | Indicator: Is the account a one-time account? | XCPDK | — | CHAR | 1 | 0 |
| `HITYP` | Customer hierarchy type | HITYP_KH | THIT | CHAR | 1 | 0 |
| `PRFRE` | Relevant for price determination ID | PRFRE | — | CHAR | 1 | 0 |
| `BOKRE` | Indicator: Customer Is Rebate-Relevant | BOKRE | — | CHAR | 1 | 0 |
| `HISTUNR` | Level number within hierarchy | HISTUNR | — | NUMC | 2 | 0 |
| `KNREF` | Customer description of partner (plant, storage location) | KNREF | — | CHAR | 30 | 0 |
| `LZONE` | Transportation zone to or from which the goods are delivered | LZONE | — | CHAR | 10 | 0 |
| `HZUOR` | Assignment to Hierarchy | HZUOR | — | NUMC | 2 | 0 |
| `STCEG` | VAT Registration Number | STCEG | — | CHAR | 20 | 0 |
| `PARVW_FF` | Indicator 'further partners in this function' (VBPA2) | PARTNER_FF | — | CHAR | 1 | 0 |
| `ADRNP` | Person number | AD_PERSNUM | ADRP | CHAR | 10 | 0 |
| `KALE` | Maintain appointments in calendar | KALE | — | CHAR | 1 | 0 |
| `OIPBL` | Business location identifier (IS-Oil MRN) | OIF_PBLNRP | OIFSPBL | CHAR | 10 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `ADRP` | `ADRNP` |
| `KNA1` | `KUNNR` |
| `LFA1` | `LIFNR` |
| `OIFSPBL` | `OIPBL` |
| `T000` | `MANDT` |
| `T005` | `LAND1` |
| `THIT` | `HITYP` |
| `TPAR` | `PARVW` |
| `VBUK` | `VBELN` |
| `VBUP` | `POSNR` |
