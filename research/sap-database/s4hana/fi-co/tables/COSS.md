# COSS — SAP S/4HANA 表结构

> SAP table COSS has 14 primary key fields: MANDT,LEDNR,OBJNR,GJAHR,WRTTP,VERSN,KSTAR,HRKFT,VRGNG,PAROB,USPOB,BEKNZ,TWAER,PERBL.

- **字段总数**: 167
- **主键字段**: 14
- **所属模块**: FI/CO 财务会计与管理会计
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `LEDNR` | Ledger for Controlling Objects | CHAR | 2 |
| 3 | `OBJNR` | Object number | CHAR | 22 |
| 4 | `GJAHR` | Fiscal Year | NUMC | 4 |
| 5 | `WRTTP` | Value Type | CHAR | 2 |
| 6 | `VERSN` | Version | CHAR | 3 |
| 7 | `KSTAR` | Cost Element | CHAR | 10 |
| 8 | `HRKFT` | CO key subnumber | CHAR | 14 |
| 9 | `VRGNG` | CO Business Transaction | CHAR | 4 |
| 10 | `PAROB` | Partner Object | CHAR | 22 |
| 11 | `USPOB` | Source Object (Cost Center/Activity Type) | CHAR | 22 |
| 12 | `BEKNZ` | Debit/credit indicator | CHAR | 1 |
| 13 | `TWAER` | Transaction Currency | CUKY | 5 |
| 14 | `PERBL` | Period Block | NUMC | 3 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `LEDNR` | Ledger for Controlling Objects | CHAR | 2 | 0 | — | LEDNR |
| 🔑 | `OBJNR` | Object number | CHAR | 22 | 0 | ONR00 | J_OBJNR |
| 🔑 | `GJAHR` | Fiscal Year | NUMC | 4 | 0 | — | GJAHR |
| 🔑 | `WRTTP` | Value Type | CHAR | 2 | 0 | — | CO_WRTTP |
| 🔑 | `VERSN` | Version | CHAR | 3 | 0 | TKA09 | VERSN |
| 🔑 | `KSTAR` | Cost Element | CHAR | 10 | 0 | CSKA | KSTAR |
| 🔑 | `HRKFT` | CO key subnumber | CHAR | 14 | 0 | — | CO_SUBKEY |
| 🔑 | `VRGNG` | CO Business Transaction | CHAR | 4 | 0 | — | CO_VORGANG |
| 🔑 | `PAROB` | Partner Object | CHAR | 22 | 0 | ONR00 | PAROB |
| 🔑 | `USPOB` | Source Object (Cost Center/Activity Type) | CHAR | 22 | 0 | ONR00 | USPOB |
| 🔑 | `BEKNZ` | Debit/credit indicator | CHAR | 1 | 0 | — | BEKNZ |
| 🔑 | `TWAER` | Transaction Currency | CUKY | 5 | 0 | TCURC | TWAER |
| 🔑 | `PERBL` | Period Block | NUMC | 3 | 0 | — | PERBL |
|  | `MEINH` | Unit of Measure | UNIT | 3 | 0 | T006 | CO_MEINH |
|  | `WTG001` | Total Value in Transaction Currency | CURR | 23 | 2 | — | WTGXXX |
|  | `WTG002` | Total Value in Transaction Currency | CURR | 23 | 2 | — | WTGXXX |
|  | `WTG003` | Total Value in Transaction Currency | CURR | 23 | 2 | — | WTGXXX |
|  | `WTG004` | Total Value in Transaction Currency | CURR | 23 | 2 | — | WTGXXX |
|  | `WTG005` | Total Value in Transaction Currency | CURR | 23 | 2 | — | WTGXXX |
|  | `WTG006` | Total Value in Transaction Currency | CURR | 23 | 2 | — | WTGXXX |
|  | `WTG007` | Total Value in Transaction Currency | CURR | 23 | 2 | — | WTGXXX |
|  | `WTG008` | Total Value in Transaction Currency | CURR | 23 | 2 | — | WTGXXX |
|  | `WTG009` | Total Value in Transaction Currency | CURR | 23 | 2 | — | WTGXXX |
|  | `WTG010` | Total Value in Transaction Currency | CURR | 23 | 2 | — | WTGXXX |
|  | `WTG011` | Total Value in Transaction Currency | CURR | 23 | 2 | — | WTGXXX |
|  | `WTG012` | Total Value in Transaction Currency | CURR | 23 | 2 | — | WTGXXX |
|  | `WTG013` | Total Value in Transaction Currency | CURR | 23 | 2 | — | WTGXXX |
|  | `WTG014` | Total Value in Transaction Currency | CURR | 23 | 2 | — | WTGXXX |
|  | `WTG015` | Total Value in Transaction Currency | CURR | 23 | 2 | — | WTGXXX |
|  | `WTG016` | Total Value in Transaction Currency | CURR | 23 | 2 | — | WTGXXX |
|  | `WOG001` | Total Value in Object Currency | CURR | 23 | 2 | — | WOGXXX |
|  | `WOG002` | Total Value in Object Currency | CURR | 23 | 2 | — | WOGXXX |
|  | `WOG003` | Total Value in Object Currency | CURR | 23 | 2 | — | WOGXXX |
|  | `WOG004` | Total Value in Object Currency | CURR | 23 | 2 | — | WOGXXX |
|  | `WOG005` | Total Value in Object Currency | CURR | 23 | 2 | — | WOGXXX |
|  | `WOG006` | Total Value in Object Currency | CURR | 23 | 2 | — | WOGXXX |
|  | `WOG007` | Total Value in Object Currency | CURR | 23 | 2 | — | WOGXXX |
|  | `WOG008` | Total Value in Object Currency | CURR | 23 | 2 | — | WOGXXX |
|  | `WOG009` | Total Value in Object Currency | CURR | 23 | 2 | — | WOGXXX |
|  | `WOG010` | Total Value in Object Currency | CURR | 23 | 2 | — | WOGXXX |
|  | `WOG011` | Total Value in Object Currency | CURR | 23 | 2 | — | WOGXXX |
|  | `WOG012` | Total Value in Object Currency | CURR | 23 | 2 | — | WOGXXX |
|  | `WOG013` | Total Value in Object Currency | CURR | 23 | 2 | — | WOGXXX |
|  | `WOG014` | Total Value in Object Currency | CURR | 23 | 2 | — | WOGXXX |
|  | `WOG015` | Total Value in Object Currency | CURR | 23 | 2 | — | WOGXXX |
|  | `WOG016` | Total Value in Object Currency | CURR | 23 | 2 | — | WOGXXX |
|  | `WKG001` | Total Value in Controlling Area Currency | CURR | 23 | 2 | — | WKGXXX |
|  | `WKG002` | Total Value in Controlling Area Currency | CURR | 23 | 2 | — | WKGXXX |
|  | `WKG003` | Total Value in Controlling Area Currency | CURR | 23 | 2 | — | WKGXXX |
|  | `WKG004` | Total Value in Controlling Area Currency | CURR | 23 | 2 | — | WKGXXX |
|  | `WKG005` | Total Value in Controlling Area Currency | CURR | 23 | 2 | — | WKGXXX |
|  | `WKG006` | Total Value in Controlling Area Currency | CURR | 23 | 2 | — | WKGXXX |
|  | `WKG007` | Total Value in Controlling Area Currency | CURR | 23 | 2 | — | WKGXXX |
|  | `WKG008` | Total Value in Controlling Area Currency | CURR | 23 | 2 | — | WKGXXX |
|  | `WKG009` | Total Value in Controlling Area Currency | CURR | 23 | 2 | — | WKGXXX |
|  | `WKG010` | Total Value in Controlling Area Currency | CURR | 23 | 2 | — | WKGXXX |
|  | `WKG011` | Total Value in Controlling Area Currency | CURR | 23 | 2 | — | WKGXXX |
|  | `WKG012` | Total Value in Controlling Area Currency | CURR | 23 | 2 | — | WKGXXX |
|  | `WKG013` | Total Value in Controlling Area Currency | CURR | 23 | 2 | — | WKGXXX |
|  | `WKG014` | Total Value in Controlling Area Currency | CURR | 23 | 2 | — | WKGXXX |
|  | `WKG015` | Total Value in Controlling Area Currency | CURR | 23 | 2 | — | WKGXXX |
|  | `WKG016` | Total Value in Controlling Area Currency | CURR | 23 | 2 | — | WKGXXX |
|  | `WKF001` | Fixed Value in Controlling Area Currency | CURR | 23 | 2 | — | WKFXXX |
|  | `WKF002` | Fixed Value in Controlling Area Currency | CURR | 23 | 2 | — | WKFXXX |
|  | `WKF003` | Fixed Value in Controlling Area Currency | CURR | 23 | 2 | — | WKFXXX |
|  | `WKF004` | Fixed Value in Controlling Area Currency | CURR | 23 | 2 | — | WKFXXX |
|  | `WKF005` | Fixed Value in Controlling Area Currency | CURR | 23 | 2 | — | WKFXXX |
|  | `WKF006` | Fixed Value in Controlling Area Currency | CURR | 23 | 2 | — | WKFXXX |
|  | `WKF007` | Fixed Value in Controlling Area Currency | CURR | 23 | 2 | — | WKFXXX |
|  | `WKF008` | Fixed Value in Controlling Area Currency | CURR | 23 | 2 | — | WKFXXX |
|  | `WKF009` | Fixed Value in Controlling Area Currency | CURR | 23 | 2 | — | WKFXXX |
|  | `WKF010` | Fixed Value in Controlling Area Currency | CURR | 23 | 2 | — | WKFXXX |
|  | `WKF011` | Fixed Value in Controlling Area Currency | CURR | 23 | 2 | — | WKFXXX |
|  | `WKF012` | Fixed Value in Controlling Area Currency | CURR | 23 | 2 | — | WKFXXX |
|  | `WKF013` | Fixed Value in Controlling Area Currency | CURR | 23 | 2 | — | WKFXXX |
|  | `WKF014` | Fixed Value in Controlling Area Currency | CURR | 23 | 2 | — | WKFXXX |
|  | `WKF015` | Fixed Value in Controlling Area Currency | CURR | 23 | 2 | — | WKFXXX |
|  | `WKF016` | Fixed Value in Controlling Area Currency | CURR | 23 | 2 | — | WKFXXX |
|  | `PAG001` | Total Price Variance in CO Area Currency | CURR | 23 | 2 | — | PAGXXX |
|  | `PAG002` | Total Price Variance in CO Area Currency | CURR | 23 | 2 | — | PAGXXX |
|  | `PAG003` | Total Price Variance in CO Area Currency | CURR | 23 | 2 | — | PAGXXX |
|  | `PAG004` | Total Price Variance in CO Area Currency | CURR | 23 | 2 | — | PAGXXX |
|  | `PAG005` | Total Price Variance in CO Area Currency | CURR | 23 | 2 | — | PAGXXX |
|  | `PAG006` | Total Price Variance in CO Area Currency | CURR | 23 | 2 | — | PAGXXX |
|  | `PAG007` | Total Price Variance in CO Area Currency | CURR | 23 | 2 | — | PAGXXX |
|  | `PAG008` | Total Price Variance in CO Area Currency | CURR | 23 | 2 | — | PAGXXX |
|  | `PAG009` | Total Price Variance in CO Area Currency | CURR | 23 | 2 | — | PAGXXX |
|  | `PAG010` | Total Price Variance in CO Area Currency | CURR | 23 | 2 | — | PAGXXX |
|  | `PAG011` | Total Price Variance in CO Area Currency | CURR | 23 | 2 | — | PAGXXX |
|  | `PAG012` | Total Price Variance in CO Area Currency | CURR | 23 | 2 | — | PAGXXX |
|  | `PAG013` | Total Price Variance in CO Area Currency | CURR | 23 | 2 | — | PAGXXX |
|  | `PAG014` | Total Price Variance in CO Area Currency | CURR | 23 | 2 | — | PAGXXX |
|  | `PAG015` | Total Price Variance in CO Area Currency | CURR | 23 | 2 | — | PAGXXX |
|  | `PAG016` | Total Price Variance in CO Area Currency | CURR | 23 | 2 | — | PAGXXX |
|  | `PAF001` | Fixed Price Variance in CO Area Currency | CURR | 23 | 2 | — | PAFXXX |
|  | `PAF002` | Fixed Price Variance in CO Area Currency | CURR | 23 | 2 | — | PAFXXX |
|  | `PAF003` | Fixed Price Variance in CO Area Currency | CURR | 23 | 2 | — | PAFXXX |
|  | `PAF004` | Fixed Price Variance in CO Area Currency | CURR | 23 | 2 | — | PAFXXX |
|  | `PAF005` | Fixed Price Variance in CO Area Currency | CURR | 23 | 2 | — | PAFXXX |
|  | `PAF006` | Fixed Price Variance in CO Area Currency | CURR | 23 | 2 | — | PAFXXX |
|  | `PAF007` | Fixed Price Variance in CO Area Currency | CURR | 23 | 2 | — | PAFXXX |
|  | `PAF008` | Fixed Price Variance in CO Area Currency | CURR | 23 | 2 | — | PAFXXX |
|  | `PAF009` | Fixed Price Variance in CO Area Currency | CURR | 23 | 2 | — | PAFXXX |
|  | `PAF010` | Fixed Price Variance in CO Area Currency | CURR | 23 | 2 | — | PAFXXX |
|  | `PAF011` | Fixed Price Variance in CO Area Currency | CURR | 23 | 2 | — | PAFXXX |
|  | `PAF012` | Fixed Price Variance in CO Area Currency | CURR | 23 | 2 | — | PAFXXX |
|  | `PAF013` | Fixed Price Variance in CO Area Currency | CURR | 23 | 2 | — | PAFXXX |
|  | `PAF014` | Fixed Price Variance in CO Area Currency | CURR | 23 | 2 | — | PAFXXX |
|  | `PAF015` | Fixed Price Variance in CO Area Currency | CURR | 23 | 2 | — | PAFXXX |
|  | `PAF016` | Fixed Price Variance in CO Area Currency | CURR | 23 | 2 | — | PAFXXX |
|  | `MEG001` | Total Quantity | QUAN | 15 | 3 | — | MEGXXX |
|  | `MEG002` | Total Quantity | QUAN | 15 | 3 | — | MEGXXX |
|  | `MEG003` | Total Quantity | QUAN | 15 | 3 | — | MEGXXX |
|  | `MEG004` | Total Quantity | QUAN | 15 | 3 | — | MEGXXX |
|  | `MEG005` | Total Quantity | QUAN | 15 | 3 | — | MEGXXX |
|  | `MEG006` | Total Quantity | QUAN | 15 | 3 | — | MEGXXX |
|  | `MEG007` | Total Quantity | QUAN | 15 | 3 | — | MEGXXX |
|  | `MEG008` | Total Quantity | QUAN | 15 | 3 | — | MEGXXX |
|  | `MEG009` | Total Quantity | QUAN | 15 | 3 | — | MEGXXX |
|  | `MEG010` | Total Quantity | QUAN | 15 | 3 | — | MEGXXX |
|  | `MEG011` | Total Quantity | QUAN | 15 | 3 | — | MEGXXX |
|  | `MEG012` | Total Quantity | QUAN | 15 | 3 | — | MEGXXX |
|  | `MEG013` | Total Quantity | QUAN | 15 | 3 | — | MEGXXX |
|  | `MEG014` | Total Quantity | QUAN | 15 | 3 | — | MEGXXX |
|  | `MEG015` | Total Quantity | QUAN | 15 | 3 | — | MEGXXX |
|  | `MEG016` | Total Quantity | QUAN | 15 | 3 | — | MEGXXX |
|  | `MEF001` | Fixed Quantity | QUAN | 15 | 3 | — | MEFXXX |
|  | `MEF002` | Fixed Quantity | QUAN | 15 | 3 | — | MEFXXX |
|  | `MEF003` | Fixed Quantity | QUAN | 15 | 3 | — | MEFXXX |
|  | `MEF004` | Fixed Quantity | QUAN | 15 | 3 | — | MEFXXX |
|  | `MEF005` | Fixed Quantity | QUAN | 15 | 3 | — | MEFXXX |
|  | `MEF006` | Fixed Quantity | QUAN | 15 | 3 | — | MEFXXX |
|  | `MEF007` | Fixed Quantity | QUAN | 15 | 3 | — | MEFXXX |
|  | `MEF008` | Fixed Quantity | QUAN | 15 | 3 | — | MEFXXX |
|  | `MEF009` | Fixed Quantity | QUAN | 15 | 3 | — | MEFXXX |
|  | `MEF010` | Fixed Quantity | QUAN | 15 | 3 | — | MEFXXX |
|  | `MEF011` | Fixed Quantity | QUAN | 15 | 3 | — | MEFXXX |
|  | `MEF012` | Fixed Quantity | QUAN | 15 | 3 | — | MEFXXX |
|  | `MEF013` | Fixed Quantity | QUAN | 15 | 3 | — | MEFXXX |
|  | `MEF014` | Fixed Quantity | QUAN | 15 | 3 | — | MEFXXX |
|  | `MEF015` | Fixed Quantity | QUAN | 15 | 3 | — | MEFXXX |
|  | `MEF016` | Fixed Quantity | QUAN | 15 | 3 | — | MEFXXX |
|  | `MUV001` | Quantities Incomplete | CHAR | 1 | 0 | — | MUVXX |
|  | `MUV002` | Quantities Incomplete | CHAR | 1 | 0 | — | MUVXX |
|  | `MUV003` | Quantities Incomplete | CHAR | 1 | 0 | — | MUVXX |
|  | `MUV004` | Quantities Incomplete | CHAR | 1 | 0 | — | MUVXX |
|  | `MUV005` | Quantities Incomplete | CHAR | 1 | 0 | — | MUVXX |
|  | `MUV006` | Quantities Incomplete | CHAR | 1 | 0 | — | MUVXX |
|  | `MUV007` | Quantities Incomplete | CHAR | 1 | 0 | — | MUVXX |
|  | `MUV008` | Quantities Incomplete | CHAR | 1 | 0 | — | MUVXX |
|  | `MUV009` | Quantities Incomplete | CHAR | 1 | 0 | — | MUVXX |
|  | `MUV010` | Quantities Incomplete | CHAR | 1 | 0 | — | MUVXX |
|  | `MUV011` | Quantities Incomplete | CHAR | 1 | 0 | — | MUVXX |
|  | `MUV012` | Quantities Incomplete | CHAR | 1 | 0 | — | MUVXX |
|  | `MUV013` | Quantities Incomplete | CHAR | 1 | 0 | — | MUVXX |
|  | `MUV014` | Quantities Incomplete | CHAR | 1 | 0 | — | MUVXX |
|  | `MUV015` | Quantities Incomplete | CHAR | 1 | 0 | — | MUVXX |
|  | `MUV016` | Quantities Incomplete | CHAR | 1 | 0 | — | MUVXX |
|  | `BELTP` | Debit Type | NUMC | 1 | 0 | — | BP_INOUT |
|  | `TIMESTMP` | Time created (Greenwich Meantime) | DEC | 16 | 0 | — | RKE_HZSTMP |
|  | `BUKRS` | Company Code | CHAR | 4 | 0 | — | BUKRS |
|  | `FKBER` | Functional Area | CHAR | 16 | 0 | — | FKBER |
|  | `SEGMENT` | Segment for Segmental Reporting | CHAR | 10 | 0 | FAGL_SEGM | FB_SEGMENT |
|  | `GEBER` | Fund | CHAR | 10 | 0 | — | FM_FUND |
|  | `GRANT_NBR` | Grant | CHAR | 20 | 0 | — | GM_GRANT_NBR |
|  | `BUDGET_PD` | Budget Period | CHAR | 10 | 0 | — | FM_BUDGET_PERIOD |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `ONR00` | `OBJNR`, `PAROB`, `USPOB` |
| `CSKA` | `KSTAR` |
| `FAGL_SEGM` | `SEGMENT` |
| `T000` | `MANDT` |
| `T006` | `MEINH` |
| `TCURC` | `TWAER` |
| `TKA09` | `VERSN` |
