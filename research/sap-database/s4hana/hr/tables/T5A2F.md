# T5A2F — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T5A2F.

- **字段总数**: 6
- **主键字段**: 2
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `FZAMT` | Tax office number | NUMC | 4 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | * | MANDT |
| 🔑 | `FZAMT` | Tax office number | NUMC | 4 | 0 | — | FZAMA |
|  | `FTEXT` | Tax Office Text | CHAR | 57 | 0 | — | FAMTX |
|  | `STRAS` | Street and House Number | CHAR | 30 | 0 | — | STRAS |
|  | `PSTLZ` | Postal Code | CHAR | 10 | 0 | — | PSTLZ |
|  | `ORT01` | City | CHAR | 25 | 0 | — | ORT01 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
