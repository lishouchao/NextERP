# T5A2T — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T5A2T.

- **字段总数**: 3
- **主键字段**: 2
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `STAGR` | Tax Calculation Procedure | CHAR | 1 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `STAGR` | Tax Calculation Procedure | CHAR | 1 | 0 | — | STAVR |
|  | `STEXT` | Tax Procedure Text (Austria) | CHAR | 25 | 0 | — | STVTX |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
