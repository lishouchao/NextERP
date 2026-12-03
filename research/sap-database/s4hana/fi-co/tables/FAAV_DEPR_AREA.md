# FAAV_DEPR_AREA — SAP S/4HANA 表结构

> SAP table FAAV_DEPR_AREA has 3 primary key fields: MANDT,COMP_CODE,DEPR_AREA.

- **字段总数**: 6
- **主键字段**: 3
- **所属模块**: FI/CO 财务会计与管理会计
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `COMP_CODE` | Company Code | CHAR | 4 |
| 3 | `DEPR_AREA` | Depreciation Area Real or Derived | NUMC | 2 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `COMP_CODE` | Company Code | CHAR | 4 | 0 | T001 | BUKRS |
| 🔑 | `DEPR_AREA` | Depreciation Area Real or Derived | NUMC | 2 | 0 | — | AFABER |
|  | `AFABER` | Depreciation Area Real or Derived | NUMC | 2 | 0 | — | AFABER |
|  | `AFAPL` | Chart of Depreciaton for Asset Valuation | CHAR | 4 | 0 | T096 | AFAPL |
|  | `DESCRIPTION_SHORT` | Short Name for Depreciation Area | CHAR | 12 | 0 | — | AFBKTX |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T001` | `COMP_CODE` |
| `T096` | `AFAPL` |
