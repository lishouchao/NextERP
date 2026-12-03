# FINCS_BUNIT — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table FINCS_BUNIT.

- **字段总数**: 8
- **主键字段**: 3
- **所属模块**: ECC fi-co
- **数据来源**: datapanda.eu（公开 DDIC 参考）
- **备注**: leanx 无此表字段页，字段结构回填自 datapanda（S/4 口径，跨版本大概率一致，需以 SE11 为准）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `DIMEN` | Dimension | CHAR | 2 |
| 3 | `BUNIT` | Consolidation Unit | CHAR | 18 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `DIMEN` | Dimension | CHAR | 2 | 0 | TF150 | FC_DIMEN |
| 🔑 | `BUNIT` | Consolidation Unit | CHAR | 18 | 0 | — | FINCS_MD_BUNIT |
|  | `CNTRY` | Country/Region | CHAR | 3 | 0 | — | FC_CNTRY |
|  | `LINK` | Link URL | CHAR | 1333 | 0 | — | FINCS_MD_BUNIT_LINK |
|  | `LINKLABEL` | Link Title | CHAR | 255 | 0 | — | FINCS_MD_BUNIT_LINK_LABEL |
|  | `RCOMP` | Company | CHAR | 6 | 0 | — | RCOMP_D |
|  | `ETAG` | Consolidation Unit ETag | CHAR | 32 | 0 | — | FINCS_BUNIT_ETAG |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `TF150` | `DIMEN` |
