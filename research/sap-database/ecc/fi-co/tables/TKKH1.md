# TKKH1 — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table TKKH1.

- **字段总数**: 4
- **主键字段**: 4
- **所属模块**: ECC fi-co
- **数据来源**: datapanda.eu（公开 DDIC 参考）
- **备注**: leanx 无此表字段页，字段结构回填自 datapanda（S/4 口径，跨版本大概率一致，需以 SE11 为准）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `KOKRS` | Controlling Area | CHAR | 4 |
| 3 | `KOATY` | Origin Type | CHAR | 2 |
| 4 | `HRKFT` | Origin Group as Subdivision of Cost Element | CHAR | 4 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `KOKRS` | Controlling Area | CHAR | 4 | 0 | TKA01 | KOKRS |
| 🔑 | `KOATY` | Origin Type | CHAR | 2 | 0 | — | HRKTYP |
| 🔑 | `HRKFT` | Origin Group as Subdivision of Cost Element | CHAR | 4 | 0 | — | HRKFT |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `TKA01` | `KOKRS` |
