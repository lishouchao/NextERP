# T5D4ATS_BRF — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T5D4ATS_BRF.

- **字段总数**: 5
- **主键字段**: 2
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `TTSCH` | DEUEV Current Position | CHAR | 5 |
| 2 | `TTBRF` | DEUEV Occupation Key | CHAR | 3 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `TTSCH` | DEUEV Current Position | CHAR | 5 | 0 | T5D4ATS | P01_D3_TTSCH |
| 🔑 | `TTBRF` | DEUEV Occupation Key | CHAR | 3 | 0 | — | P01_D3_TTBRF |
|  | `BRFTX` | DEUEV Occupation Text | CHAR | 230 | 0 | — | P01_D3_BRFTX |
|  | `TTSCH_NEU` | DEUEV Current Position | CHAR | 5 | 0 | — | P01_D3_TTSCH |
|  | `TTBRF_NEU` | DEUEV Occupation Key | CHAR | 3 | 0 | — | P01_D3_TTBRF |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T5D4ATS` | `TTSCH` |
