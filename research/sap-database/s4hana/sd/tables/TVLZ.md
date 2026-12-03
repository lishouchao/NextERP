# TVLZ — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table TVLZ.

- **字段总数**: 4
- **主键字段**: 2
- **所属模块**: SD 销售与分销
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `VLAUFK` | Validity Period Category of Contract | CHAR | 2 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `VLAUFK` | Validity Period Category of Contract | CHAR | 2 | 0 | — | VLAUK_VEDA |
|  | `VLAUFZ` | Validity Period of Contract | NUMC | 3 | 0 | — | VLAUF_VEDA |
|  | `VLAUEZ` | Unit of Validity Period of Contract | CHAR | 1 | 0 | — | VLAUE_VEDA |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
