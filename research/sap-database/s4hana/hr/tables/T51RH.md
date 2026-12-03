# T51RH — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T51RH.

- **字段总数**: 8
- **主键字段**: 3
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `CRETY` | HR payee type | CHAR | 1 |
| 3 | `CRENR` | HR payee number | NUMC | 8 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `CRETY` | HR payee type | CHAR | 1 | 0 | — | CRETY |
| 🔑 | `CRENR` | HR payee number | NUMC | 8 | 0 | — | CRENR |
|  | `LIFNR` | Account Number of Supplier | CHAR | 10 | 0 | LFA1 | LIFNR |
|  | `LIFSG` | Vendor subgroup | NUMC | 5 | 0 | — | ACSUB |
|  | `ACCUM` | HR accumulator for transfers | NUMC | 5 | 0 | T51RM | ACCUH |
|  | `HRPER` | Indicator needed for data at employee level | CHAR | 1 | 0 | — | HRPER |
|  | `COMPCODE` | Company Code | CHAR | 4 | 0 | T001 | BUKRS |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `LFA1` | `LIFNR` |
| `T000` | `MANDT` |
| `T001` | `COMPCODE` |
| `T51RM` | `ACCUM` |
