# T5A4P — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T5A4P.

- **字段总数**: 4
- **主键字段**: 3
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `MOABW` | Personnel subarea grouping for absence and attendance types | NUMC | 2 |
| 3 | `ABSTY` | Attendance/absence type | CHAR | 2 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `MOABW` | Personnel subarea grouping for absence and attendance types | NUMC | 2 | 0 | — | MOABW |
| 🔑 | `ABSTY` | Attendance/absence type | CHAR | 2 | 0 | — | ABSTY |
|  | `REFND` | Reimbursability Indicator (Obsolete) | CHAR | 1 | 0 | — | REFND |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
