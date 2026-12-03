# QDDR — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table QDDR.

- **字段总数**: 12
- **主键字段**: 2
- **所属模块**: QM 质量管理
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `DYNREGEL` | Dynamic Modification Rule | CHAR | 3 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `DYNREGEL` | Dynamic Modification Rule | CHAR | 3 | 0 | — | QDYNREGEL |
|  | `KZDYNAUT` | Immediate Dynamic Modification at Inspection Lot Creation | CHAR | 1 | 0 | — | QKZDYNAUT |
|  | `KZDYNKGR` | Dynamic Modification by Statistic | CHAR | 1 | 0 | — | QKZDYNKGR |
|  | `PRSTUFEANF` | Initial Inspection Stage | NUMC | 4 | 0 | QDPS | QPRSTUFEAN |
|  | `RESETTIMEQL` | Reset Time Period for Quality Level in Days | NUMC | 4 | 0 | — | QRESTIMEQL |
|  | `KZNVWDR` | Dynamic Modification Rule Cannot Be Used | CHAR | 1 | 0 | — | QKZNVWDR |
|  | `KZVWDRPL` | Dynamic Modification Rule Is Used in Task List | CHAR | 1 | 0 | — | QKZVWDRPL |
|  | `ERSTELLER` | Name of User Who Created the Data Record | CHAR | 12 | 0 | — | QERSTELLER |
|  | `AENDERER` | Name of User Who Last Changed Data Record | CHAR | 12 | 0 | — | QAENDERER |
|  | `ERSTELLDAT` | System Date on Which Data Record Was Created | DATS | 8 | 0 | — | QDATUMERST |
|  | `AENDERDAT` | System Date on Which Data Record Was Changed | DATS | 8 | 0 | — | QDATUMAEND |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `QDPS` | `PRSTUFEANF` |
| `T000` | `MANDT` |
