# TVBUR — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table TVBUR.

- **字段总数**: 10
- **主键字段**: 2
- **所属模块**: SD 销售与分销
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `VKBUR` | Sales office | CHAR | 4 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | — | MANDT |
| 🔑 | `VKBUR` | Sales office | CHAR | 4 | 0 | — | VKBUR |
|  | `ADRNR` | Address | CHAR | 10 | 0 | * | ADRNR |
|  | `ERNAM` | User Creating Record | CHAR | 12 | 0 | — | CATS_ERNAM |
|  | `TXNAM_ADR` | Text name for form text module short address | CHAR | 16 | 0 | — | TXNAM_ADR |
|  | `TXNAM_KOP` | Text name for form text module letter header | CHAR | 16 | 0 | — | TXNAM_KOP |
|  | `TXNAM_FUS` | Text name for formula text module footer lines | CHAR | 16 | 0 | — | TXNAM_FUS |
|  | `TXNAM_GRU` | Text name for form text module: Greeting | CHAR | 16 | 0 | — | TXNAM_GRU |
|  | `TXNAM_SDB` | Text names for layout-set module SDS sender | CHAR | 16 | 0 | — | TXNAM_SDB |
|  | `HIDE` | Customization of SD Input Help Entries | CHAR | 1 | 0 | — | SD_OBSOLETE |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
