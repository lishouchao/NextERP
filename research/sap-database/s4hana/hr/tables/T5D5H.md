# T5D5H — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T5D5H.

- **字段总数**: 9
- **主键字段**: 3
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `STMOD` | Supplementary Pension: Tax Model | CHAR | 2 |
| 3 | `ENDDA` | End Date | DATS | 8 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | * | MANDT |
| 🔑 | `STMOD` | Supplementary Pension: Tax Model | CHAR | 2 | 0 | — | P01P_ZVSTEU |
| 🔑 | `ENDDA` | End Date | DATS | 8 | 0 | — | ENDDA |
|  | `BEGDA` | Start Date | DATS | 8 | 0 | — | BEGDA |
|  | `STVER` | Tax Indicator | CHAR | 1 | 0 | — | PAUST |
|  | `MOPAS` | Maximum Amount of Monthly Flat-Rate Tax | CURR | 5 | 2 | — | MOPAS |
|  | `JAPAS` | Maximum Annual Amount of Flat-Rate Tax | CURR | 7 | 2 | — | JAPAS |
|  | `STVMJ` | Indicator: Tax Procedure Monthly or Annually | CHAR | 1 | 0 | — | STVMJ |
|  | `STFMJ` | Tax-Free Quota, Section 3, No. 56 EStG Monthly/Annually | CHAR | 1 | 0 | — | P01P_STFMJ |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
