# TVKO — SAP ECC 表结构

- **字段总数**: 28
- **所属模块**: ECC sd
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | — | CLNT | 3 | 0 |
| `VKORG` | Sales Organization | VKORG | — | CHAR | 4 | 0 |
| `WAERS` | Statistics currency | WAERS_V | TCURC | CUKY | 5 | 0 |
| `BUKRS` | Company code of the sales organization | VKBUK | T001 | CHAR | 4 | 0 |
| `ADRNR` | Address | ADRNR | — | CHAR | 10 | 0 |
| `TXNAM_ADR` | Text name for form text module short address | TXNAM_ADR | — | CHAR | 16 | 0 |
| `TXNAM_KOP` | Text name for form text module letter header | TXNAM_KOP | — | CHAR | 16 | 0 |
| `TXNAM_FUS` | Text name for formula text module footer lines | TXNAM_FUS | — | CHAR | 16 | 0 |
| `TXNAM_GRU` | Text name for form text module: Greeting | TXNAM_GRU | — | CHAR | 16 | 0 |
| `VKOAU` | Reference sales org.for sales doc.types (by sales area) | VKOAU | TVKO | CHAR | 4 | 0 |
| `KUNNR` | Customer number for intercompany billing | KUNIV | KNA1 | CHAR | 10 | 0 |
| `BOAVO` | Rebate processing active in the sales organization | BOAVO | — | CHAR | 1 | 0 |
| `VKOKL` | Sales organization calendar | VKOKL | TFACD | CHAR | 2 | 0 |
| `EKORG` | Purchasing Organization | EKORG | T024E | CHAR | 4 | 0 |
| `EKGRP` | Purchasing Group | EKGRP | T024 | CHAR | 3 | 0 |
| `LIFNR` | Account Number of Vendor or Creditor | LIFNR | LFA1 | CHAR | 10 | 0 |
| `WERKS` | Plant | WERKS_D | T001W | CHAR | 4 | 0 |
| `BSART` | Order Type (Purchasing) | BSART | T161 | CHAR | 4 | 0 |
| `BSTYP` | Purchasing Document Category | BSTYP | — | CHAR | 1 | 0 |
| `BWART` | Movement Type (Inventory Management) | BWARTWE | T156 | CHAR | 3 | 0 |
| `LGORT` | Storage Location | LGORT_D | T001L | CHAR | 4 | 0 |
| `TXNAM_SDB` | Text names for layout-set module SDS sender | TXNAM_SDB | — | CHAR | 16 | 0 |
| `MWSKZ` | Tax code for SD documents | J_1AMWSKZ | T007A | CHAR | 2 | 0 |
| `XSTCEG` | Determining the VAT registration number | XSTCEG | — | CHAR | 1 | 0 |
| `J_1ANUTIME` | Time of numbering for deliveries | J_1ANUTIME | — | CHAR | 1 | 0 |
| `MAXBI` | Maximum Number of Items in Billing Document | MAXBI | — | NUMC | 3 | 0 |
| `PLAUFZ` | Price protection period | /SAPHT/SW_PLAUFZ | — | NUMC | 3 | 0 |
| `PLAUEZ` | Unit for price protection | /SAPHT/SW_PLAUEZ | — | CHAR | 1 | 0 |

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
