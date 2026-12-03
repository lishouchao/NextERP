# TVHF — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table TVHF.

- **字段总数**: 3
- **主键字段**: 3
- **所属模块**: SD 销售与分销
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `OBJEKT` | Objects for screen seq.control, CUA parameters, fld.select. | CHAR | 10 |
| 3 | `FAWGR` | Field selection group for header & item | CHAR | 4 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | * | MANDT |
| 🔑 | `OBJEKT` | Objects for screen seq.control, CUA parameters, fld.select. | CHAR | 10 | 0 | — | OBJEKT_BCF |
| 🔑 | `FAWGR` | Field selection group for header & item | CHAR | 4 | 0 | — | FAWGR |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
