# PLOGI — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table PLOGI.

- **字段总数**: 5
- **主键字段**: 4
- **所属模块**: PP 生产计划
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `PLVAR` | Plan Version | CHAR | 2 |
| 3 | `OTYPE` | Object Type | CHAR | 2 |
| 4 | `OBJID` | Object ID | NUMC | 8 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `PLVAR` | Plan Version | CHAR | 2 | 0 | T778P | PLVAR |
| 🔑 | `OTYPE` | Object Type | CHAR | 2 | 0 | T778O | OTYPE |
| 🔑 | `OBJID` | Object ID | NUMC | 8 | 0 | — | HROBJID |
|  | `REPAIR` | Repair Flag for Object | CHAR | 1 | 0 | — | HRREPAIR |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T778O` | `OTYPE` |
| `T778P` | `PLVAR` |
