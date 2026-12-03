# KONH — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table KONH.

- **字段总数**: 25
- **主键字段**: 2
- **所属模块**: SD 销售与分销
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `KNUMH` | Number of the Condition Record | CHAR | 10 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `KNUMH` | Number of the Condition Record | CHAR | 10 | 0 | — | KNUMH |
|  | `ERNAM` | Name of Person Responsible for Creating the Object | CHAR | 12 | 0 | — | ERNAM |
|  | `ERDAT` | Date on which the record was created | DATS | 8 | 0 | — | ERDAT |
|  | `KVEWE` | Usage of the condition table | CHAR | 1 | 0 | T681V | KVEWE |
|  | `KOTABNR` | Number of the Condition Table | CHAR | 3 | 0 | T681 | KOTABNR |
|  | `KAPPL` | Application | CHAR | 2 | 0 | T681A | KAPPL |
|  | `KSCHL` | Condition Type | CHAR | 4 | 0 | T685 | KSCHA |
|  | `DATAB` | Valid-From Date | DATS | 8 | 0 | — | DATAB |
|  | `DATBI` | Valid To Date | DATS | 8 | 0 | — | DATBI |
|  | `KOSRT` | Search term for conditions | CHAR | 10 | 0 | — | KOSRT |
|  | `KZUST` | Responsibility in SD for condition/material | CHAR | 3 | 0 | T686C | KZUST |
|  | `KNUMA_PI` | Sales Promotion | CHAR | 10 | 0 | KONA | KNUMA_PI |
|  | `KNUMA_AG` | Sales Deal | CHAR | 10 | 0 | KONA | KNUMA_AG |
|  | `KNUMA_SQ` | Sales quote | CHAR | 10 | 0 | KONA | KNUMA_SQ |
|  | `KNUMA_SD` | Standard agreement | CHAR | 10 | 0 | KONA | KNUMA_SD |
|  | `AKTNR` | Promotion | CHAR | 10 | 0 | — | WAKTION |
|  | `KNUMA_BO` | Agreement (subsequent settlement) | CHAR | 10 | 0 | KONA | KNUMA_BO |
|  | `LICNO` | Tax exemption license number | CHAR | 24 | 0 | — | LICNO |
|  | `LICDT` | Date license granted | DATS | 8 | 0 | — | LICDT |
|  | `TKONN` | Trading Contract | CHAR | 10 | 0 | WBHK | TKONN |
|  | `CCNUM` | Condition Contract | CHAR | 10 | 0 | WCOCOH | WCB_COCO_NUM |
|  | `EXTERNAL_GUID` | External Guid | CHAR | 32 | 0 | — | EXT_COND_GUID |
|  | `REFERENCE` | Reference | NUMC | 18 | 0 | — | COND_REFERENCE |
|  | `PRICEAPPROVALREQUEST` | Approval Request for Price Conditions | CHAR | 10 | 0 | — | PRICEAPPROVALREQUEST |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `KONA` | `KNUMA_PI`, `KNUMA_AG`, `KNUMA_SQ`, `KNUMA_SD`, `KNUMA_BO` |
| `T000` | `MANDT` |
| `T681` | `KOTABNR` |
| `T681A` | `KAPPL` |
| `T681V` | `KVEWE` |
| `T685` | `KSCHL` |
| `T686C` | `KZUST` |
| `WBHK` | `TKONN` |
| `WCOCOH` | `CCNUM` |
