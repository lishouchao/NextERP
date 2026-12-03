# TVTA — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table TVTA.

- **字段总数**: 23
- **主键字段**: 4
- **所属模块**: SD 销售与分销
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `VKORG` | Sales Organization | CHAR | 4 |
| 3 | `VTWEG` | Distribution Channel | CHAR | 2 |
| 4 | `SPART` | Division | CHAR | 2 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | — | MANDT |
| 🔑 | `VKORG` | Sales Organization | CHAR | 4 | 0 | TVKO | VKORG |
| 🔑 | `VTWEG` | Distribution Channel | CHAR | 2 | 0 | TVKOV | VTWEG |
| 🔑 | `SPART` | Division | CHAR | 2 | 0 | TVKOS | SPART |
|  | `VTWKU` | Reference distrib.channel for cust.and material masters | CHAR | 2 | 0 | TVTW | VTWKU |
|  | `SPAKU` | Reference division for customers | CHAR | 2 | 0 | TSPA | SPAKU |
|  | `VTWKO` | Reference distribution channel for conditions | CHAR | 2 | 0 | TVTW | VTWKO |
|  | `SPAKO` | Reference division for conditions | CHAR | 2 | 0 | TSPA | SPAKO |
|  | `MABER` | Dunning Area | CHAR | 2 | 0 | T047M | MABER |
|  | `VKOAU` | Reference sales org.for sales doc.types (by sales area) | CHAR | 4 | 0 | TVKO | VKOAU |
|  | `VTWAU` | Distribution channel for sales doc types | CHAR | 2 | 0 | TVTW | VTWAU |
|  | `SPAAU` | Reference division for document types (by sales area) | CHAR | 2 | 0 | TSPA | SPAAU |
|  | `GSBER` | Business Area | CHAR | 4 | 0 | TGSB | GSBER |
|  | `REGGB` | Rule for determining the business area | NUMC | 3 | 0 | — | REGGB |
|  | `REVFP` | Rule for transferring the results of the availability check | CHAR | 1 | 0 | — | REVFP |
|  | `FIXMG` | Delivery Date and Quantity Fixed | CHAR | 1 | 0 | — | FIXMG |
|  | `AFIND` | Promo determination | CHAR | 1 | 0 | — | AFIND |
|  | `KKBER` | Credit control area | CHAR | 4 | 0 | T014 | KKBER |
|  | `J_1ASNR` | Branch for domestic operations | CHAR | 4 | 0 | J_1BBRANCH | J_1ADBRNCH |
|  | `J_1AESNR` | Branch for export operations | CHAR | 4 | 0 | J_1BBRANCH | J_1AEBRNCH |
|  | `HIDE` | Customization of SD Input Help Entries | CHAR | 1 | 0 | — | SD_OBSOLETE |
|  | `J_3GKBAUL` | ETM-Relevant Indicator | CHAR | 1 | 0 | — | J_3GKBAUL |
|  | `OID_CHECKC` | Check customer ship-to/sold-to warning/error/information | CHAR | 1 | 0 | — | OID_CHECKC |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `TSPA` | `SPAKU`, `SPAKO`, `SPAAU` |
| `TVTW` | `VTWKU`, `VTWKO`, `VTWAU` |
| `J_1BBRANCH` | `J_1ASNR`, `J_1AESNR` |
| `TVKO` | `VKORG`, `VKOAU` |
| `T014` | `KKBER` |
| `T047M` | `MABER` |
| `TGSB` | `GSBER` |
| `TVKOS` | `SPART` |
| `TVKOV` | `VTWEG` |
