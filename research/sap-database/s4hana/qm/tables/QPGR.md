# QPGR — SAP S/4HANA 表结构

> SAP table QPGR has 3 primary key fields: MANDT,KATALOGART,CODEGRUPPE.

- **字段总数**: 10
- **主键字段**: 3
- **所属模块**: QM 质量管理
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `KATALOGART` | Catalog | CHAR | 1 |
| 3 | `CODEGRUPPE` | Code Group | CHAR | 8 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `KATALOGART` | Catalog | CHAR | 1 | 0 | TQ15 | QKATART |
| 🔑 | `CODEGRUPPE` | Code Group | CHAR | 8 | 0 | — | QCODEGRP |
|  | `ERSTELLER` | Name of User Who Created the Data Record | CHAR | 12 | 0 | — | QERSTELLER |
|  | `E_DATUM` | System Date on Which Data Record Was Created | DATS | 8 | 0 | — | QDATUMERST |
|  | `AENDERER` | Name of User Who Last Changed Data Record | CHAR | 12 | 0 | — | QAENDERER |
|  | `A_DATUM` | System Date on Which Data Record Was Changed | DATS | 8 | 0 | — | QDATUMAEND |
|  | `VERWENDUNG` | Data Record Is Used | CHAR | 1 | 0 | — | QVERW |
|  | `INAKTIV` | Status of Code Group or Code Record | CHAR | 1 | 0 | — | QINAK |
|  | `STATUS` | Status of Master Record | CHAR | 1 | 0 | — | QLOESCHKZ1 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `TQ15` | `KATALOGART` |
