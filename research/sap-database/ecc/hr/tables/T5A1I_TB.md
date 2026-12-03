# T5A1I_TB — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T5A1I_TB.

- **字段总数**: 3
- **主键字段**: 3
- **所属模块**: ECC hr
- **数据来源**: datapanda.eu（公开 DDIC 参考）
- **备注**: leanx 无此表字段页，字段结构回填自 datapanda（S/4 口径，跨版本大概率一致，需以 SE11 为准）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `ASVTR` | SI Agency | CHAR | 1 |
| 3 | `ASVTG` | Technical Employee Group | CHAR | 6 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `ASVTR` | SI Agency | CHAR | 1 | 0 | T5A1I_TR | P03_ASVTR |
| 🔑 | `ASVTG` | Technical Employee Group | CHAR | 6 | 0 | — | P03_ASVTG |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T5A1I_TR` | `ASVTR` |
