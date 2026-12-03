# GLT0 — SAP ECC 表结构

- **字段总数**: 59
- **所属模块**: ECC fi-co
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `RCLNT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `RLDNR` | Ledger | RLDNR | T881 | CHAR | 2 | 0 |
| `RRCTY` | Record Type | RRCTY | — | CHAR | 1 | 0 |
| `RVERS` | Version | RVERS | T894 | CHAR | 3 | 0 |
| `BUKRS` | Company Code | BUKRS | T001 | CHAR | 4 | 0 |
| `RYEAR` | Fiscal Year | GJAHR | — | NUMC | 4 | 0 |
| `RACCT` | Account Number | RACCT | — | CHAR | 10 | 0 |
| `RBUSA` | Business Area | GSBER | TGSB | CHAR | 4 | 0 |
| `RTCUR` | Currency Key | RTCUR | TCURC | CUKY | 5 | 0 |
| `DRCRK` | Debit/Credit Indicator | SHKZG | — | CHAR | 1 | 0 |
| `RPMAX` | Period | RPMAX | — | NUMC | 3 | 0 |
| `TSLVT` | Balance carried forward in transaction currency | TSLVT | — | CURR | 15 | 2 |
| `TSL01` | Total transactions of the period in transaction currency | TSLXX | — | CURR | 15 | 2 |
| `TSL02` | Total transactions of the period in transaction currency | TSLXX | — | CURR | 15 | 2 |
| `TSL03` | Total transactions of the period in transaction currency | TSLXX | — | CURR | 15 | 2 |
| `TSL04` | Total transactions of the period in transaction currency | TSLXX | — | CURR | 15 | 2 |
| `TSL05` | Total transactions of the period in transaction currency | TSLXX | — | CURR | 15 | 2 |
| `TSL06` | Total transactions of the period in transaction currency | TSLXX | — | CURR | 15 | 2 |
| `TSL07` | Total transactions of the period in transaction currency | TSLXX | — | CURR | 15 | 2 |
| `TSL08` | Total transactions of the period in transaction currency | TSLXX | — | CURR | 15 | 2 |
| `TSL09` | Total transactions of the period in transaction currency | TSLXX | — | CURR | 15 | 2 |
| `TSL10` | Total transactions of the period in transaction currency | TSLXX | — | CURR | 15 | 2 |
| `TSL11` | Total transactions of the period in transaction currency | TSLXX | — | CURR | 15 | 2 |
| `TSL12` | Total transactions of the period in transaction currency | TSLXX | — | CURR | 15 | 2 |
| `TSL13` | Total transactions of the period in transaction currency | TSLXX | — | CURR | 15 | 2 |
| `TSL14` | Total transactions of the period in transaction currency | TSLXX | — | CURR | 15 | 2 |
| `TSL15` | Total transactions of the period in transaction currency | TSLXX | — | CURR | 15 | 2 |
| `TSL16` | Total transactions of the period in transaction currency | TSLXX | — | CURR | 15 | 2 |
| `HSLVT` | Balance carried forward in local currency (currency 2) | HSLVT | — | CURR | 15 | 2 |
| `HSL01` | Total transactions in the period in local currency (curr 2) | HSLXX | — | CURR | 15 | 2 |
| `HSL02` | Total transactions in the period in local currency (curr 2) | HSLXX | — | CURR | 15 | 2 |
| `HSL03` | Total transactions in the period in local currency (curr 2) | HSLXX | — | CURR | 15 | 2 |
| `HSL04` | Total transactions in the period in local currency (curr 2) | HSLXX | — | CURR | 15 | 2 |
| `HSL05` | Total transactions in the period in local currency (curr 2) | HSLXX | — | CURR | 15 | 2 |
| `HSL06` | Total transactions in the period in local currency (curr 2) | HSLXX | — | CURR | 15 | 2 |
| `HSL07` | Total transactions in the period in local currency (curr 2) | HSLXX | — | CURR | 15 | 2 |
| `HSL08` | Total transactions in the period in local currency (curr 2) | HSLXX | — | CURR | 15 | 2 |
| `HSL09` | Total transactions in the period in local currency (curr 2) | HSLXX | — | CURR | 15 | 2 |
| `HSL10` | Total transactions in the period in local currency (curr 2) | HSLXX | — | CURR | 15 | 2 |
| `HSL11` | Total transactions in the period in local currency (curr 2) | HSLXX | — | CURR | 15 | 2 |
| `HSL12` | Total transactions in the period in local currency (curr 2) | HSLXX | — | CURR | 15 | 2 |
| `HSL13` | Total transactions in the period in local currency (curr 2) | HSLXX | — | CURR | 15 | 2 |
| `HSL14` | Total transactions in the period in local currency (curr 2) | HSLXX | — | CURR | 15 | 2 |
| `HSL15` | Total transactions in the period in local currency (curr 2) | HSLXX | — | CURR | 15 | 2 |
| `HSL16` | Total transactions in the period in local currency (curr 2) | HSLXX | — | CURR | 15 | 2 |
| `CSPRED` | Distribution key for currency amounts | CSPRED | T821S | CHAR | 4 | 0 |
| `KSLVT` | Balance carried forward in group currency (currency 3) | KSLVT | — | CURR | 15 | 2 |
| `KSL01` | Total transactions in the period in group currency (curr 3) | KSLXX | — | CURR | 15 | 2 |
| `KSL02` | Total transactions in the period in group currency (curr 3) | KSLXX | — | CURR | 15 | 2 |
| `KSL03` | Total transactions in the period in group currency (curr 3) | KSLXX | — | CURR | 15 | 2 |
| `KSL04` | Total transactions in the period in group currency (curr 3) | KSLXX | — | CURR | 15 | 2 |
| `KSL05` | Total transactions in the period in group currency (curr 3) | KSLXX | — | CURR | 15 | 2 |
| `KSL06` | Total transactions in the period in group currency (curr 3) | KSLXX | — | CURR | 15 | 2 |
| `KSL07` | Total transactions in the period in group currency (curr 3) | KSLXX | — | CURR | 15 | 2 |
| `KSL08` | Total transactions in the period in group currency (curr 3) | KSLXX | — | CURR | 15 | 2 |
| `KSL09` | Total transactions in the period in group currency (curr 3) | KSLXX | — | CURR | 15 | 2 |
| `KSL10` | Total transactions in the period in group currency (curr 3) | KSLXX | — | CURR | 15 | 2 |
| `KSL11` | Total transactions in the period in group currency (curr 3) | KSLXX | — | CURR | 15 | 2 |
| `KSL12` | Total transactions in the period in group currency (curr 3) | KSLXX | — | CURR | 15 | 2 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `RCLNT` |
| `T001` | `BUKRS` |
| `T821S` | `CSPRED` |
| `T881` | `RLDNR` |
| `T894` | `RVERS` |
| `TCURC` | `RTCUR` |
| `TGSB` | `RBUSA` |
