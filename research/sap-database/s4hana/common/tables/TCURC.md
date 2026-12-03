# TCURC — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table TCURC.

- **字段总数**: 6
- **主键字段**: 2
- **所属模块**: 通用/基础数据
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `WAERS` | Currency Key | CUKY | 5 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | * | MANDT |
| 🔑 | `WAERS` | Currency Key | CUKY | 5 | 0 | — | WAERS_CURC |
|  | `ISOCD` | ISO currency code | CHAR | 3 | 0 | — | ISOCD |
|  | `ALTWR` | Alternative key for currencies | CHAR | 3 | 0 | — | ALTWR |
|  | `GDATU` | Date until which the currency is valid | DATS | 8 | 0 | — | DATUM_CURC |
|  | `XPRIMARY` | Primary SAP Currency Code for ISO Code | CHAR | 1 | 0 | — | XPRIMARY |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
