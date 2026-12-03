# QDFB — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table QDFB.

- **字段总数**: 11
- **主键字段**: 2
- **所属模块**: QM 质量管理
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `FBKEY` | Identifier for the Sample Determination Rule | CHAR | 2 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `FBKEY` | Identifier for the Sample Determination Rule | CHAR | 2 | 0 | — | QFBKEY |
|  | `FBNAME` | Name of Function Module | CHAR | 30 | 0 | TFDIR | QFBNAME |
|  | `KZTAB` | Sample from a Sampling Scheme | CHAR | 1 | 0 | — | QKZTAB |
|  | `KZANT` | Percentage Sample | CHAR | 1 | 0 | — | QKZANT |
|  | `KZFIX` | Fixed Sample | CHAR | 1 | 0 | — | QKZFIX |
|  | `KZ100` | 100% Inspection | CHAR | 1 | 0 | — | QKZ100 |
|  | `ERSTELLER` | Name of User Who Created the Data Record | CHAR | 12 | 0 | — | QERSTELLER |
|  | `AENDERER` | Name of User Who Last Changed Data Record | CHAR | 12 | 0 | — | QAENDERER |
|  | `ERSTELLDAT` | System Date on Which Data Record Was Created | DATS | 8 | 0 | — | QDATUMERST |
|  | `AENDERDAT` | System Date on Which Data Record Was Changed | DATS | 8 | 0 | — | QDATUMAEND |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `TFDIR` | `FBNAME` |
