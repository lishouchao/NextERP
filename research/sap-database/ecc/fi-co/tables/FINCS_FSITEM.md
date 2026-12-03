# FINCS_FSITEM — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table FINCS_FSITEM.

- **字段总数**: 12
- **主键字段**: 3
- **所属模块**: ECC fi-co
- **数据来源**: datapanda.eu（公开 DDIC 参考）
- **备注**: leanx 无此表字段页，字段结构回填自 datapanda（S/4 口径，跨版本大概率一致，需以 SE11 为准）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `ITCLG` | Consolidation Chart of Accounts | CHAR | 2 |
| 3 | `ITEM` | Financial Statement Item | CHAR | 10 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | — | MANDT |
| 🔑 | `ITCLG` | Consolidation Chart of Accounts | CHAR | 2 | 0 | — | FC_ITCLG |
| 🔑 | `ITEM` | Financial Statement Item | CHAR | 10 | 0 | — | FINCS_FSI_ITEM |
|  | `ITCLASS` | Financial Statement Item Type | CHAR | 10 | 0 | — | FINCS_ITTYPE |
|  | `ITBRKDWN` | Breakdown Category | CHAR | 4 | 0 | — | FINCS_ITBRKDWN |
|  | `ITBLKD` | Blocked for Posting | CHAR | 1 | 0 | — | FINCS_ITBLKD |
|  | `ITCITEM` | Is Consolidation Item | CHAR | 1 | 0 | — | FINCS_ITCITEM |
|  | `LINKLABEL` | Label for Link | CHAR | 255 | 0 | — | FINCS_LINK_LABEL |
|  | `LINK` | URL | CHAR | 1333 | 0 | — | FINCS_LINK |
|  | `ITNBCF` | Carry Forward Balances (For Statistical FS Items) | CHAR | 1 | 0 | — | FINCS_ITNBCF |
|  | `ETAG` | Financial Statement Item ETag | CHAR | 32 | 0 | — | FINCS_FSI_ETAG |
|  | `DUMMY_FINCS_FSI_H_INCL_EEW_PS` | Custom Fields: Dummy for Use in Extension Includes | CHAR | 1 | 0 | — | CFD_DUMMY |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
