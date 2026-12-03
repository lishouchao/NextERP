# ADRCITYPRT — SAP S/4HANA 表结构

> SAP table ADRCITYPRT has 4 primary key fields: CLIENT,COUNTRY,CITY_CODE,CITYP_CODE.

- **字段总数**: 7
- **主键字段**: 4
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `CLIENT` | Client | CLNT | 3 |
| 2 | `COUNTRY` | Country/Region Key | CHAR | 3 |
| 3 | `CITY_CODE` | City Code for City/Street File | CHAR | 12 |
| 4 | `CITYP_CODE` | District code for city and street file | CHAR | 8 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `CLIENT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `COUNTRY` | Country/Region Key | CHAR | 3 | 0 | T005 | LAND1 |
| 🔑 | `CITY_CODE` | City Code for City/Street File | CHAR | 12 | 0 | ADRCITY | CITY_CODE |
| 🔑 | `CITYP_CODE` | District code for city and street file | CHAR | 8 | 0 | — | CITYP_CODE |
|  | `POST_CODE` | Postal Code | CHAR | 10 | 0 | ADRPSTCODE | POST_CODE |
|  | `CITY_PART` | District | CHAR | 40 | 0 | — | AD_CITY2 |
|  | `COMMU_CODE` | Municipality key | CHAR | 15 | 0 | — | COMMU_CODE |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `ADRCITY` | `CITY_CODE` |
| `ADRPSTCODE` | `POST_CODE` |
| `T000` | `CLIENT` |
| `T005` | `COUNTRY` |
