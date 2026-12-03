# CKHS — SAP ECC 表结构

- **字段总数**: 24
- **所属模块**: ECC fi-co
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `LEDNR` | Ledger for Controlling objects | LEDNR | — | CHAR | 2 | 0 |
| `BZOBJ` | Reference Object | CK_OBJ | — | CHAR | 1 | 0 |
| `KALNR` | Cost Estimate Number for Cost Est. w/o Qty Structure | CK_KALNR | — | NUMC | 12 | 0 |
| `KALKA` | Costing Type | CK_KALKA | — | CHAR | 2 | 0 |
| `KADKY` | Costing Date (Key) | CK_KADKY | — | DATS | 8 | 0 |
| `TVERS` | Costing Version | CK_TVERS | — | NUMC | 2 | 0 |
| `BWVAR` | Valuation Variant in Costing | CK_BWVAR | — | CHAR | 3 | 0 |
| `KKZMA` | Costs Entered Manually in Additive or Automatic Cost Est. | CK_KKZMA | — | CHAR | 1 | 0 |
| `BUKRS` | Company Code | BUKRS | T001 | CHAR | 4 | 0 |
| `KOKRS` | Controlling Area | KOKRS | TKA01 | CHAR | 4 | 0 |
| `FCPMG` | Distribution Key | SPRED | T821S | CHAR | 4 | 0 |
| `FROPER` | First Valid Period (from Period) | CK_FROPER | — | NUMC | 3 | 0 |
| `DIPER` | Interval Between Planned Periods | CK_DIPER | — | NUMC | 3 | 0 |
| `TOPER` | Last Posting Period Allowed | CK_TOPER | — | NUMC | 3 | 0 |
| `KKART` | Costing Variant (Corresponds to KLVAR) | KKART | TKKEA | CHAR | 4 | 0 |
| `GJAHR` | Fiscal Year | GJAHR | — | NUMC | 4 | 0 |
| `ERFDT` | Created on | ERFDT | — | DATS | 8 | 0 |
| `ERFNM` | Entered by | ERFNM | — | CHAR | 12 | 0 |
| `AENDT` | Date of last change | AENDT | — | DATS | 8 | 0 |
| `AENNM` | Last changed by | AENNM | — | CHAR | 12 | 0 |
| `ABSDT` | Close date | ABSDT | — | DATS | 8 | 0 |
| `ABSNM` | User ID of the person who closed the cost estimate | ABSNM | — | CHAR | 12 | 0 |
| `KRSDT` | Exchange Rate Date | KRSDT | — | DATS | 8 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T001` | `BUKRS` |
| `T821S` | `FCPMG` |
| `TKA01` | `KOKRS` |
| `TKKEA` | `KKART` |
