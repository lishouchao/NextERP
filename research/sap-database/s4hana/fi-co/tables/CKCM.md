# CKCM — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table CKCM.

- **字段总数**: 14
- **主键字段**: 2
- **所属模块**: FI/CO 财务会计与管理会计
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `MODEL` | Costing Model | CHAR | 10 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | — | MANDT |
| 🔑 | `MODEL` | Costing Model | CHAR | 10 | 0 | — | CK_COSTMODEL |
|  | `MODELCAT` | Costing Model: Model Type | CHAR | 4 | 0 | — | CKI_MODELCAT |
|  | `KOKRS` | Controlling Area | CHAR | 4 | 0 | * | KOKRS |
|  | `BZOBJ` | Reference Object | CHAR | 1 | 0 | TCK23 | CK_OBJ |
|  | `CFCAT` | Costing: Characteristic Storage Type | CHAR | 2 | 0 | — | CK_CHAR_FILE_CAT |
|  | `LOGIC` | Costing: Characteristic Logic | CHAR | 2 | 0 | — | CK_CHARACT_LOGIC |
|  | `TEMPLATE` | Template | CHAR | 10 | 0 | * | ABC_TEMPL |
|  | `TEMPLATE_CLASS` | Valid Environments | CHAR | 3 | 0 | * | ABC_CLASS |
|  | `UNAME_CREATE` | Costing Model: Created By | CHAR | 12 | 0 | — | CK_CMUSERNAME |
|  | `DATE_CREATE` | Costing Model: Date on Which Model Was Created | DATS | 8 | 0 | — | CK_CMDATE |
|  | `UNAME_CHANGE` | Costing Model: Name of Person Making Last Change | CHAR | 12 | 0 | — | CKCMUSER_CHANGE |
|  | `DATE_CHANGE` | Costing Model: Date of Last Change | DATS | 8 | 0 | — | CKCMDATE_CHANGE |
|  | `TIME_CHANGE` | Costing Model: Time of Last Change | TIMS | 6 | 0 | — | CKCMTIME_CHANGE |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `TCK23` | `BZOBJ` |
