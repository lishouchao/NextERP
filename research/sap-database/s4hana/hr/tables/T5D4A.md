# T5D4A — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T5D4A.

- **字段总数**: 5
- **主键字段**: 3
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `DUETA` | DEUEV Occupational Code | CHAR | 3 |
| 3 | `ENDDA` | End Date | DATS | 8 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | — | MANDT |
| 🔑 | `DUETA` | DEUEV Occupational Code | CHAR | 3 | 0 | — | P014_DUETA |
| 🔑 | `ENDDA` | End Date | DATS | 8 | 0 | — | ENDDA |
|  | `BEGDA` | Start Date | DATS | 8 | 0 | — | BEGDA |
|  | `SONPR` | Special Check for DEUEV | CHAR | 2 | 0 | — | SONPR |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
