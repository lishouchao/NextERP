# CRMC_ORGPROF — SAP S/4HANA 表结构

> SAP table CRMC_ORGPROF has 3 primary key fields: CLIENT,ORG_PROFILID,SCENARIO.

- **字段总数**: 16
- **主键字段**: 3
- **所属模块**: PP 生产计划
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `CLIENT` | Client | CLNT | 3 |
| 2 | `ORG_PROFILID` | Organizational Data Profile | CHAR | 12 |
| 3 | `SCENARIO` | General Attribute Maintenance: Application Scenario | CHAR | 8 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `CLIENT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `ORG_PROFILID` | Organizational Data Profile | CHAR | 12 | 0 | — | CRMT_ORG_PROFILID |
| 🔑 | `SCENARIO` | General Attribute Maintenance: Application Scenario | CHAR | 8 | 0 | T77OMATTSC | OM_ATTRSCN |
|  | `OBJTYP_ROL_OE` | Object Type | CHAR | 2 | 0 | T778O | OTYPE |
|  | `ORG_ROL_OE` | Determination Rule: Org.Data Model | NUMC | 8 | 0 | HRSOBJECT | CRMT_ORGPROF_ROL_1 |
|  | `OBJTYP_ROL_RESP` | Object Type | CHAR | 2 | 0 | T778O | OTYPE |
|  | `ORG_ROL_RESP` | Responsibilities Determin. Rule | NUMC | 8 | 0 | HRSOBJECT | CRMT_ORGPROF_ROL_2 |
|  | `OBL_SALESORG` | Sales Organization is Obligatory | CHAR | 1 | 0 | — | CRMT_FC_O_SALESORG |
|  | `OBL_DISTCHAN` | Distribution Channel is Obligatory | CHAR | 1 | 0 | — | CRMT_FC_O_DISTCHAN |
|  | `OBL_DIVISION` | Division is Obligatory | CHAR | 1 | 0 | — | CRMT_FC_O_DIVISION |
|  | `OBL_SALESOFFICE` | Sales Office is Obligatory | CHAR | 1 | 0 | — | CRMT_FC_O_SALESOFFICE |
|  | `OBL_SALESGROUP` | Sales Group is Obligatory | CHAR | 1 | 0 | — | CRMT_FC_O_SALESGROUP |
|  | `OBL_SERVICEORG` | Service Organization is Obligatory | CHAR | 1 | 0 | — | CRMT_FC_O_SERVICEORG |
|  | `OBL_PURCHORG` | Purchasing Organization is Obligatory | CHAR | 1 | 0 | — | CRMT_FC_O_PURCHORG |
|  | `OBL_PURCHGROUP` | Purchasing Group is Obligatory | CHAR | 1 | 0 | — | CRMT_FC_O_PURCHGROUP |
|  | `REGISTRATOR` | User Who Created an Entry | CHAR | 12 | 0 | — | CRMT_REGISTRATOR |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `HRSOBJECT` | `ORG_ROL_OE`, `ORG_ROL_RESP` |
| `T778O` | `OBJTYP_ROL_OE`, `OBJTYP_ROL_RESP` |
| `T000` | `CLIENT` |
| `T77OMATTSC` | `SCENARIO` |
