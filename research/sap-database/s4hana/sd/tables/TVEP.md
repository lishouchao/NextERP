# TVEP — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table TVEP.

- **字段总数**: 31
- **主键字段**: 2
- **所属模块**: SD 销售与分销
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `ETTYP` | Schedule line category | CHAR | 2 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | * | MANDT |
| 🔑 | `ETTYP` | Schedule line category | CHAR | 2 | 0 | — | ETTYP |
|  | `ASWET` | Sales order schedule line history | CHAR | 1 | 0 | — | ASWET |
|  | `LFREL` | Item is relevant for delivery | CHAR | 1 | 0 | — | LFREL |
|  | `BDART` | Requirement type | CHAR | 2 | 0 | — | BDART |
|  | `PLART` | Planning type | CHAR | 1 | 0 | * | PLART |
|  | `ENTLG` | Schedule line type | CHAR | 1 | 0 | — | ENTLG |
|  | `EBANF` | Create purchase requisition | CHAR | 1 | 0 | — | EBANF |
|  | `BSART` | Order Type (Purchasing) | CHAR | 4 | 0 | T161 | BSART |
|  | `BSTYP` | Purchasing Document Category | CHAR | 1 | 0 | — | BSTYP |
|  | `BWART` | Movement type (inventory management) | CHAR | 3 | 0 | T156 | BWART |
|  | `AUBST` | Purchase requisition with delivery scheduling | CHAR | 1 | 0 | — | AUBST |
|  | `LIFSP` | Default Delivery Block | CHAR | 2 | 0 | TVLS | LIFSP |
|  | `TXN08` | Number of the Standard Text | CHAR | 8 | 0 | — | TXN08 |
|  | `ERNAM` | Name of Person Responsible for Creating the Object | CHAR | 12 | 0 | — | ERNAM |
|  | `FEHGR` | Incompleteness Procedure for Sales Document | CHAR | 2 | 0 | TVUV | FEHGR |
|  | `PSTYP` | Item category in purchasing document | CHAR | 1 | 0 | T163 | PSTYP |
|  | `KNTTP` | Account Assignment Category | CHAR | 1 | 0 | T163K | KNTTP |
|  | `ATPPR` | Availability check for sales | CHAR | 1 | 0 | — | VFPPR |
|  | `BEDSD` | Transfer of requirements / Begin assembly order from SD | CHAR | 1 | 0 | — | BEDSD |
|  | `BWA1S` | Movement Type: One-Step Procedure | CHAR | 3 | 0 | T156 | BWA1S |
|  | `QUOTA` | Product allocation active | CHAR | 1 | 0 | — | QUOTA |
|  | `MSR_BWART_FREE` | Movement Type for Goods Receipt into Free Available Stock | CHAR | 3 | 0 | T156 | MSR_MOVTYP_FREE |
|  | `MSR_BWART_SPEC` | Movement Type for Goods Receipt into Specified Stock | CHAR | 3 | 0 | T156 | MSR_MOVTYP_SPECIFIED |
|  | `SITBW` | Movement Type for Issuing Valuated Stock in Transit | CHAR | 3 | 0 | T156 | SITBW |
|  | `SITKZ` | Specification for Issuing Valuated Stock in Transit | CHAR | 1 | 0 | — | SITKZ |
|  | `BWA1B` | Movement Type for One-Step Stock Transfer with SC Stock | CHAR | 3 | 0 | T156 | BWA1B |
|  | `MSR_BWART_RO` | Movement Type for Goods Movement into Repair Order Stock | CHAR | 3 | 0 | T156 | MSR_MOVTYP_RO |
|  | `UPDSC` | Update Schedule Line from Purchase Order | CHAR | 1 | 0 | — | UPDSC |
|  | `UPDSC_EXT` | Update Schedule Lines from External Procurement | CHAR | 1 | 0 | — | UPDSC_EXT |
|  | `CAPEX` | External capacity planning | CHAR | 1 | 0 | — | CAPEX |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T156` | `BWART`, `BWA1S`, `MSR_BWART_FREE`, `MSR_BWART_SPEC`, `SITBW`, `BWA1B`, `MSR_BWART_RO` |
| `T161` | `BSART` |
| `T163` | `PSTYP` |
| `T163K` | `KNTTP` |
| `TVLS` | `LIFSP` |
| `TVUV` | `FEHGR` |
