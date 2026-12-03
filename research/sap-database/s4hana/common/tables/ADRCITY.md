# ADRCITY — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table ADRCITY.

- **字段总数**: 14
- **主键字段**: 3
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `CLIENT` | Client | CLNT | 3 |
| 2 | `COUNTRY` | Country/Region Key | CHAR | 3 |
| 3 | `CITY_CODE` | City Code for City/Street File | CHAR | 12 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `CLIENT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `COUNTRY` | Country/Region Key | CHAR | 3 | 0 | T005 | LAND1 |
| 🔑 | `CITY_CODE` | City Code for City/Street File | CHAR | 12 | 0 | — | CITY_CODE |
|  | `COUNTY_CODE` | County code for county | CHAR | 8 | 0 | — | AD_CNTYNUM |
|  | `TOWNSHIP_CODE` | Township code for Township | CHAR | 8 | 0 | — | AD_TWSHPNUM |
|  | `COMMU_CODE` | Municipality key | CHAR | 15 | 0 | — | COMMU_CODE |
|  | `FLAG_STRTS` | Flag: Street directory exists | CHAR | 1 | 0 | — | FLAG_STRTS |
|  | `REGION` | Region (State, Province, County) | CHAR | 3 | 0 | T005S | REGIO |
|  | `TIME_ZONE` | Address time zone | CHAR | 6 | 0 | * | AD_TZONE |
|  | `TAXJURCODE` | Tax Jurisdiction | CHAR | 15 | 0 | — | AD_TXJCD |
|  | `TRANSPZONE` | Transportation zone to or from which the goods are delivered | CHAR | 10 | 0 | * | LZONE |
|  | `DEF_LANGU` | Default language for city | LANG | 1 | 0 | * | DEF_LANGU |
|  | `REGIOGROUP` | Regional structure grouping | CHAR | 8 | 0 | * | REGIOGROUP |
|  | `CITY_CD_PS` | Coding of different postal city for City/Street file | CHAR | 12 | 0 | — | CITY_CD_PS |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `CLIENT` |
| `T005` | `COUNTRY` |
| `T005S` | `REGION` |
