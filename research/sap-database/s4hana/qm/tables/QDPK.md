# QDPK — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table QDPK.

- **字段总数**: 17
- **主键字段**: 2
- **所属模块**: QM 质量管理
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `STPRPLAN` | Sampling Scheme | CHAR | 3 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `STPRPLAN` | Sampling Scheme | CHAR | 3 | 0 | — | QSTPRPLAN |
|  | `KZATTR` | Attributive Inspection | CHAR | 1 | 0 | — | QKZATTR |
|  | `KZVARS` | Variable Inspection According to S-Method | CHAR | 1 | 0 | — | QKZVARSP |
|  | `KZOHNEBEWP` | Without Valuation Parameters | CHAR | 1 | 0 | — | QKZOHNBEWP |
|  | `KZLOS` | Indicator: Lot-Based Inspection | CHAR | 1 | 0 | — | QKZLOS |
|  | `KZTAKT` | Interval-Related Inspection | CHAR | 1 | 0 | — | QKZTAKT |
|  | `KZOHNEP` | No Parameters at Item Level | CHAR | 1 | 0 | — | QKZOHNEP |
|  | `KZAQL` | Use AQL Values | CHAR | 1 | 0 | — | QKZAQL |
|  | `KZNVWPK` | Sampling Scheme Cannot Be Used | CHAR | 1 | 0 | — | QKZNVWPK |
|  | `KZVWPKSV` | Sampling Scheme Is Used in Procedure | CHAR | 1 | 0 | — | QKZVWPKSV |
|  | `ERSTELLER` | Name of User Who Created the Data Record | CHAR | 12 | 0 | — | QERSTELLER |
|  | `ERSTELLDAT` | System Date on Which Data Record Was Created | DATS | 8 | 0 | — | QDATUMERST |
|  | `ZEITERSTL` | System Time at Which Data Record Was Created | TIMS | 6 | 0 | — | QZEITERSTL |
|  | `AENDERER` | Name of User Who Last Changed Data Record | CHAR | 12 | 0 | — | QAENDERER |
|  | `AENDERDAT` | System Date on Which Data Record Was Changed | DATS | 8 | 0 | — | QDATUMAEND |
|  | `ZEITAEND` | System Time at Which Data Record Was Changed | TIMS | 6 | 0 | — | QZEITAEND |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
