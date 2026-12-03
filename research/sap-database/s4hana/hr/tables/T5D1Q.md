# T5D1Q — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T5D1Q.

- **字段总数**: 7
- **主键字段**: 4
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `SVZSP` | Social Insurance Division | CHAR | 1 |
| 3 | `SONRE` | Special Regulations: Supplementary Insurances | CHAR | 2 |
| 4 | `ENDDA` | End Date | DATS | 8 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `SVZSP` | Social Insurance Division | CHAR | 1 | 0 | — | SVZSP |
| 🔑 | `SONRE` | Special Regulations: Supplementary Insurances | CHAR | 2 | 0 | — | P001_SONZV |
| 🔑 | `ENDDA` | End Date | DATS | 8 | 0 | — | ENDDA |
|  | `BEGDA` | Start Date | DATS | 8 | 0 | — | BEGDA |
|  | `PRBKL` | Check contribution scale | CHAR | 1 | 0 | — | PRBKL |
|  | `PRBTR` | Check Amount | CHAR | 1 | 0 | — | PRBAG |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
