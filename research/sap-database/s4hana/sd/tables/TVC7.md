# TVC7 — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table TVC7.

- **字段总数**: 3
- **主键字段**: 3
- **所属模块**: SD 销售与分销
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `KTAER` | Outcome of sales activities | CHAR | 3 |
| 3 | `KATEB` | Analysis of sales activity outcome | CHAR | 3 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `KTAER` | Outcome of sales activities | CHAR | 3 | 0 | TVC1 | KTAER |
| 🔑 | `KATEB` | Analysis of sales activity outcome | CHAR | 3 | 0 | TVC4 | KTAEB |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `TVC1` | `KTAER` |
| `TVC4` | `KATEB` |
