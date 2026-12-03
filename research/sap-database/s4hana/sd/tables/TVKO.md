# TVKO — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table TVKO.

- **字段总数**: 27
- **主键字段**: 2
- **所属模块**: SD 销售与分销
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `VKORG` | Sales Organization | CHAR | 4 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | — | MANDT |
| 🔑 | `VKORG` | Sales Organization | CHAR | 4 | 0 | — | VKORG |
|  | `WAERS` | Statistics currency | CUKY | 5 | 0 | TCURC | WAERS_V |
|  | `BUKRS` | Company code of the sales organization | CHAR | 4 | 0 | T001 | VKBUK |
|  | `ADRNR` | Address | CHAR | 10 | 0 | * | ADRNR |
|  | `TXNAM_ADR` | Text name for form text module short address | CHAR | 16 | 0 | — | TXNAM_ADR |
|  | `TXNAM_KOP` | Text name for form text module letter header | CHAR | 16 | 0 | — | TXNAM_KOP |
|  | `TXNAM_FUS` | Text name for formula text module footer lines | CHAR | 16 | 0 | — | TXNAM_FUS |
|  | `TXNAM_GRU` | Text name for form text module: Greeting | CHAR | 16 | 0 | — | TXNAM_GRU |
|  | `VKOAU` | Reference sales org.for sales doc.types (by sales area) | CHAR | 4 | 0 | TVKO | VKOAU |
|  | `KUNNR` | Customer number for intercompany billing | CHAR | 10 | 0 | KNA1 | KUNIV |
|  | `BOAVO` | Rebate processing active in the sales organization | CHAR | 1 | 0 | — | BOAVO |
|  | `VKOKL` | Sales organization calendar | CHAR | 2 | 0 | TFACD | VKOKL |
|  | `EKORG` | Purchasing organization | CHAR | 4 | 0 | T024E | EKORG |
|  | `EKGRP` | Purchasing Group | CHAR | 3 | 0 | T024 | EKGRP |
|  | `LIFNR` | Account Number of Supplier | CHAR | 10 | 0 | LFA1 | LIFNR |
|  | `WERKS` | Plant | CHAR | 4 | 0 | T001W | WERKS_D |
|  | `BSART` | Order Type (Purchasing) | CHAR | 4 | 0 | T161 | BSART |
|  | `BSTYP` | Purchasing Document Category | CHAR | 1 | 0 | — | BSTYP |
|  | `BWART` | Movement Type (Inventory Management) | CHAR | 3 | 0 | T156 | BWARTWE |
|  | `LGORT` | Storage location | CHAR | 4 | 0 | T001L | LGORT_D |
|  | `TXNAM_SDB` | Text names for layout-set module SDS sender | CHAR | 16 | 0 | — | TXNAM_SDB |
|  | `MWSKZ` | Tax code for SD documents | CHAR | 2 | 0 | T007A | J_1AMWSKZ |
|  | `XSTCEG` | Rule that determines the VAT registration number (VAT ID) | CHAR | 1 | 0 | — | XSTCEG |
|  | `J_1ANUTIME` | Time of numbering for deliveries | CHAR | 1 | 0 | — | J_1ANUTIME |
|  | `MAXBI` | Maximum Number of Items in Billing Document | NUMC | 3 | 0 | — | MAXBI |
|  | `HIDE` | Customization of SD Input Help Entries | CHAR | 1 | 0 | — | SD_OBSOLETE |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `KNA1` | `KUNNR` |
| `LFA1` | `LIFNR` |
| `T001` | `BUKRS` |
| `T001L` | `LGORT` |
| `T001W` | `WERKS` |
| `T007A` | `MWSKZ` |
| `T024` | `EKGRP` |
| `T024E` | `EKORG` |
| `T156` | `BWART` |
| `T161` | `BSART` |
| `TCURC` | `WAERS` |
| `TFACD` | `VKOKL` |
| `TVKO` | `VKOAU` |
