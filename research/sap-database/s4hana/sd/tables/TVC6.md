# TVC6 — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table TVC6.

- **字段总数**: 6
- **主键字段**: 2
- **所属模块**: SD 销售与分销
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `STGRU` | Sales activity status group | NUMC | 3 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `STGRU` | Sales activity status group | NUMC | 3 | 0 | — | STGRU_CAS |
|  | `KTAST` | Status of sales activity | CHAR | 1 | 0 | TVC3 | KTAST |
|  | `KTAGR` | Reason for sales activity | CHAR | 3 | 0 | TVC2 | KTAGR |
|  | `KTAER` | Outcome of sales activities | CHAR | 3 | 0 | TVC1 | KTAER |
|  | `KTAEB` | Analysis of sales activity outcome | CHAR | 3 | 0 | TVC7 | KTAEB |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `TVC1` | `KTAER` |
| `TVC2` | `KTAGR` |
| `TVC3` | `KTAST` |
| `TVC7` | `KTAEB` |
