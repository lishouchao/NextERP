# TVKOS — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table TVKOS.

- **字段总数**: 7
- **主键字段**: 3
- **所属模块**: SD 销售与分销
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `VKORG` | Sales Organization | CHAR | 4 |
| 3 | `SPART` | Division | CHAR | 2 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `VKORG` | Sales Organization | CHAR | 4 | 0 | TVKO | VKORG |
| 🔑 | `SPART` | Division | CHAR | 2 | 0 | TSPA | SPART |
|  | `SPAKU` | Reference division for customers | CHAR | 2 | 0 | TSPA | SPAKU |
|  | `SPAKO` | Reference division for conditions | CHAR | 2 | 0 | TSPA | SPAKO |
|  | `SPAAU` | Reference division for document types (by sales area) | CHAR | 2 | 0 | TSPA | SPAAU |
|  | `HIDE` | Customization of SD Input Help Entries | CHAR | 1 | 0 | — | SD_OBSOLETE |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `TSPA` | `SPART`, `SPAKU`, `SPAKO`, `SPAAU` |
| `T000` | `MANDT` |
| `TVKO` | `VKORG` |
