# KONV — SAP S/4HANA 表结构

> SAP table KONV has 5 primary key fields: MANDT,KNUMV,KPOSN,STUNR,ZAEHK.

- **字段总数**: 72
- **主键字段**: 5
- **所属模块**: SD 销售与分销
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `KNUMV` | Number of the Document Condition | CHAR | 10 |
| 3 | `KPOSN` | Condition item number | NUMC | 6 |
| 4 | `STUNR` | Step Number | NUMC | 3 |
| 5 | `ZAEHK` | Condition Counter | NUMC | 3 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `KNUMV` | Number of the Document Condition | CHAR | 10 | 0 | — | KNUMV |
| 🔑 | `KPOSN` | Condition item number | NUMC | 6 | 0 | — | KPOSN |
| 🔑 | `STUNR` | Step Number | NUMC | 3 | 0 | — | STUNR |
| 🔑 | `ZAEHK` | Condition Counter | NUMC | 3 | 0 | — | DZAEHK |
|  | `KAPPL` | Application | CHAR | 2 | 0 | T681A | KAPPL |
|  | `KSCHL` | Condition Type | CHAR | 4 | 0 | — | KSCHA |
|  | `KDATU` | Condition Pricing Date | DATS | 8 | 0 | — | KDATU |
|  | `KRECH` | Calculation Type for Condition | CHAR | 1 | 0 | — | KRECH |
|  | `KAWRT` | Condition Basis | CURR | 15 | 2 | — | KAWRT |
|  | `KBETR` | Condition Amount or Percentage | CURR | 11 | 2 | — | KBETR |
|  | `WAERS` | Currency Key | CUKY | 5 | 0 | TCURC | WAERS |
|  | `KKURS` | Condition exchange rate for conversion to local currency | DEC | 9 | 5 | — | KKURS |
|  | `KPEIN` | Condition Pricing Unit | DEC | 5 | 0 | — | KPEIN |
|  | `KMEIN` | Condition Unit in the Document | UNIT | 3 | 0 | T006 | KVMEI |
|  | `KUMZA` | Numerator for converting condition units to base units | DEC | 5 | 0 | — | KUMZA |
|  | `KUMNE` | Denominator for converting condition units to base units | DEC | 5 | 0 | — | KUMNE |
|  | `KNTYP` | Condition Category (Examples: Tax, Freight, Price, Cost) | CHAR | 1 | 0 | — | KNTYP |
|  | `KSTAT` | Condition is used for statistics | CHAR | 1 | 0 | — | KSTAT |
|  | `KNPRS` | Scale Type | CHAR | 1 | 0 | — | STFKZ |
|  | `KRUEK` | Condition is Relevant for Accrual  (e.g. Freight) | CHAR | 1 | 0 | — | KRUEK |
|  | `KRELI` | Condition for Invoice List | CHAR | 1 | 0 | — | KRELI |
|  | `KHERK` | Origin of the Condition | CHAR | 1 | 0 | — | KHERK |
|  | `KGRPE` | Group Condition | CHAR | 1 | 0 | — | KGRPE |
|  | `KOUPD` | Condition Update | CHAR | 1 | 0 | — | KOUPD |
|  | `KOLNR` | Access sequence - Access number | NUMC | 3 | 0 | — | KOLNR |
|  | `KNUMH` | Number of the Condition Record | CHAR | 10 | 0 | — | KNUMH |
|  | `KOPOS` | Sequential number of the condition | NUMC | 2 | 0 | — | KOPOS |
|  | `KVSL1` | Account Key | CHAR | 3 | 0 | T687 | KVSL1 |
|  | `SAKN1` | G/L Account Number | CHAR | 10 | 0 | SKA1 | SAKNR |
|  | `MWSK1` | Tax on sales/purchases code | CHAR | 2 | 0 | — | MWSKZ |
|  | `KVSL2` | Account Key - Accruals / Provisions | CHAR | 3 | 0 | T687 | KVSL2 |
|  | `SAKN2` | Number of Accruals Account | CHAR | 10 | 0 | SKA1 | SAKNR_ACCR |
|  | `MWSK2` | Withholding Tax Code | CHAR | 2 | 0 | — | WT_WITHCD |
|  | `LIFNR` | Account Number of Supplier | CHAR | 10 | 0 | LFA1 | LIFNR |
|  | `KUNNR` | Customer number (rebate recipient) | CHAR | 10 | 0 | KNA1 | KUNNR_KO |
|  | `KDIFF` | Rounding-Off Difference of the Condition | CURR | 5 | 2 | — | KDIFF |
|  | `KWERT` | Condition Value | CURR | 13 | 2 | — | KWERT |
|  | `KSTEU` | Condition Control | CHAR | 1 | 0 | — | KSTEU |
|  | `KINAK` | Condition is Inactive | CHAR | 1 | 0 | — | KINAK |
|  | `KOAID` | Condition Class | CHAR | 1 | 0 | — | KOAID |
|  | `ZAEKO` | Condition counter for (header conditions) | NUMC | 3 | 0 | — | DZAEKO |
|  | `KMXAW` | Indicator for Maximum Condition Basis Value | CHAR | 1 | 0 | — | KMXAW |
|  | `KMXWR` | Indicator for Maximum Condition Amount | CHAR | 1 | 0 | — | KMXWR |
|  | `KFAKTOR` | Factor for Condition Base Value | FLTP | 16 | 16 | — | KFAKTOR |
|  | `KDUPL` | Structure Condition | CHAR | 1 | 0 | — | KDUPL |
|  | `KFAKTOR1` | Factor for Condition Basis (Period) | FLTP | 16 | 16 | — | KFAKTOR1 |
|  | `KZBZG` | Scale Base Type | CHAR | 1 | 0 | — | KZBZG |
|  | `KSTBS` | Scale Base Value of the Condition | CURR | 15 | 2 | — | KSTBS |
|  | `KONMS` | Condition Scale Unit of Measure | UNIT | 3 | 0 | T006 | KONMS |
|  | `KONWS` | Scale Currency | CUKY | 5 | 0 | TCURC | KONWS |
|  | `KAWRT_K` | Condition Basis | CURR | 15 | 2 | — | KAWRT |
|  | `KWAEH` | Condition Currency (for Cumulation Fields) | CUKY | 5 | 0 | — | KWAEH |
|  | `KWERT_K` | Condition Value | CURR | 13 | 2 | — | KWERT |
|  | `KFKIV` | Condition for Intercompany Billing | CHAR | 1 | 0 | — | KFKIV |
|  | `KVARC` | Condition Used for Variant Configuration | CHAR | 1 | 0 | — | KVARC |
|  | `KMPRS` | Condition Changed Manually | CHAR | 1 | 0 | — | KMPRS |
|  | `PRSQU` | Price Source | CHAR | 1 | 0 | — | PRSQU1 |
|  | `VARCOND` | Variant Condition Key | CHAR | 26 | 0 | — | VARCOND |
|  | `STUFE` | Level (in multi-level BOM explosions) | DEC | 2 | 0 | — | HISTU |
|  | `WEGXX` | Path (for multi-level BOM explosions) | DEC | 4 | 0 | — | WEGXX |
|  | `KTREL` | Relevance for Account Assignment | CHAR | 1 | 0 | — | KTREL |
|  | `MDFLG` | Indicator: Matrix Maintenance | CHAR | 1 | 0 | — | MDFLG |
|  | `TXJLV` | Tax jurisdiction code level | CHAR | 1 | 0 | — | TXJCD_LEVEL |
|  | `KBFLAG` | Bit encrypted flags in Pricing | RAW | 2 | 0 | — | KBFLAG |
|  | `KOLNR3` | OBSOLETE - DO NOT USE (exists for technical reasons only) | NUMC | 3 | 0 | — | KOLNR_INOPERATIVE |
|  | `CPF_GUID` | Identifier of CPF Formula in Document | CHAR | 32 | 0 | — | CPF_GUID |
|  | `KAQTY` | Adjusted Quantity | DEC | 31 | 14 | — | KAQTY |
|  | `VAL_ZERO` | Process Conditions with Value Equal to Zero | CHAR | 1 | 0 | — | VAL_ZERO |
|  | `IS_ACCT_DETN_RELEVANT` | Statistical and Relevant for Account Determination | CHAR | 1 | 0 | — | IS_ACCT_DETN_RELEVANT |
|  | `TAX_COUNTRY` | Tax Reporting Country/Region | CHAR | 3 | 0 | — | FOT_TAX_COUNTRY |
|  | `COMMON_SUPPL_DATA` | Common Supplementary Data Indicator | CHAR | 1 | 0 | — | COMMON_SUPPL_DATA |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `SKA1` | `SAKN1`, `SAKN2` |
| `T006` | `KMEIN`, `KONMS` |
| `T687` | `KVSL1`, `KVSL2` |
| `TCURC` | `WAERS`, `KONWS` |
| `KNA1` | `KUNNR` |
| `LFA1` | `LIFNR` |
| `T000` | `MANDT` |
| `T681A` | `KAPPL` |
