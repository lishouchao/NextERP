# TVKOV — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table TVKOV.

- **字段总数**: 10
- **主键字段**: 3
- **所属模块**: SD 销售与分销
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `VKORG` | Sales Organization | CHAR | 4 |
| 3 | `VTWEG` | Distribution Channel | CHAR | 2 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `VKORG` | Sales Organization | CHAR | 4 | 0 | TVKO | VKORG |
| 🔑 | `VTWEG` | Distribution Channel | CHAR | 2 | 0 | TVTW | VTWEG |
|  | `VTWKO` | Reference distribution channel for conditions | CHAR | 2 | 0 | TVTW | VTWKO |
|  | `VTWAU` | Distribution channel for sales doc types | CHAR | 2 | 0 | TVTW | VTWAU |
|  | `VTWKU` | Reference distrib.channel for cust.and material masters | CHAR | 2 | 0 | TVTW | VTWKU |
|  | `VLGFI` | Reference Plant of the Category "Store" (Material Master) | CHAR | 4 | 0 | T001W | VLGFI |
|  | `VLTYP` | Distribution chain category | CHAR | 1 | 0 | — | VLTYP |
|  | `VLKEB` | Allowed pricing levels below distribution chain level | CHAR | 1 | 0 | — | VLKEB |
|  | `HIDE` | Customization of SD Input Help Entries | CHAR | 1 | 0 | — | SD_OBSOLETE |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `TVTW` | `VTWEG`, `VTWKO`, `VTWAU`, `VTWKU` |
| `T000` | `MANDT` |
| `T001W` | `VLGFI` |
| `TVKO` | `VKORG` |
