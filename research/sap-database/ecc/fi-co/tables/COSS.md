# COSS — SAP ECC 表结构

- **字段总数**: 64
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
| `PAROB` | Partner Object | PAROB | ONR00 | CHAR | 22 | 0 |
| `USPOB` | Source Object (Cost Center/Activity Type) | USPOB | ONR00 | CHAR | 22 | 0 |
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

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `ONR00` | `OBJNR`, `PAROB`, `USPOB` |
| `CSKA` | `KSTAR` |
| `T000` | `MANDT` |
| `T006` | `MEINH` |
| `TCURC` | `TWAER` |
| `TKA09` | `VERSN` |
