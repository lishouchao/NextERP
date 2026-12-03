# QPCD — SAP S/4HANA 表结构

> SAP table QPCD has 5 primary key fields: MANDT,KATALOGART,CODEGRUPPE,CODE,VERSION.

- **字段总数**: 16
- **主键字段**: 5
- **所属模块**: ECC qm
- **数据来源**: datapanda.eu（公开 DDIC 参考）
- **备注**: leanx 无此表字段页，字段结构回填自 datapanda（S/4 口径，跨版本大概率一致，需以 SE11 为准）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `KATALOGART` | Catalog | CHAR | 1 |
| 3 | `CODEGRUPPE` | Code Group | CHAR | 8 |
| 4 | `CODE` | Code | CHAR | 4 |
| 5 | `VERSION` | Version Number | CHAR | 6 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `KATALOGART` | Catalog | CHAR | 1 | 0 | TQ15 | QKATART |
| 🔑 | `CODEGRUPPE` | Code Group | CHAR | 8 | 0 | QPGR | QCODEGRP |
| 🔑 | `CODE` | Code | CHAR | 4 | 0 | — | QCODE |
| 🔑 | `VERSION` | Version Number | CHAR | 6 | 0 | — | QVERSNR |
|  | `GUELTIGAB` | Valid-From Date | DATS | 8 | 0 | — | DATUV |
|  | `FEHLKLASSE` | Defect Class | CHAR | 2 | 0 | TQ17 | QFEHLKLAS |
|  | `ERSTELLER` | Name of User Who Created the Data Record | CHAR | 12 | 0 | — | QERSTELLER |
|  | `E_DATUM` | System Date on Which Data Record Was Created | DATS | 8 | 0 | — | QDATUMERST |
|  | `AENDERER` | Name of User Who Last Changed Data Record | CHAR | 12 | 0 | — | QAENDERER |
|  | `A_DATUM` | System Date on Which Data Record Was Changed | DATS | 8 | 0 | — | QDATUMAEND |
|  | `INAKTIV` | Status of Code Group or Code Record | CHAR | 1 | 0 | — | QINAK |
|  | `VERWENDUNG` | Data Record Is Used | CHAR | 1 | 0 | — | QVERW |
|  | `GELOESCHT` | Data Record Was Deleted | CHAR | 1 | 0 | — | QGEL |
|  | `FOLGEAKTI` | Follow-Up Action | CHAR | 8 | 0 | — | QFOLGEAKTI |
|  | `CODE4ACTIONBOX_REL` | Task Code Is Used for Action Box of Notification | CHAR | 1 | 0 | — | QCODE4ACTIONBOX_REL |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `QPGR` | `CODEGRUPPE` |
| `T000` | `MANDT` |
| `TQ15` | `KATALOGART` |
| `TQ17` | `FEHLKLASSE` |
