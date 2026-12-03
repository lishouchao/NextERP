# TCURV — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table TCURV.

- **字段总数**: 10
- **主键字段**: 2
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `KURST` | Exchange Rate Type | CHAR | 4 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `KURST` | Exchange Rate Type | CHAR | 4 | 0 | — | KURST_CURR |
|  | `XINVR` | Indicator: Calculation allowed with inverted exchange rate ? | CHAR | 1 | 0 | — | XINVR_CURV |
|  | `BWAER` | Reference currency for currency translation | CUKY | 5 | 0 | TCURC | BWAER_CURV |
|  | `XBWRL` | Ind.: Base curr. is "from" curr. in the exchange rate table | CHAR | 1 | 0 | — | XBWRL_CURV |
|  | `GKUZU` | Exch. rate type of av. rate used to determine buying rate | CHAR | 4 | 0 | TCURV | GKUZU_CUR |
|  | `BKUZU` | Exch.rate type of av. rate used to determine selling rate | CHAR | 4 | 0 | TCURV | BKUZU_CUR |
|  | `XFIXD` | Indicator: Exchange rate type uses fixed exchange rates | CHAR | 1 | 0 | — | XFIXD_CURV |
|  | `XEURO` | Indicator: Exchange rate type uses special translation model | CHAR | 1 | 0 | — | XEURO_CURV |
|  | `XNORL` | Exchange Rates Without 11 Decimal Places | CHAR | 1 | 0 | — | XNORL |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `TCURV` | `GKUZU`, `BKUZU` |
| `T000` | `MANDT` |
| `TCURC` | `BWAER` |
