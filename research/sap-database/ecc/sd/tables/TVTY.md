# TVTY — SAP ECC 表结构

- **字段总数**: 16
- **所属模块**: ECC sd
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `TRATY` | Packaging Material Type | VHIART | — | CHAR | 4 | 0 |
| `KAPPL` | Application for output conditions | NA_KAPPL | — | CHAR | 2 | 0 |
| `KALSM` | Output determination procedure | KALSMB | T683 | CHAR | 6 | 0 |
| `KSCHL` | Output Type | NA_KSCHL | T685 | CHAR | 4 | 0 |
| `SORTF` | Sort Sequence for Displaying Handling Unit | SORT_VHART | — | NUMC | 4 | 0 |
| `WERFD` | Plant Determination for Handling Units | WERFD | — | CHAR | 1 | 0 |
| `VELTP` | Packaging Material Category | VELTP | — | CHAR | 1 | 0 |
| `GRUVS` | Data transfer routine when dividing by quantity/weight | GRUVS_TVTY | — | NUMC | 3 | 0 |
| `NRVERG` | Type of external handling unit number assignment | VV_NRVRG | — | CHAR | 1 | 0 |
| `SSCC18` | HU Type for EAN128 (AI 01) | EAN128_HU_ART | — | CHAR | 1 | 0 |
| `INT_NKR` | Number range interval for internal number assignment | VV_INT_NKR | — | CHAR | 2 | 0 |
| `EXT_NKR` | External number range interval for HU number assignment | VV_EXT_NKR | — | CHAR | 2 | 0 |
| `TARAVAR` | Indicator: Tare Weight of Packaging Material is Variable | HUM_TARAVAR | — | CHAR | 1 | 0 |
| `STSMA` | Status Profile for Handling-Unit User Status | HUM_STSMA | — | CHAR | 8 | 0 |
| `KZPGN` | Indicator: Generate Delivery Items | HUM_KZPGN | — | CHAR | 1 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T683` | `KALSM` |
| `T685` | `KSCHL` |
