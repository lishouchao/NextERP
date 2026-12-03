# T5N2S — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T5N2S.

- **字段总数**: 4
- **主键字段**: 2
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `SPECA` | Special Tax Indicator | CHAR | 2 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `SPECA` | Special Tax Indicator | CHAR | 2 | 0 | — | SPAAN |
|  | `FORML` | Wage Type for Special Tax Indicator | CHAR | 4 | 0 | * | FORML |
|  | `VVJK` | Indicator for Amount Coding Special Indicator | NUMC | 1 | 0 | — | P05_JANEE |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
