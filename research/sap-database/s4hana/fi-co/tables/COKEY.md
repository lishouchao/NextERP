# COKEY — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table COKEY.

- **字段总数**: 16
- **主键字段**: 2
- **所属模块**: FI/CO 财务会计与管理会计
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `HRKFT` | CO key subnumber | CHAR | 14 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | — | MANDT |
| 🔑 | `HRKFT` | CO key subnumber | CHAR | 14 | 0 | — | CO_SUBKEY |
|  | `WERKS` | Plant | CHAR | 4 | 0 | — | WERKS_D |
|  | `MATNR` | Material Number | CHAR | 40 | 0 | — | MATNR |
|  | `HKGRP` | Origin Group as Subdivision of Cost Element | CHAR | 4 | 0 | * | HRKFT |
|  | `PCVER` | COPC Area of Responsibility | CHAR | 14 | 0 | — | CO_VERANB |
|  | `CBRKE` | External Value Added Ranking (CO-OM-ABC) | NUMC | 2 | 0 | CBRK | CO_CBRKE |
|  | `CBRKI` | Internal Value Added Ranking (CO-OM-ABC) | NUMC | 2 | 0 | CBRK | CO_CBRKI |
|  | `CBART` | Business Process Attribute: Category | CHAR | 2 | 0 | CBAR | CO_CBART |
|  | `DRVTP` | Business Process Attribute: Allocation Category (CO-OM-ABC) | CHAR | 3 | 0 | CBDT | CO_DRVTP |
|  | `CBAT` | Business Process Attribute: Additional Attribute (CO-OM-ABC) | CHAR | 10 | 0 | CBAT | CO_CBAT |
|  | `RECIND` | Recovery Indicator | CHAR | 2 | 0 | T8JJ | JV_RECIND |
|  | `BEMOT` | Accounting Indicator | CHAR | 2 | 0 | * | BEMOT |
|  | `PERNR` | Personnel Number | NUMC | 8 | 0 | — | PERNR_D |
|  | `RSRCE` | Resource | CHAR | 10 | 0 | * | CO_RESSOURCE |
|  | `SUBKEY2` | Exclusively Reserved Sub-Number for Encoding Public Charact. | NUMC | 10 | 0 | — | EAPS_SUBNR |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `CBRK` | `CBRKE`, `CBRKI` |
| `CBAR` | `CBART` |
| `CBAT` | `CBAT` |
| `CBDT` | `DRVTP` |
| `T8JJ` | `RECIND` |
