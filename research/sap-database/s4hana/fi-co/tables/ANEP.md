# ANEP — SAP S/4HANA 表结构

> SAP table ANEP has 9 primary key fields: MANDT,BUKRS,ANLN1,ANLN2,GJAHR,LNRAN,AFABE,ZUJHR,ZUCOD.

- **字段总数**: 24
- **主键字段**: 9
- **所属模块**: FI/CO 财务会计与管理会计
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `BUKRS` | Company Code | CHAR | 4 |
| 3 | `ANLN1` | Main Asset Number | CHAR | 12 |
| 4 | `ANLN2` | Asset Subnumber | CHAR | 4 |
| 5 | `GJAHR` | Fiscal Year | NUMC | 4 |
| 6 | `LNRAN` | Sequence Number of Asset Line Items in Fiscal Year | NUMC | 5 |
| 7 | `AFABE` | Real depreciation area | NUMC | 2 |
| 8 | `ZUJHR` | Asset Acquisition Year (Currently Not Used) | NUMC | 4 |
| 9 | `ZUCOD` | Sub-Classification of Asset Acquisitions(Currently Not Used) | NUMC | 4 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `BUKRS` | Company Code | CHAR | 4 | 0 | T001 | BUKRS |
| 🔑 | `ANLN1` | Main Asset Number | CHAR | 12 | 0 | ANLH | ANLN1 |
| 🔑 | `ANLN2` | Asset Subnumber | CHAR | 4 | 0 | ANLA | ANLN2 |
| 🔑 | `GJAHR` | Fiscal Year | NUMC | 4 | 0 | — | GJAHR |
| 🔑 | `LNRAN` | Sequence Number of Asset Line Items in Fiscal Year | NUMC | 5 | 0 | ANEK | LNRAN |
| 🔑 | `AFABE` | Real depreciation area | NUMC | 2 | 0 | ANLB | AFABE_D |
| 🔑 | `ZUJHR` | Asset Acquisition Year (Currently Not Used) | NUMC | 4 | 0 | — | DZUJHR |
| 🔑 | `ZUCOD` | Sub-Classification of Asset Acquisitions(Currently Not Used) | NUMC | 4 | 0 | — | DZUCOD |
|  | `PERAF` | Posting Period of Depreciation | NUMC | 3 | 0 | — | PERAF |
|  | `BELNR` | Document Number of an Accounting Document | CHAR | 10 | 0 | — | BELNR_D |
|  | `BUZEI` | Number of Line Item Within Accounting Document | NUMC | 3 | 0 | — | BUZEI |
|  | `BZDAT` | Asset Value Date | DATS | 8 | 0 | — | BZDAT |
|  | `BWASL` | Asset Transaction Type | CHAR | 3 | 0 | TABW | BWASL |
|  | `XAFAR` | Indicator: Errors in Depreciation | NUMC | 1 | 0 | — | XAFAR |
|  | `ANBTR` | Amount Posted | CURR | 23 | 2 | — | ANBTR |
|  | `NAFAB` | Ordinary Depreciation on Transactions | CURR | 23 | 2 | — | NAFAB |
|  | `SAFAB` | Special Depreciation on Transactions | CURR | 23 | 2 | — | SAFAB |
|  | `ZINSB` | Interest on Transaction | CURR | 23 | 2 | — | DZINSB |
|  | `XANTW` | Indicator: Proportional Values Posted Automatically | CHAR | 1 | 0 | — | XANTW |
|  | `XAWBT` | Indicator: Different posting amount entered | CHAR | 1 | 0 | — | XAWBT |
|  | `LNSAN` | Sequence Number of Reversed Asset Line Items | NUMC | 5 | 0 | — | LNSAN |
|  | `ANUPD` | Indicator: Type of change to table | CHAR | 1 | 0 | — | ANUPD |
|  | `AUGLN` | Current Number of the Clearing Asset Line Item | NUMC | 5 | 0 | ANEK | AM_AUGLN |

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
