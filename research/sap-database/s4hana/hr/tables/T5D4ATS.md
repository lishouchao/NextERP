# T5D4ATS — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T5D4ATS.

- **字段总数**: 2
- **主键字段**: 1
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `TTSCH` | DEUEV Current Position | CHAR | 5 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `TTSCH` | DEUEV Current Position | CHAR | 5 | 0 | — | P01_D3_TTSCH |
|  | `TTSTX` | DEUEV Occupational Code 2010 Text | CHAR | 230 | 0 | — | P01_D3_TTSTX |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
