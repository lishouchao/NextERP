# T5C1O — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T5C1O.

- **字段总数**: 6
- **主键字段**: 3
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `KANTO` | Canton Indicator | CHAR | 2 |
| 3 | `PLZAR` | Municipality | CHAR | 4 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `KANTO` | Canton Indicator | CHAR | 2 | 0 | — | KANTO |
| 🔑 | `PLZAR` | Municipality | CHAR | 4 | 0 | — | GEMND |
|  | `PLZTX` | Postal code text | CHAR | 4 | 0 | — | PLZTX |
|  | `RESRX` | Reserve Field for Postal Code | CHAR | 3 | 0 | — | RESRX |
|  | `GTEXT` | Municipality text | CHAR | 30 | 0 | — | GETXT |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
