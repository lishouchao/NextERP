# TVTY — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table TVTY.

- **字段总数**: 16
- **主键字段**: 2
- **所属模块**: SD 销售与分销
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `TRATY` | Packaging Material Type | CHAR | 4 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `TRATY` | Packaging Material Type | CHAR | 4 | 0 | — | VHIART |
|  | `KAPPL` | Application for output conditions | CHAR | 2 | 0 | * | NA_KAPPL |
|  | `KALSM` | Output determination procedure | CHAR | 6 | 0 | T683 | KALSMB |
|  | `KSCHL` | Output Type | CHAR | 4 | 0 | T685 | NA_KSCHL |
|  | `SORTF` | Sort Sequence for Displaying Handling Unit | NUMC | 4 | 0 | — | SORT_VHART |
|  | `WERFD` | Plant Determination for Handling Units | CHAR | 1 | 0 | — | WERFD |
|  | `VELTP` | Packaging Material Category | CHAR | 1 | 0 | — | VELTP |
|  | `GRUVS` | Data transfer routine when dividing by quantity/weight | NUMC | 3 | 0 | * | GRUVS_TVTY |
|  | `NRVERG` | Type of External Handling Unit Number Assignment | CHAR | 1 | 0 | — | VV_NRVRG |
|  | `SSCC18` | HU Type for EAN128 (AI 01) | CHAR | 1 | 0 | — | EAN128_HU_ART |
|  | `INT_NKR` | Number Range Interval for Internal Number Assignment | CHAR | 2 | 0 | — | VV_INT_NKR |
|  | `EXT_NKR` | External Number Range Interval for HU Number Assignment | CHAR | 2 | 0 | — | VV_EXT_NKR |
|  | `TARAVAR` | Indicator: Tare Weight of Packaging Material is Variable | CHAR | 1 | 0 | — | HUM_TARAVAR |
|  | `STSMA` | Status Profile for Handling-Unit User Status | CHAR | 8 | 0 | * | HUM_STSMA |
|  | `KZPGN` | Indicator: Generate Delivery Items | CHAR | 1 | 0 | — | HUM_KZPGN |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T683` | `KALSM` |
| `T685` | `KSCHL` |
