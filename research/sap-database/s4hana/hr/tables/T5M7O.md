# T5M7O — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T5M7O.

- **字段总数**: 3
- **主键字段**: 2
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `AMP_INST` | Union Agreement Key <Overenskomstkode> | CHAR | 5 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | * | MANDT |
| 🔑 | `AMP_INST` | Union Agreement Key <Overenskomstkode> | CHAR | 5 | 0 | — | P09_AMPINS |
|  | `TEXT` | Name of Union Agreement Key <Overenskomstkode> | CHAR | 60 | 0 | — | P09_AMPINX |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
