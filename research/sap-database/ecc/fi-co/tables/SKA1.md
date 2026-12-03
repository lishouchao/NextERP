# SKA1 — SAP ECC 表结构

- **字段总数**: 18
- **所属模块**: ECC fi-co
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `KTOPL` | Chart of Accounts | KTOPL | T004 | CHAR | 4 | 0 |
| `SAKNR` | G/L Account Number | SAKNR | — | CHAR | 10 | 0 |
| `XBILK` | Indicator: Account is a balance sheet account? | XBILK | — | CHAR | 1 | 0 |
| `SAKAN` | G/L account number, significant length | SAKAN | — | CHAR | 10 | 0 |
| `BILKT` | Group Account Number | BILKT | SKA1 | CHAR | 10 | 0 |
| `ERDAT` | Date on which the Record Was Created | ERDAT_RF | — | DATS | 8 | 0 |
| `ERNAM` | Name of Person who Created the Object | ERNAM_RF | — | CHAR | 12 | 0 |
| `GVTYP` | P&L statement account type | GVTYP | — | CHAR | 2 | 0 |
| `KTOKS` | G/L Account Group | KTOKS | T077S | CHAR | 4 | 0 |
| `MUSTR` | Number of the sample account | MUSTR | SKM1 | CHAR | 10 | 0 |
| `VBUND` | Company ID of trading partner | RASSC | T880 | CHAR | 6 | 0 |
| `XLOEV` | Indicator: Account marked for deletion? | XLOEV | — | CHAR | 1 | 0 |
| `XSPEA` | Indicator: account is blocked for creation ? | XSPEA | — | CHAR | 1 | 0 |
| `XSPEB` | Indicator: Is Account Blocked for Posting? | XSPEB | — | CHAR | 1 | 0 |
| `XSPEP` | Indicator: account blocked for planning ? | XSPEP | — | CHAR | 1 | 0 |
| `MCOD1` | Search Term for Using Matchcode | MCODF | — | CHAR | 25 | 0 |
| `FUNC_AREA` | Functional Area | FKBER | TFKB | CHAR | 16 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `SKA1` | `BILKT` |
| `SKM1` | `MUSTR` |
| `T000` | `MANDT` |
| `T004` | `KTOPL` |
| `T077S` | `KTOKS` |
| `T880` | `VBUND` |
| `TFKB` | `FUNC_AREA` |
