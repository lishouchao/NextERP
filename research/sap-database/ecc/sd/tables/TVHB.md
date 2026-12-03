# TVHB — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table TVHB.

- **字段总数**: 3
- **主键字段**: 3
- **所属模块**: ECC sd
- **数据来源**: datapanda.eu（公开 DDIC 参考）
- **备注**: leanx 无此表字段页，字段结构回填自 datapanda（S/4 口径，跨版本大概率一致，需以 SE11 为准）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `OBJEKT` | Objects for screen seq.control, CUA parameters, fld.select. | CHAR | 10 |
| 3 | `BIFGR` | Screen sequence group for document header & item | CHAR | 4 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | * | MANDT |
| 🔑 | `OBJEKT` | Objects for screen seq.control, CUA parameters, fld.select. | CHAR | 10 | 0 | — | OBJEKT_BCF |
| 🔑 | `BIFGR` | Screen sequence group for document header & item | CHAR | 4 | 0 | — | BIFGR |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
