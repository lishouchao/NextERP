# T5N1D — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T5N1D.

- **字段总数**: 8
- **主键字段**: 3
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `BMETH` | Calculation Method for Employer's Contribution to HI | CHAR | 2 |
| 3 | `ENDDA` | End Date | DATS | 8 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `BMETH` | Calculation Method for Employer's Contribution to HI | CHAR | 2 | 0 | — | BMETH |
| 🔑 | `ENDDA` | End Date | DATS | 8 | 0 | — | ENDDA |
|  | `BEGDA` | Start Date | DATS | 8 | 0 | — | BEGDA |
|  | `WGBDR` | Yes/no Field Employer Contribution | CHAR | 1 | 0 | — | WGBDR |
|  | `BPERC` | Contribution Percentage | DEC | 5 | 2 | — | BPERC |
|  | `BBEDR` | Fixed Contribution | CURR | 7 | 2 | — | BBEDR |
|  | `MBEDR` | Maximum Contribution | CURR | 7 | 2 | — | MBEDR |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
