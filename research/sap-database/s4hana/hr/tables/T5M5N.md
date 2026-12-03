# T5M5N — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T5M5N.

- **字段总数**: 8
- **主键字段**: 3
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `SEKEY` | SE# key             DK | CHAR | 2 |
| 3 | `ENDDA` | End Date | DATS | 8 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `SEKEY` | SE# key             DK | CHAR | 2 | 0 | — | P09_SEKEY |
| 🔑 | `ENDDA` | End Date | DATS | 8 | 0 | — | ENDDA |
|  | `BEGDA` | Start Date | DATS | 8 | 0 | — | BEGDA |
|  | `SENUM` | SE number | NUMC | 8 | 0 | — | SENUM |
|  | `HAUPTSENUM` | Is specified SE number the main SE no. (X) or a sub-number? | CHAR | 1 | 0 | — | HAUPTSENUM |
|  | `COL43` | DA agreement code, FORM 20A1 rec.7 col 43-47           (DK) | CHAR | 5 | 0 | — | P09_COL43 |
|  | `ERORG` | Employer Organization | CHAR | 2 | 0 | — | P09_ERORG |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
