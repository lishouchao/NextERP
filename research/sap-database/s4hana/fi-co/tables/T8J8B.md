# T8J8B — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T8J8B.

- **字段总数**: 5
- **主键字段**: 3
- **所属模块**: FI/CO 财务会计与管理会计
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `BUKRS` | Company Code | CHAR | 4 |
| 3 | `STEPRULE` | Stepped Rate Overhead Rule | CHAR | 6 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `BUKRS` | Company Code | CHAR | 4 | 0 | T001 | BUKRS |
| 🔑 | `STEPRULE` | Stepped Rate Overhead Rule | CHAR | 6 | 0 | — | JV_STEPRUL |
|  | `TFRAME` | Time Frame - Stepped Rate Overhead Rule (JVA) | CHAR | 1 | 0 | — | JV_TFRAME |
|  | `MIN_AMOUNT` | Minimum Monthly Amount for Stepped Rate Rule | CURR | 17 | 2 | — | JV_STEPRULE_MIN_AMOUNT |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T001` | `BUKRS` |
