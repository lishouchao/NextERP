# TVUV — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table TVUV.

- **字段总数**: 3
- **主键字段**: 2
- **所属模块**: SD 销售与分销
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `FEHGR` | Incompleteness Procedure for Sales Document | CHAR | 2 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `FEHGR` | Incompleteness Procedure for Sales Document | CHAR | 2 | 0 | — | FEHGR |
|  | `FEHOB` | Object for which error group is created | CHAR | 1 | 0 | TVUVG | FEHOB |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `TVUVG` | `FEHOB` |
