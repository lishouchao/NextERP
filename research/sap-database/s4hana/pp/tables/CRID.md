# CRID — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table CRID.

- **字段总数**: 3
- **主键字段**: 3
- **所属模块**: PP 生产计划
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `OBJTY` | Object types of the CIM resource | CHAR | 2 |
| 3 | `OBJID` | Object ID of the resource | NUMC | 8 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `OBJTY` | Object types of the CIM resource | CHAR | 2 | 0 | — | CR_OBJTY |
| 🔑 | `OBJID` | Object ID of the resource | NUMC | 8 | 0 | — | CR_OBJID |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
