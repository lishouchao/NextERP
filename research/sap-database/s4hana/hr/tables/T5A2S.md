# T5A2S — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T5A2S.

- **字段总数**: 6
- **主键字段**: 4
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `ZWEIG` | Deduction Type | CHAR | 1 |
| 3 | `STAFF` | Progressive rates | CHAR | 1 |
| 4 | `ENDDA` | End Date | DATS | 8 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `ZWEIG` | Deduction Type | CHAR | 1 | 0 | — | DZWABS |
| 🔑 | `STAFF` | Progressive rates | CHAR | 1 | 0 | — | STAFF |
| 🔑 | `ENDDA` | End Date | DATS | 8 | 0 | — | ENDDA |
|  | `BEGDA` | Start Date | DATS | 8 | 0 | — | BEGDA |
|  | `FBBET` | Deductible Amount | CURR | 9 | 2 | — | FBBET |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
