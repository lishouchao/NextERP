# T5DRB — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T5DRB.

- **字段总数**: 10
- **主键字段**: 4
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `ANLAR` | Investment Type | CHAR | 4 |
| 3 | `AINSL` | Key for Investment Institution | CHAR | 8 |
| 4 | `ENDDA` | End Date | DATS | 8 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `ANLAR` | Investment Type | CHAR | 4 | 0 | T5DR1 | P01_ANLAR |
| 🔑 | `AINSL` | Key for Investment Institution | CHAR | 8 | 0 | — | P01_AINSL |
| 🔑 | `ENDDA` | End Date | DATS | 8 | 0 | — | ENDDA |
|  | `BEGDA` | Start Date | DATS | 8 | 0 | — | BEGDA |
|  | `AINTX` | Text for Investment Institution | CHAR | 60 | 0 | — | P01_AINTX |
|  | `EMFSL` | Payee key for bank transfers | CHAR | 8 | 0 | T521B | EMFSL_521B |
|  | `EMFS2` | Payee key for bank transfers | CHAR | 8 | 0 | T521B | EMFSL_521B |
|  | `EUKNZ` | German Pension Reform: Indicator for Individual Transfer | CHAR | 1 | 0 | — | P01_EUKNZ |
|  | `ADRNR` | Address | CHAR | 10 | 0 | * | ADRNR |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T521B` | `EMFSL`, `EMFS2` |
| `T000` | `MANDT` |
| `T5DR1` | `ANLAR` |
