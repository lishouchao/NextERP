# FEBEP — SAP ECC 表结构

- **字段总数**: 55
- **所属模块**: ECC fi-co
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `KUKEY` | Short key (surrogate) | KUKEY_EB | — | NUMC | 8 | 0 |
| `ESNUM` | Memo record number (line item number in bank statement) | ESNUM_EB | — | NUMC | 5 | 0 |
| `EPERL` | Line item completed | EPERL_EB | — | CHAR | 1 | 0 |
| `VB1OK` | Update 1 OK | VB1OK_EB | — | CHAR | 1 | 0 |
| `VB2BA` | 2nd update processed | VB2BA_EB | — | CHAR | 1 | 0 |
| `VB2OK` | 2nd update OK | VB2OK_EB | — | CHAR | 1 | 0 |
| `PIPRE` | Line items were interpreted | PIPRE_EB | — | CHAR | 1 | 0 |
| `GRPNR` | Bundle number for grouping line items | GRPNR_EB | — | CHAR | 2 | 0 |
| `ESTAT` | Error status | ESTAT_EB | — | CHAR | 4 | 0 |
| `BELNR` | Accounting Document Number | BELNR_D | — | CHAR | 10 | 0 |
| `GJAHR` | Fiscal Year | GJAHR | — | NUMC | 4 | 0 |
| `BVDAT` | Posting date at the bank | BVDAT_EB | — | DATS | 8 | 0 |
| `BUDAT` | Posting date in the document | BUDAT_EB | — | DATS | 8 | 0 |
| `VALUT` | Value date of the item to be cleared | VALUT_EB | — | DATS | 8 | 0 |
| `BUTIM` | Value date time | BUTIM_EB | — | CHAR | 6 | 0 |
| `VOZEI` | do not use-> now EPVOZ_EP signs (C,RC,D,RD) | VOZEI_EB | — | CHAR | 2 | 0 |
| `KWAER` | Account Currency Key | KWAER_EB | — | CUKY | 5 | 0 |
| `KWBTR` | Amount in account currency | KWBTR_EB | — | CURR | 13 | 2 |
| `SPESK` | Fees in account currency | SPESK_EB | — | CURR | 13 | 2 |
| `FWAER` | Foreign currency key (unequal to account currency) | FWAER_EB | TCURC | CUKY | 5 | 0 |
| `FWBTR` | Foreign currency amount (different from account cuurency) | FWBTR_EB | — | CURR | 13 | 2 |
| `SPESF` | Fees in foreign currency (not same as account currency) | SPESF_EB | — | CURR | 13 | 2 |
| `VORGC` | Business transaction code | VORGC_EB | — | CHAR | 3 | 0 |
| `TEXTS` | Text key | TEXTS_EB | — | CHAR | 4 | 0 |
| `VGEXT` | External business transaction | VGEXT_EB | — | CHAR | 27 | 0 |
| `VGMAN` | Transaction | VGMAN_EB | — | CHAR | 4 | 0 |
| `VGINT` | Posting rule | VGINT_EB | T028D | CHAR | 4 | 0 |
| `VGDEF` | Posting rule determined using standard value | VGDEF_EB | — | CHAR | 1 | 0 |
| `KFMOD` | Account modification | KFMOD_EB | — | CHAR | 10 | 0 |
| `VGSAP` | SAP bank transaction | VGSAP_EB | — | CHAR | 4 | 0 |
| `BUTXT` | Bank posting text | BUTXT_EB | — | CHAR | 50 | 0 |
| `ANZSP` | Number of collective items | ANZSP_EB | — | NUMC | 5 | 0 |
| `XBLNR` | Reference Document Number | XBLNR1 | — | CHAR | 16 | 0 |
| `ZUONR` | Assignment Number | DZUONR | — | CHAR | 18 | 0 |
| `PABKS` | Country key of partner bank | PABKS_EB | T005 | CHAR | 3 | 0 |
| `PABLZ` | Bank number of partner bank | PABLZ_EB | — | CHAR | 15 | 0 |
| `PASWI` | SWIFT code of partner bank | PASWI_EB | — | CHAR | 11 | 0 |
| `PAKTO` | Account number at the partner bank | PAKTO_EB | — | CHAR | 18 | 0 |
| `PARTN` | Business Partner | PARTN_EB | — | CHAR | 55 | 0 |
| `BUSAB` | Accounting Clerk | BUSAB_EB | — | CHAR | 2 | 0 |
| `KOSTL` | Cost center | KOSTL_EB | — | CHAR | 10 | 0 |
| `GSBER` | Business area | GSBER_EB | — | CHAR | 4 | 0 |
| `PRCTR` | Profit Center | PRCTR | — | CHAR | 10 | 0 |
| `VERTN` | Contract Number | RANL | — | CHAR | 13 | 0 |
| `VERTT` | Contract Type | RANTYP | — | CHAR | 1 | 0 |
| `PNOTA` | Daybook number | PNOTA_EB | — | CHAR | 10 | 0 |
| `CHECT` | Check number | CHECT | — | CHAR | 13 | 0 |
| `STAVV` | Financial Assets Management status | STAVV_EB | — | CHAR | 2 | 0 |
| `TXTVV` | Financial Assets Management Information Field | TXTVV_EB | — | CHAR | 40 | 0 |
| `EPVOZ` | Debit/credit key for line items (for bank purposes) | EPVOZ_EB | — | CHAR | 1 | 0 |
| `INFO1` | Additional information 1 | INFO1_EB | — | CHAR | 30 | 0 |
| `INFO2` | Additional information 2 | INFO2_EB | — | CHAR | 30 | 0 |
| `AVSID` | Payment Advice Number | AVSID | — | CHAR | 16 | 0 |
| `INTAG` | Interpretation algorithm | INTAG_EB | — | NUMC | 3 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T005` | `PABKS` |
| `T028D` | `VGINT` |
| `TCURC` | `FWAER` |
