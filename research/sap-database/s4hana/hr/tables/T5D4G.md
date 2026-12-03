# T5D4G — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T5D4G.

- **字段总数**: 6
- **主键字段**: 3
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `TTKKN` | Miners' DUEVO Activity | CHAR | 5 |
| 3 | `ENDDA` | End Date | DATS | 8 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `TTKKN` | Miners' DUEVO Activity | CHAR | 5 | 0 | — | TTKKN |
| 🔑 | `ENDDA` | End Date | DATS | 8 | 0 | — | ENDDA |
|  | `BEGDA` | Start Date | DATS | 8 | 0 | — | BEGDA |
|  | `SONPR` | Special Check for DEUEV | CHAR | 2 | 0 | — | SONPR |
|  | `BESKN` | DUEVO Special Key: Miners' and Mine Employees' Insurance | CHAR | 1 | 0 | T5D4K | BESKN |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T5D4K` | `BESKN` |
