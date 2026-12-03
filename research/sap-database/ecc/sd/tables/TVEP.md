# TVEP — SAP ECC 表结构

- **字段总数**: 31
- **所属模块**: ECC sd
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | — | CLNT | 3 | 0 |
| `ETTYP` | Schedule line category | ETTYP | — | CHAR | 2 | 0 |
| `ASWET` | Sales order schedule line history | ASWET | — | CHAR | 1 | 0 |
| `LFREL` | Item is relevant for delivery | LFREL | — | CHAR | 1 | 0 |
| `BDART` | Requirement type | BDART | — | CHAR | 2 | 0 |
| `PLART` | Planning type | PLART | — | CHAR | 1 | 0 |
| `ENTLG` | Schedule line type | ENTLG | — | CHAR | 1 | 0 |
| `EBANF` | Create purchase requisition | EBANF | — | CHAR | 1 | 0 |
| `BSART` | Order Type (Purchasing) | BSART | T161 | CHAR | 4 | 0 |
| `BSTYP` | Purchasing Document Category | BSTYP | — | CHAR | 1 | 0 |
| `BWART` | Movement Type (Inventory Management) | BWART | T156 | CHAR | 3 | 0 |
| `AUBST` | Purchase requisition with delivery scheduling | AUBST | — | CHAR | 1 | 0 |
| `LIFSP` | Default delivery block | LIFSP | TVLS | CHAR | 2 | 0 |
| `TXN08` | Number of the standard text | TXN08 | — | CHAR | 8 | 0 |
| `ERNAM` | Name of Person who Created the Object | ERNAM | — | CHAR | 12 | 0 |
| `FEHGR` | Incompletion procedure for sales document | FEHGR | TVUV | CHAR | 2 | 0 |
| `PSTYP` | Item Category in Purchasing Document | PSTYP | T163 | CHAR | 1 | 0 |
| `KNTTP` | Account Assignment Category | KNTTP | T163K | CHAR | 1 | 0 |
| `ATPPR` | Availability check for sales | VFPPR | — | CHAR | 1 | 0 |
| `BEDSD` | Transfer of requirements / Begin assembly order from SD | BEDSD | — | CHAR | 1 | 0 |
| `BWA1S` | Movement Type: One-Step Procedure | BWA1S | T156 | CHAR | 3 | 0 |
| `QUOTA` | Product allocation active | QUOTA | — | CHAR | 1 | 0 |
| `MSR_BWART_FREE` | Movement Type for Goods Receipt into Free Available Stock | MSR_MOVTYP_FREE | T156 | CHAR | 3 | 0 |
| `MSR_BWART_SPEC` | Movement Type for Goods Receipt into Specified Stock | MSR_MOVTYP_SPECIFIED | T156 | CHAR | 3 | 0 |
| `SITBW` | Movement Type for Issuing Valuated Stock in Transit | SITBW | T156 | CHAR | 3 | 0 |
| `SITKZ` | Specification for Issuing Valuated Stock in Transit | SITKZ | — | CHAR | 1 | 0 |
| `BWA1B` | Movement Type for One-Step Stock Transfer with SC Stock | BWA1B | T156 | CHAR | 3 | 0 |
| `MSR_BWART_RO` | Movement Type for Goods Movement into Repair Order Stock | MSR_MOVTYP_RO | T156 | CHAR | 3 | 0 |
| `UPDSC` | Update Schedule Line from Purchase Order | UPDSC | — | CHAR | 1 | 0 |
| `UPDSC_EXT` | Update Schedule Lines from External Procurement | UPDSC_EXT | — | CHAR | 1 | 0 |
| `CAPEX` | External capacity planning | CAPEX | — | CHAR | 1 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T156` | `BWART`, `BWA1S`, `MSR_BWART_FREE`, `MSR_BWART_SPEC`, `SITBW`, `BWA1B` 等 7 个 |
| `T161` | `BSART` |
| `T163` | `PSTYP` |
| `T163K` | `KNTTP` |
| `TVLS` | `LIFSP` |
| `TVUV` | `FEHGR` |
