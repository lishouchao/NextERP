# QDFM — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table QDFM.

- **字段总数**: 16
- **主键字段**: 2
- **所属模块**: QM 质量管理
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `FBKEY` | Identification for the Valuation Rule | CHAR | 2 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `FBKEY` | Identification for the Valuation Rule | CHAR | 2 | 0 | — | QFMKEY |
|  | `FBNAME` | Name of Function Module | CHAR | 30 | 0 | TFDIR | QFBNAME |
|  | `KZATTRFE` | Attributive Inspection by Nonconforming Units | CHAR | 1 | 0 | — | QKZATTRFE |
|  | `KZATTRFZ` | Attributive Inspection by Number of Defects | CHAR | 1 | 0 | — | QKZATTRFZ |
|  | `KZVARS` | Variable Inspection by S-Method | CHAR | 1 | 0 | — | QKZVARS |
|  | `KZCOD` | Valuation by Code | CHAR | 1 | 0 | — | QKZCOD |
|  | `KZMAN` | Manual Valuation | CHAR | 1 | 0 | — | QKZMAN |
|  | `KZQRK` | Acceptance Using Control Chart | CHAR | 1 | 0 | — | QKZQRK |
|  | `KZUMFS` | Multiple Samples | CHAR | 1 | 0 | — | QKZUMFS |
|  | `KZKNULL` | Check Against Specification Limits (k = 0) | CHAR | 1 | 0 | — | QKZKNULL |
|  | `KZOHNEBEWP` | Without Valuation Parameters | CHAR | 1 | 0 | — | QKZOHNBEWP |
|  | `ERSTELLER` | Name of User Who Created the Data Record | CHAR | 12 | 0 | — | QERSTELLER |
|  | `AENDERER` | Name of User Who Last Changed Data Record | CHAR | 12 | 0 | — | QAENDERER |
|  | `ERSTELLDAT` | System Date on Which Data Record Was Created | DATS | 8 | 0 | — | QDATUMERST |
|  | `AENDERDAT` | System Date on Which Data Record Was Changed | DATS | 8 | 0 | — | QDATUMAEND |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `TFDIR` | `FBNAME` |
