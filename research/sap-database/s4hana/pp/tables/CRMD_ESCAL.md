# CRMD_ESCAL — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table CRMD_ESCAL.

- **字段总数**: 7
- **主键字段**: 2
- **所属模块**: PP 生产计划
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `CLIENT` | Client | CLNT | 3 |
| 2 | `SRV_ESCAL` | Response Profile | CHAR | 10 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `CLIENT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `SRV_ESCAL` | Response Profile | CHAR | 10 | 0 | — | CRMT_SRV_ESCAL |
|  | `IND_CATEGORY` | Indicator for Field Category Active | CHAR | 1 | 0 | — | CRMT_SRV_IND_CATEGORY |
|  | `IND_PRIORITY` | Field Priority Indicator Active | CHAR | 1 | 0 | — | CRMT_SRV_IND_PRIORITY |
|  | `IND_KATALOG` | Indicator for Field Catalog Active (Subject) | CHAR | 1 | 0 | — | CRMT_SRV_IND_KATALOG |
|  | `IND_CODEGRP` | Indicator for Field Code Group Active (Subject) | CHAR | 1 | 0 | — | CRMT_SRV_IND_CODEGRP |
|  | `IND_CODE` | Indicator for Field Code Active (Subject) | CHAR | 1 | 0 | — | CRMT_SRV_IND_CODE |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `CLIENT` |
