# NRIV — SAP S/4HANA 表结构

> SAP table NRIV has 5 primary key fields: CLIENT,OBJECT,SUBOBJECT,NRRANGENR,TOYEAR.

- **字段总数**: 9
- **主键字段**: 5
- **所属模块**: 通用/基础数据
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `CLIENT` | Client | CLNT | 3 |
| 2 | `OBJECT` | Number Range Object | CHAR | 10 |
| 3 | `SUBOBJECT` | Number range object subobject value | CHAR | 6 |
| 4 | `NRRANGENR` | Number range number | CHAR | 2 |
| 5 | `TOYEAR` | To fiscal year | NUMC | 4 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `CLIENT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `OBJECT` | Number Range Object | CHAR | 10 | 0 | TNRO | NROBJ |
| 🔑 | `SUBOBJECT` | Number range object subobject value | CHAR | 6 | 0 | — | NRSOBJ |
| 🔑 | `NRRANGENR` | Number range number | CHAR | 2 | 0 | — | NRNR |
| 🔑 | `TOYEAR` | To fiscal year | NUMC | 4 | 0 | — | NRYEAR |
|  | `FROMNUMBER` | From number | CHAR | 20 | 0 | — | NRFROM |
|  | `TONUMBER` | To number | CHAR | 20 | 0 | — | NRTO |
|  | `NRLEVEL` | Number range status | NUMC | 20 | 0 | — | NRLEVEL |
|  | `EXTERNIND` | Internal (' ') or external ('X') number range flag | CHAR | 1 | 0 | — | NRIND |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `CLIENT` |
| `TNRO` | `OBJECT` |
