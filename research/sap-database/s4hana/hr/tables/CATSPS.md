# CATSPS — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table CATSPS.

- **字段总数**: 33
- **主键字段**: 3
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `COUNTER` | Counter for Records in Time Recording | CHAR | 12 |
| 3 | `STOKZ` | Indicator: Document was reversed | CHAR | 1 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | * | MANDT |
| 🔑 | `COUNTER` | Counter for Records in Time Recording | CHAR | 12 | 0 | — | CATSCOUNTE |
| 🔑 | `STOKZ` | Indicator: Document was reversed | CHAR | 1 | 0 | — | CO_STOKZ |
|  | `PERNR` | Personnel Number | NUMC | 8 | 0 | — | PERNR_D |
|  | `WORKDATE` | Date | DATS | 8 | 0 | — | CATSDATE |
|  | `RNPLNR` | Network number | CHAR | 12 | 0 | AUFK | NW_AUFNR |
|  | `RAUFPL` | Routing number of operations in the order | NUMC | 10 | 0 | — | CO_AUFPL |
|  | `RAPLZL` | General counter for order | NUMC | 8 | 0 | * | CO_APLZL |
|  | `KAPID` | Capacity ID | NUMC | 8 | 0 | * | KAPID |
|  | `SPLIT` | Split number | INT1 | 3 | 0 | — | CY_SPLIT |
|  | `ARBID` | Object ID | NUMC | 8 | 0 | — | OBJEKTID |
|  | `WERKS` | Plant | CHAR | 4 | 0 | * | WERKS_D |
|  | `CATSHOURS` | Hours | QUAN | 4 | 2 | — | CATSHOURS |
|  | `MEINH` | Unit of Measure for Display | UNIT | 3 | 0 | * | MEINH |
|  | `OFMNW` | Remaining work | QUAN | 7 | 1 | — | REMNW |
|  | `PEDD` | Forecast finish date of operation from confirmation | DATS | 8 | 0 | — | CO_PEDD |
|  | `LSTAR` | Activity Type | CHAR | 6 | 0 | * | LSTAR |
|  | `BEGUZ` | Start time | TIMS | 6 | 0 | — | CATSBEGUZ |
|  | `ENDUZ` | End time | TIMS | 6 | 0 | — | CATSENDUZ |
|  | `LTXA1` | Confirmation text | CHAR | 40 | 0 | — | CO_RTEXT |
|  | `AUERU` | Partial/Final Confirmation | CHAR | 1 | 0 | — | AUERU_VS |
|  | `BELNR` | Document no. | CHAR | 10 | 0 | — | CATSBELNR |
|  | `TRANSFER` | Data Transferred to the Target Component | CHAR | 1 | 0 | — | CATSTRANSF |
|  | `LGART` | Wage Type | CHAR | 4 | 0 | * | LGART |
|  | `PRICE` | Price in Transaction Currency | CURR | 11 | 2 | — | CATSPRICE |
|  | `TCURR` | Transaction Currency | CUKY | 5 | 0 | * | TWAER |
|  | `ERUZU` | Indicator: Partial confirmation | CHAR | 1 | 0 | — | ERUZU |
|  | `ERSDA` | Created On | DATS | 8 | 0 | — | ERSDA |
|  | `ERSTM` | Time of Entry | TIMS | 6 | 0 | — | CATS_CPUTM |
|  | `BEMOT` | Accounting Indicator | CHAR | 2 | 0 | * | BEMOT |
|  | `KOKRS` | Controlling Area | CHAR | 4 | 0 | * | KOKRS |
|  | `SKOSTL` | Sender Cost Center | CHAR | 10 | 0 | * | SKOSTL |
|  | `FM_SPLIT_FLG` | Line Is Result of Account Assignment Drilldown | CHAR | 1 | 0 | — | FMSP_SPLIT_RESULT_FLAG |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `AUFK` | `RNPLNR` |
