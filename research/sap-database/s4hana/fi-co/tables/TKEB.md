# TKEB — SAP S/4HANA 表结构

> SAP table TKEB has 2 primary key fields: MANDT,ERKRS.

- **字段总数**: 20
- **主键字段**: 2
- **所属模块**: FI/CO 财务会计与管理会计
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `ERKRS` | Operating concern | CHAR | 4 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `ERKRS` | Operating concern | CHAR | 4 | 0 | — | ERKRS |
|  | `SAPRL` | SAP release when last generated | CHAR | 4 | 0 | — | RKE_SAPRL |
|  | `PVERS` | Program Version | NUMC | 3 | 0 | — | RKE_PVERS |
|  | `HITYP` | Customer hierarchy type | CHAR | 1 | 0 | THIT | HITYP_KH |
|  | `WAERS` | Operating concern currency | CUKY | 5 | 0 | TCURC | RKE_WAERS |
|  | `PERIV` | Fiscal Year Variant | CHAR | 2 | 0 | T009 | PERIV |
|  | `PERFLAG` | Period-type indicator | CHAR | 1 | 0 | — | PERFLAG |
|  | `PERIV2` | Fiscal year variant for alternative period type | CHAR | 2 | 0 | T009 | PERIV2 |
|  | `PERFLAG2` | Alternative period type indicator | CHAR | 1 | 0 | — | PERFLAG2 |
|  | `USEPER2I` | Indicator: Update actual data in the second period type | CHAR | 1 | 0 | — | USEPER2I |
|  | `USEPER2P` | Indicator: Update plan data in the 2nd period type | CHAR | 1 | 0 | — | USEPER2P |
|  | `TIMESTMP` | Start time for reading data | DEC | 16 | 0 | — | RKE_DBSTMP |
|  | `ALEACT` | CO-PA Distribution: Active indicator | CHAR | 1 | 0 | — | RKE_ALEACT |
|  | `CHAR_CHECK` | Consistency Check for Characteristic Values | CHAR | 1 | 0 | — | RKE_CHAR_CHECK |
|  | `CRERL` | SAP Release in which the operating concern was created | CHAR | 4 | 0 | — | RKE_CRERL |
|  | `CREDA` | Date operating concern was created | DATS | 8 | 0 | — | RKE_CREDA |
|  | `UPDATE_MODE` | Update Mode | CHAR | 1 | 0 | — | KEPSL_UPD_MODE |
|  | `NO_CE3` | General Flag | CHAR | 1 | 0 | — | FLAG |
|  | `ALEACT_CPA` | Activity Indicator Distribution of Combined CO-PA | CHAR | 1 | 0 | — | RKE_ALEACT_CPA |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T009` | `PERIV`, `PERIV2` |
| `T000` | `MANDT` |
| `TCURC` | `WAERS` |
| `THIT` | `HITYP` |
