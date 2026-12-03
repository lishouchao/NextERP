# T5F1B — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T5F1B.

- **字段总数**: 5
- **主键字段**: 2
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `COTIS` | Tax and social insurance payroll costs | CHAR | 4 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `COTIS` | Tax and social insurance payroll costs | CHAR | 4 | 0 | — | COTIS |
|  | `STEXT` | Social insurance fund | CHAR | 15 | 0 | — | SSTXT |
|  | `ALTEX` | Insurance contributions: Long Text | CHAR | 25 | 0 | — | ALTEX |
|  | `ASMOD` | Contribution attributes for pension/insurance contract | CHAR | 2 | 0 | T5F1O | P06_ASMOD |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T5F1O` | `ASMOD` |
