# T5C1U — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T5C1U.

- **字段总数**: 5
- **主键字段**: 3
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `MOSTA` | Statistic modifier CH | NUMC | 2 |
| 3 | `BERKT` | Professional Category According to Statistics | CHAR | 3 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `MOSTA` | Statistic modifier CH | NUMC | 2 | 0 | — | P02_MOST |
| 🔑 | `BERKT` | Professional Category According to Statistics | CHAR | 3 | 0 | — | BERKT |
|  | `BKBIG` | Structural category | CHAR | 4 | 0 | — | BKBIG |
|  | `BKZUS` | Combination group | CHAR | 3 | 0 | — | BKZUS |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
