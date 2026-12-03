# FINOC_ORGLCHG — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table FINOC_ORGLCHG.

- **字段总数**: 10
- **主键字段**: 2
- **所属模块**: FI/CO 财务会计与管理会计
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `ORGL_CHANGE` | Organizational Change | CHAR | 10 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | — | MANDT |
| 🔑 | `ORGL_CHANGE` | Organizational Change | CHAR | 10 | 0 | — | FINOC_ORGL_CHANGE |
|  | `EFFECTIVE_DATE` | Organizational Change Effective Date | DATS | 8 | 0 | — | FINOC_EFFECTIVE_DATE |
|  | `PROCESSING_STATUS` | Organizational Change Processing Status | CHAR | 3 | 0 | — | FINOC_PROCESSING_STATUS |
|  | `LAST_ACTIVITY` | Organizational Change: Activity ID | NUMC | 5 | 0 | — | FINOC_ACTIVITY_ID |
|  | `CREATION_TIMESTAMP` | Organizational Change Creation Timestamp | DEC | 15 | 0 | — | FINOC_CREATION_TIMESTAMP |
|  | `CREATED_BY_USER` | Organizational Change Created by User | CHAR | 12 | 0 | — | FINOC_CREATED_BY_USER |
|  | `LAST_CHANGE_TIMESTAMP` | Organizational Change Last Change Timestamp | DEC | 15 | 0 | — | FINOC_LAST_CHANGE_TIMESTAMP |
|  | `LAST_CHANGED_BY_USER` | Organizational Change Last Changed by User | CHAR | 12 | 0 | — | FINOC_LAST_CHANGED_BY_USER |
|  | `DUMMY_FINOC_OCH_INCL_EEW_PS` | Custom Fields: Dummy for Use in Extension Includes | CHAR | 1 | 0 | — | CFD_DUMMY |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
