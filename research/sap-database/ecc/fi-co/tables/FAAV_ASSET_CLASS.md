# FAAV_ASSET_CLASS — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table FAAV_ASSET_CLASS.

- **字段总数**: 6
- **主键字段**: 2
- **所属模块**: ECC fi-co
- **数据来源**: datapanda.eu（公开 DDIC 参考）
- **备注**: leanx 无此表字段页，字段结构回填自 datapanda（S/4 口径，跨版本大概率一致，需以 SE11 为准）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `ASSET_CLASS` | Asset Class | CHAR | 8 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | — | MANDT |
| 🔑 | `ASSET_CLASS` | Asset Class | CHAR | 8 | 0 | — | ANLKL |
|  | `ANLKL` | Asset Class | CHAR | 8 | 0 | — | ANLKL |
|  | `TXK20` | Short Text for Asset Class Name | CHAR | 20 | 0 | — | TXT20_ANKT |
|  | `TXK50` | Short Text for Asset Class Name | CHAR | 20 | 0 | — | TXT20_ANKT |
|  | `DESCRIPTION_SHORT` | Short Text for Asset Class Name | CHAR | 20 | 0 | — | TXT20_ANKT |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
