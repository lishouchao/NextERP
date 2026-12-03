# CRMD_KW_TEMPL — SAP S/4HANA 表结构

> SAP table CRMD_KW_TEMPL has 3 primary key fields: MANDT,TEMPLATE_NAME,NODE_KEY.

- **字段总数**: 27
- **主键字段**: 3
- **所属模块**: PP 生产计划
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `TEMPLATE_NAME` | Name of a Folder Template | CHAR | 64 |
| 3 | `NODE_KEY` | Tree Control: Node Key | CHAR | 12 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | — | MANDT |
| 🔑 | `TEMPLATE_NAME` | Name of a Folder Template | CHAR | 64 | 0 | — | CRMT_TEMPLATE_NAME |
| 🔑 | `NODE_KEY` | Tree Control: Node Key | CHAR | 12 | 0 | — | TV_NODEKEY |
|  | `RELATKEY` | Tree Control: Node Key | CHAR | 12 | 0 | — | TV_NODEKEY |
|  | `RELATSHIP` | 4 Byte Signed Integer | INT4 | 10 | 0 | — | INT4 |
|  | `NAME` | Short Description | CHAR | 64 | 0 | — | SDOK_DESCR |
|  | `DESCRIPTION` | Short Description | CHAR | 64 | 0 | — | SDOK_DESCR |
|  | `PROP_NAME1` | Attribute of a document or a relationship | CHAR | 25 | 0 | — | SDOK_PROPN |
|  | `PROP_VALUE1` | Attribute Value | CHAR | 64 | 0 | — | SDOK_PROPV |
|  | `PROP_NAME2` | Attribute of a document or a relationship | CHAR | 25 | 0 | — | SDOK_PROPN |
|  | `PROP_VALUE2` | Attribute Value | CHAR | 64 | 0 | — | SDOK_PROPV |
|  | `PROP_NAME3` | Attribute of a document or a relationship | CHAR | 25 | 0 | — | SDOK_PROPN |
|  | `PROP_VALUE3` | Attribute Value | CHAR | 64 | 0 | — | SDOK_PROPV |
|  | `PROP_NAME4` | Attribute of a document or a relationship | CHAR | 25 | 0 | — | SDOK_PROPN |
|  | `PROP_VALUE4` | Attribute Value | CHAR | 64 | 0 | — | SDOK_PROPV |
|  | `PROP_NAME5` | Attribute of a document or a relationship | CHAR | 25 | 0 | — | SDOK_PROPN |
|  | `PROP_VALUE5` | Attribute Value | CHAR | 64 | 0 | — | SDOK_PROPV |
|  | `PROP_NAME6` | Attribute of a document or a relationship | CHAR | 25 | 0 | — | SDOK_PROPN |
|  | `PROP_VALUE6` | Attribute Value | CHAR | 64 | 0 | — | SDOK_PROPV |
|  | `PROP_NAME7` | Attribute of a document or a relationship | CHAR | 25 | 0 | — | SDOK_PROPN |
|  | `PROP_VALUE7` | Attribute Value | CHAR | 64 | 0 | — | SDOK_PROPV |
|  | `PROP_NAME8` | Attribute of a document or a relationship | CHAR | 25 | 0 | — | SDOK_PROPN |
|  | `PROP_VALUE8` | Attribute Value | CHAR | 64 | 0 | — | SDOK_PROPV |
|  | `PROP_NAME9` | Attribute of a document or a relationship | CHAR | 25 | 0 | — | SDOK_PROPN |
|  | `PROP_VALUE9` | Attribute Value | CHAR | 64 | 0 | — | SDOK_PROPV |
|  | `PROP_NAME10` | Attribute of a document or a relationship | CHAR | 25 | 0 | — | SDOK_PROPN |
|  | `PROP_VALUE10` | Attribute Value | CHAR | 64 | 0 | — | SDOK_PROPV |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
