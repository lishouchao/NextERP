# ANEP — SAP ECC 表结构

- **字段总数**: 24
- **所属模块**: ECC fi-co
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `BUKRS` | Company Code | BUKRS | T001 | CHAR | 4 | 0 |
| `ANLN1` | Main Asset Number | ANLN1 | ANLH | CHAR | 12 | 0 |
| `ANLN2` | Asset Subnumber | ANLN2 | ANLA | CHAR | 4 | 0 |
| `GJAHR` | Fiscal Year | GJAHR | — | NUMC | 4 | 0 |
| `LNRAN` | Sequence number of asset line items in fiscal year | LNRAN | ANEK | NUMC | 5 | 0 |
| `AFABE` | Real depreciation area | AFABE_D | ANLB | NUMC | 2 | 0 |
| `ZUJHR` | Asset acquisition year (currently not used) | DZUJHR | — | NUMC | 4 | 0 |
| `ZUCOD` | Sub-classification of asset acquisitions(currently not used) | DZUCOD | — | NUMC | 4 | 0 |
| `PERAF` | Depreciation calculation period | PERAF | — | NUMC | 3 | 0 |
| `BELNR` | Accounting Document Number | BELNR_D | — | CHAR | 10 | 0 |
| `BUZEI` | Number of Line Item Within Accounting Document | BUZEI | — | NUMC | 3 | 0 |
| `BZDAT` | Asset value date | BZDAT | — | DATS | 8 | 0 |
| `BWASL` | Asset Transaction Type | BWASL | TABW | CHAR | 3 | 0 |
| `XAFAR` | Indicator: Errors in depreciation | XAFAR | — | NUMC | 1 | 0 |
| `ANBTR` | Amount posted | ANBTR | — | CURR | 13 | 2 |
| `NAFAB` | Ordinary depreciation on transactions | NAFAB | — | CURR | 13 | 2 |
| `SAFAB` | Special depreciation on transactions | SAFAB | — | CURR | 13 | 2 |
| `ZINSB` | Interest on transaction | DZINSB | — | CURR | 13 | 2 |
| `XANTW` | Indicator: Proportional values posted automatically | XANTW | — | CHAR | 1 | 0 |
| `XAWBT` | Indicator: Different posting amount entered | XAWBT | — | CHAR | 1 | 0 |
| `LNSAN` | Sequence number of reversed asset line items | LNSAN | — | NUMC | 5 | 0 |
| `ANUPD` | Indicator: Type of change to table | ANUPD | — | CHAR | 1 | 0 |
| `AUGLN` | Current number of the clearing asset line item | AM_AUGLN | ANEK | NUMC | 5 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `ANEK` | `LNRAN`, `AUGLN` |
| `ANLA` | `ANLN2` |
| `ANLB` | `AFABE` |
| `ANLH` | `ANLN1` |
| `T000` | `MANDT` |
| `T001` | `BUKRS` |
| `TABW` | `BWASL` |
