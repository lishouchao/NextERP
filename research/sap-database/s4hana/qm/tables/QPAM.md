# QPAM — SAP S/4HANA 表结构

> SAP table QPAM has 4 primary key fields: MANDT,WERKS,KATALOGART,AUSWAHLMGE.

- **字段总数**: 15
- **主键字段**: 4
- **所属模块**: QM 质量管理
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `WERKS` | Plant | CHAR | 4 |
| 3 | `KATALOGART` | Catalog | CHAR | 1 |
| 4 | `AUSWAHLMGE` | Selected Set | CHAR | 8 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `WERKS` | Plant | CHAR | 4 | 0 | T001W | WERKS_D |
| 🔑 | `KATALOGART` | Catalog | CHAR | 1 | 0 | TQ15 | QKATART |
| 🔑 | `AUSWAHLMGE` | Selected Set | CHAR | 8 | 0 | — | QAUSWAHLMG |
|  | `KSP01` | Language Key | LANG | 1 | 0 | T002 | SPRAS |
|  | `KTX01` | Short Description of Selected Set | CHAR | 40 | 0 | — | QKTEXTAM |
|  | `LTEXTV` | Long Text Exists for the Selected Set | CHAR | 1 | 0 | — | QLTEXTMGE |
|  | `ERSTELLER` | Name of User Who Created the Data Record | CHAR | 12 | 0 | — | QERSTELLER |
|  | `E_DATUM` | System Date on Which Data Record Was Created | DATS | 8 | 0 | — | QDATUMERST |
|  | `AENDERER` | Name of User Who Last Changed Data Record | CHAR | 12 | 0 | — | QAENDERER |
|  | `A_DATUM` | System Date on Which Data Record Was Changed | DATS | 8 | 0 | — | QDATUMAEND |
|  | `VERWENDUNG` | Data Record Is Used | CHAR | 1 | 0 | — | QVERW |
|  | `STATUS` | Status of Master Record | CHAR | 1 | 0 | — | QLOESCHKZ1 |
|  | `DEFAULTCODEGR` | Default Code Group | CHAR | 8 | 0 | QPGR | QDEFAULTCODEGRP |
|  | `DEFAULTCODE` | Default Code | CHAR | 4 | 0 | QPCD | QDEFAULTCODE |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `QPCD` | `DEFAULTCODE` |
| `QPGR` | `DEFAULTCODEGR` |
| `T000` | `MANDT` |
| `T001W` | `WERKS` |
| `T002` | `KSP01` |
| `TQ15` | `KATALOGART` |
