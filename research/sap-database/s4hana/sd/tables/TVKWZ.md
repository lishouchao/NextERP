# TVKWZ — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table TVKWZ.

- **字段总数**: 4
- **主键字段**: 4
- **所属模块**: SD 销售与分销
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `VKORG` | Sales Organization | CHAR | 4 |
| 3 | `VTWEG` | Reference distrib.channel for cust.and material masters | CHAR | 2 |
| 4 | `WERKS` | Plant (Own or External) | CHAR | 4 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `VKORG` | Sales Organization | CHAR | 4 | 0 | TVKO | VKORG |
| 🔑 | `VTWEG` | Reference distrib.channel for cust.and material masters | CHAR | 2 | 0 | TVKOV | VTWKU |
| 🔑 | `WERKS` | Plant (Own or External) | CHAR | 4 | 0 | T001W | WERKS_EXT |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T001W` | `WERKS` |
| `TVKO` | `VKORG` |
| `TVKOV` | `VTWEG` |
