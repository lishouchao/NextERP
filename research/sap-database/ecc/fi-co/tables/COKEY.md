# COKEY — SAP ECC 表结构

- **字段总数**: 16
- **所属模块**: ECC fi-co
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | — | CLNT | 3 | 0 |
| `HRKFT` | CO key subnumber | CO_SUBKEY | — | CHAR | 14 | 0 |
| `WERKS` | Plant | WERKS_D | — | CHAR | 4 | 0 |
| `MATNR` | Material Number | MATNR | — | CHAR | 18 | 0 |
| `HKGRP` | Origin Group as Subdivision of Cost Element | HRKFT | — | CHAR | 4 | 0 |
| `PCVER` | COPC Area of Responsibility | CO_VERANB | — | CHAR | 14 | 0 |
| `CBRKE` | External Value Added Ranking (CO-OM-ABC) | CO_CBRKE | CBRK | NUMC | 2 | 0 |
| `CBRKI` | Internal Value Added Ranking (CO-OM-ABC) | CO_CBRKI | CBRK | NUMC | 2 | 0 |
| `CBART` | Business Process Attribute: Category | CO_CBART | CBAR | CHAR | 2 | 0 |
| `DRVTP` | Business Process Attribute: Allocation Category (CO-OM-ABC) | CO_DRVTP | CBDT | CHAR | 3 | 0 |
| `CBAT` | Business Process Attribute: Additional Attribute (CO-OM-ABC) | CO_CBAT | CBAT | CHAR | 10 | 0 |
| `RECIND` | Recovery Indicator | JV_RECIND | T8JJ | CHAR | 2 | 0 |
| `BEMOT` | Accounting Indicator | BEMOT | — | CHAR | 2 | 0 |
| `PERNR` | Personnel Number | PERNR_D | — | NUMC | 8 | 0 |
| `RSRCE` | Resource | CO_RESSOURCE | — | CHAR | 10 | 0 |
| `SUBKEY2` | Exclusively Reserved Sub-Number for Encoding Public Charact. | EAPS_SUBNR | — | NUMC | 10 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `CBRK` | `CBRKE`, `CBRKI` |
| `CBAR` | `CBART` |
| `CBAT` | `CBAT` |
| `CBDT` | `DRVTP` |
| `T8JJ` | `RECIND` |
