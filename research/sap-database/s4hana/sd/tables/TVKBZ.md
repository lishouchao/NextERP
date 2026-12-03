# TVKBZ — SAP S/4HANA 表结构

> SAP table TVKBZ has 5 primary key fields: MANDT,VKORG,VTWEG,SPART,VKBUR.

- **字段总数**: 6
- **主键字段**: 5
- **所属模块**: SD 销售与分销
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `VKORG` | Sales Organization | CHAR | 4 |
| 3 | `VTWEG` | Distribution Channel | CHAR | 2 |
| 4 | `SPART` | Division | CHAR | 2 |
| 5 | `VKBUR` | Sales office | CHAR | 4 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `VKORG` | Sales Organization | CHAR | 4 | 0 | TVKO | VKORG |
| 🔑 | `VTWEG` | Distribution Channel | CHAR | 2 | 0 | TVKOV | VTWEG |
| 🔑 | `SPART` | Division | CHAR | 2 | 0 | TVKOS | SPART |
| 🔑 | `VKBUR` | Sales office | CHAR | 4 | 0 | TVBUR | VKBUR |
|  | `HIDE` | Customization of SD Input Help Entries | CHAR | 1 | 0 | — | SD_OBSOLETE |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `TVBUR` | `VKBUR` |
| `TVKO` | `VKORG` |
| `TVKOS` | `SPART` |
| `TVKOV` | `VTWEG` |
