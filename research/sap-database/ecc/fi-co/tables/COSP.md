# COSP — SAP ECC 表结构

- **字段总数**: 151
- **所属模块**: ECC fi-co
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `LEDNR` | Ledger for Controlling objects | LEDNR | — | CHAR | 2 | 0 |
| `OBJNR` | Object number | J_OBJNR | ONR00 | CHAR | 22 | 0 |
| `GJAHR` | Fiscal Year | GJAHR | — | NUMC | 4 | 0 |
| `WRTTP` | Value Type | CO_WRTTP | — | CHAR | 2 | 0 |
| `VERSN` | Version | VERSN | TKA09 | CHAR | 3 | 0 |
| `KSTAR` | Cost Element | KSTAR | CSKA | CHAR | 10 | 0 |
| `HRKFT` | CO key subnumber | CO_SUBKEY | — | CHAR | 14 | 0 |
| `VRGNG` | CO Business Transaction | CO_VORGANG | — | CHAR | 4 | 0 |
| `VBUND` | Company ID of trading partner | RASSC | T880 | CHAR | 6 | 0 |
| `PARGB` | Trading partner's business area | PARGB | TGSB | CHAR | 4 | 0 |
| `BEKNZ` | Debit/credit indicator | BEKNZ | — | CHAR | 1 | 0 |
| `TWAER` | Transaction Currency | TWAER | TCURC | CUKY | 5 | 0 |
| `PERBL` | Period block | PERBL | — | NUMC | 3 | 0 |
| `MEINH` | Unit of Measure | CO_MEINH | T006 | UNIT | 3 | 0 |
| `WTG001` | Total Value in Transaction Currency | WTGXXX | — | CURR | 15 | 2 |
| `WTG002` | Total Value in Transaction Currency | WTGXXX | — | CURR | 15 | 2 |
| `WTG003` | Total Value in Transaction Currency | WTGXXX | — | CURR | 15 | 2 |
| `WTG004` | Total Value in Transaction Currency | WTGXXX | — | CURR | 15 | 2 |
| `WTG005` | Total Value in Transaction Currency | WTGXXX | — | CURR | 15 | 2 |
| `WTG006` | Total Value in Transaction Currency | WTGXXX | — | CURR | 15 | 2 |
| `WTG007` | Total Value in Transaction Currency | WTGXXX | — | CURR | 15 | 2 |
| `WTG008` | Total Value in Transaction Currency | WTGXXX | — | CURR | 15 | 2 |
| `WTG009` | Total Value in Transaction Currency | WTGXXX | — | CURR | 15 | 2 |
| `WTG010` | Total Value in Transaction Currency | WTGXXX | — | CURR | 15 | 2 |
| `WTG011` | Total Value in Transaction Currency | WTGXXX | — | CURR | 15 | 2 |
| `WTG012` | Total Value in Transaction Currency | WTGXXX | — | CURR | 15 | 2 |
| `WTG013` | Total Value in Transaction Currency | WTGXXX | — | CURR | 15 | 2 |
| `WTG014` | Total Value in Transaction Currency | WTGXXX | — | CURR | 15 | 2 |
| `WTG015` | Total Value in Transaction Currency | WTGXXX | — | CURR | 15 | 2 |
| `WTG016` | Total Value in Transaction Currency | WTGXXX | — | CURR | 15 | 2 |
| `WOG001` | Total Value in Object Currency | WOGXXX | — | CURR | 15 | 2 |
| `WOG002` | Total Value in Object Currency | WOGXXX | — | CURR | 15 | 2 |
| `WOG003` | Total Value in Object Currency | WOGXXX | — | CURR | 15 | 2 |
| `WOG004` | Total Value in Object Currency | WOGXXX | — | CURR | 15 | 2 |
| `WOG005` | Total Value in Object Currency | WOGXXX | — | CURR | 15 | 2 |
| `WOG006` | Total Value in Object Currency | WOGXXX | — | CURR | 15 | 2 |
| `WOG007` | Total Value in Object Currency | WOGXXX | — | CURR | 15 | 2 |
| `WOG008` | Total Value in Object Currency | WOGXXX | — | CURR | 15 | 2 |
| `WOG009` | Total Value in Object Currency | WOGXXX | — | CURR | 15 | 2 |
| `WOG010` | Total Value in Object Currency | WOGXXX | — | CURR | 15 | 2 |
| `WOG011` | Total Value in Object Currency | WOGXXX | — | CURR | 15 | 2 |
| `WOG012` | Total Value in Object Currency | WOGXXX | — | CURR | 15 | 2 |
| `WOG013` | Total Value in Object Currency | WOGXXX | — | CURR | 15 | 2 |
| `WOG014` | Total Value in Object Currency | WOGXXX | — | CURR | 15 | 2 |
| `WOG015` | Total Value in Object Currency | WOGXXX | — | CURR | 15 | 2 |
| `WOG016` | Total Value in Object Currency | WOGXXX | — | CURR | 15 | 2 |
| `WKG001` | Total Value in Controlling Area Currency | WKGXXX | — | CURR | 15 | 2 |
| `WKG002` | Total Value in Controlling Area Currency | WKGXXX | — | CURR | 15 | 2 |
| `WKG003` | Total Value in Controlling Area Currency | WKGXXX | — | CURR | 15 | 2 |
| `WKG004` | Total Value in Controlling Area Currency | WKGXXX | — | CURR | 15 | 2 |
| `WKG005` | Total Value in Controlling Area Currency | WKGXXX | — | CURR | 15 | 2 |
| `WKG006` | Total Value in Controlling Area Currency | WKGXXX | — | CURR | 15 | 2 |
| `WKG007` | Total Value in Controlling Area Currency | WKGXXX | — | CURR | 15 | 2 |
| `WKG008` | Total Value in Controlling Area Currency | WKGXXX | — | CURR | 15 | 2 |
| `WKG009` | Total Value in Controlling Area Currency | WKGXXX | — | CURR | 15 | 2 |
| `WKG010` | Total Value in Controlling Area Currency | WKGXXX | — | CURR | 15 | 2 |
| `WKG011` | Total Value in Controlling Area Currency | WKGXXX | — | CURR | 15 | 2 |
| `WKG012` | Total Value in Controlling Area Currency | WKGXXX | — | CURR | 15 | 2 |
| `WKG013` | Total Value in Controlling Area Currency | WKGXXX | — | CURR | 15 | 2 |
| `WKG014` | Total Value in Controlling Area Currency | WKGXXX | — | CURR | 15 | 2 |
| `WKG015` | Total Value in Controlling Area Currency | WKGXXX | — | CURR | 15 | 2 |
| `WKG016` | Total Value in Controlling Area Currency | WKGXXX | — | CURR | 15 | 2 |
| `WKF001` | Fixed Value in Controlling Area Currency | WKFXXX | — | CURR | 15 | 2 |
| `WKF002` | Fixed Value in Controlling Area Currency | WKFXXX | — | CURR | 15 | 2 |
| `WKF003` | Fixed Value in Controlling Area Currency | WKFXXX | — | CURR | 15 | 2 |
| `WKF004` | Fixed Value in Controlling Area Currency | WKFXXX | — | CURR | 15 | 2 |
| `WKF005` | Fixed Value in Controlling Area Currency | WKFXXX | — | CURR | 15 | 2 |
| `WKF006` | Fixed Value in Controlling Area Currency | WKFXXX | — | CURR | 15 | 2 |
| `WKF007` | Fixed Value in Controlling Area Currency | WKFXXX | — | CURR | 15 | 2 |
| `WKF008` | Fixed Value in Controlling Area Currency | WKFXXX | — | CURR | 15 | 2 |
| `WKF009` | Fixed Value in Controlling Area Currency | WKFXXX | — | CURR | 15 | 2 |
| `WKF010` | Fixed Value in Controlling Area Currency | WKFXXX | — | CURR | 15 | 2 |
| `WKF011` | Fixed Value in Controlling Area Currency | WKFXXX | — | CURR | 15 | 2 |
| `WKF012` | Fixed Value in Controlling Area Currency | WKFXXX | — | CURR | 15 | 2 |
| `WKF013` | Fixed Value in Controlling Area Currency | WKFXXX | — | CURR | 15 | 2 |
| `WKF014` | Fixed Value in Controlling Area Currency | WKFXXX | — | CURR | 15 | 2 |
| `WKF015` | Fixed Value in Controlling Area Currency | WKFXXX | — | CURR | 15 | 2 |
| `WKF016` | Fixed Value in Controlling Area Currency | WKFXXX | — | CURR | 15 | 2 |
| `PAG001` | Total Price Variance in CO Area Currency | PAGXXX | — | CURR | 15 | 2 |
| `PAG002` | Total Price Variance in CO Area Currency | PAGXXX | — | CURR | 15 | 2 |
| `PAG003` | Total Price Variance in CO Area Currency | PAGXXX | — | CURR | 15 | 2 |
| `PAG004` | Total Price Variance in CO Area Currency | PAGXXX | — | CURR | 15 | 2 |
| `PAG005` | Total Price Variance in CO Area Currency | PAGXXX | — | CURR | 15 | 2 |
| `PAG006` | Total Price Variance in CO Area Currency | PAGXXX | — | CURR | 15 | 2 |
| `PAG007` | Total Price Variance in CO Area Currency | PAGXXX | — | CURR | 15 | 2 |
| `PAG008` | Total Price Variance in CO Area Currency | PAGXXX | — | CURR | 15 | 2 |
| `PAG009` | Total Price Variance in CO Area Currency | PAGXXX | — | CURR | 15 | 2 |
| `PAG010` | Total Price Variance in CO Area Currency | PAGXXX | — | CURR | 15 | 2 |
| `PAG011` | Total Price Variance in CO Area Currency | PAGXXX | — | CURR | 15 | 2 |
| `PAG012` | Total Price Variance in CO Area Currency | PAGXXX | — | CURR | 15 | 2 |
| `PAG013` | Total Price Variance in CO Area Currency | PAGXXX | — | CURR | 15 | 2 |
| `PAG014` | Total Price Variance in CO Area Currency | PAGXXX | — | CURR | 15 | 2 |
| `PAG015` | Total Price Variance in CO Area Currency | PAGXXX | — | CURR | 15 | 2 |
| `PAG016` | Total Price Variance in CO Area Currency | PAGXXX | — | CURR | 15 | 2 |
| `MEG001` | Total Quantity | MEGXXX | — | QUAN | 15 | 3 |
| `MEG002` | Total Quantity | MEGXXX | — | QUAN | 15 | 3 |
| `MEG003` | Total Quantity | MEGXXX | — | QUAN | 15 | 3 |
| `MEG004` | Total Quantity | MEGXXX | — | QUAN | 15 | 3 |
| `MEG005` | Total Quantity | MEGXXX | — | QUAN | 15 | 3 |
| `MEG006` | Total Quantity | MEGXXX | — | QUAN | 15 | 3 |
| `MEG007` | Total Quantity | MEGXXX | — | QUAN | 15 | 3 |
| `MEG008` | Total Quantity | MEGXXX | — | QUAN | 15 | 3 |
| `MEG009` | Total Quantity | MEGXXX | — | QUAN | 15 | 3 |
| `MEG010` | Total Quantity | MEGXXX | — | QUAN | 15 | 3 |
| `MEG011` | Total Quantity | MEGXXX | — | QUAN | 15 | 3 |
| `MEG012` | Total Quantity | MEGXXX | — | QUAN | 15 | 3 |
| `MEG013` | Total Quantity | MEGXXX | — | QUAN | 15 | 3 |
| `MEG014` | Total Quantity | MEGXXX | — | QUAN | 15 | 3 |
| `MEG015` | Total Quantity | MEGXXX | — | QUAN | 15 | 3 |
| `MEG016` | Total Quantity | MEGXXX | — | QUAN | 15 | 3 |
| `MEF001` | Fixed Quantity | MEFXXX | — | QUAN | 15 | 3 |
| `MEF002` | Fixed Quantity | MEFXXX | — | QUAN | 15 | 3 |
| `MEF003` | Fixed Quantity | MEFXXX | — | QUAN | 15 | 3 |
| `MEF004` | Fixed Quantity | MEFXXX | — | QUAN | 15 | 3 |
| `MEF005` | Fixed Quantity | MEFXXX | — | QUAN | 15 | 3 |
| `MEF006` | Fixed Quantity | MEFXXX | — | QUAN | 15 | 3 |
| `MEF007` | Fixed Quantity | MEFXXX | — | QUAN | 15 | 3 |
| `MEF008` | Fixed Quantity | MEFXXX | — | QUAN | 15 | 3 |
| `MEF009` | Fixed Quantity | MEFXXX | — | QUAN | 15 | 3 |
| `MEF010` | Fixed Quantity | MEFXXX | — | QUAN | 15 | 3 |
| `MEF011` | Fixed Quantity | MEFXXX | — | QUAN | 15 | 3 |
| `MEF012` | Fixed Quantity | MEFXXX | — | QUAN | 15 | 3 |
| `MEF013` | Fixed Quantity | MEFXXX | — | QUAN | 15 | 3 |
| `MEF014` | Fixed Quantity | MEFXXX | — | QUAN | 15 | 3 |
| `MEF015` | Fixed Quantity | MEFXXX | — | QUAN | 15 | 3 |
| `MEF016` | Fixed Quantity | MEFXXX | — | QUAN | 15 | 3 |
| `MUV001` | Quantities Incomplete | MUVXX | — | CHAR | 1 | 0 |
| `MUV002` | Quantities Incomplete | MUVXX | — | CHAR | 1 | 0 |
| `MUV003` | Quantities Incomplete | MUVXX | — | CHAR | 1 | 0 |
| `MUV004` | Quantities Incomplete | MUVXX | — | CHAR | 1 | 0 |
| `MUV005` | Quantities Incomplete | MUVXX | — | CHAR | 1 | 0 |
| `MUV006` | Quantities Incomplete | MUVXX | — | CHAR | 1 | 0 |
| `MUV007` | Quantities Incomplete | MUVXX | — | CHAR | 1 | 0 |
| `MUV008` | Quantities Incomplete | MUVXX | — | CHAR | 1 | 0 |
| `MUV009` | Quantities Incomplete | MUVXX | — | CHAR | 1 | 0 |
| `MUV010` | Quantities Incomplete | MUVXX | — | CHAR | 1 | 0 |
| `MUV011` | Quantities Incomplete | MUVXX | — | CHAR | 1 | 0 |
| `MUV012` | Quantities Incomplete | MUVXX | — | CHAR | 1 | 0 |
| `MUV013` | Quantities Incomplete | MUVXX | — | CHAR | 1 | 0 |
| `MUV014` | Quantities Incomplete | MUVXX | — | CHAR | 1 | 0 |
| `MUV015` | Quantities Incomplete | MUVXX | — | CHAR | 1 | 0 |
| `MUV016` | Quantities Incomplete | MUVXX | — | CHAR | 1 | 0 |
| `BELTP` | Debit type | BP_INOUT | — | NUMC | 1 | 0 |
| `TIMESTMP` | Time created (Greenwich Meantime) | RKE_HZSTMP | — | DEC | 16 | 0 |
| `BUKRS` | Company Code | BUKRS | — | CHAR | 4 | 0 |
| `FKBER` | Functional Area | FKBER | — | CHAR | 16 | 0 |
| `SEGMENT` | Segment for Segmental Reporting | FB_SEGMENT | FAGL_SEGM | CHAR | 10 | 0 |
| `GEBER` | Fund | FM_FUND | — | CHAR | 10 | 0 |
| `GRANT_NBR` | Grant | GM_GRANT_NBR | — | CHAR | 20 | 0 |
| `BUDGET_PD` | FM: Budget Period | FM_BUDGET_PERIOD | — | CHAR | 10 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `CSKA` | `KSTAR` |
| `FAGL_SEGM` | `SEGMENT` |
| `ONR00` | `OBJNR` |
| `T000` | `MANDT` |
| `T006` | `MEINH` |
| `T880` | `VBUND` |
| `TCURC` | `TWAER` |
| `TGSB` | `PARGB` |
| `TKA09` | `VERSN` |
