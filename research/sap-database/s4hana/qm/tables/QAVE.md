# QAVE — SAP S/4HANA 表结构

> SAP table QAVE has 4 primary key fields: MANDANT,PRUEFLOS,KZART,ZAEHLER.

- **字段总数**: 27
- **主键字段**: 4
- **所属模块**: QM 质量管理
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDANT` | Client | CLNT | 3 |
| 2 | `PRUEFLOS` | Inspection Lot Number | NUMC | 12 |
| 3 | `KZART` | Inspection Lot, Partial Lot, Single Unit, Interval | CHAR | 1 |
| 4 | `ZAEHLER` | Counter for Usage Decision | CHAR | 6 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDANT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `PRUEFLOS` | Inspection Lot Number | NUMC | 12 | 0 | QALS | QPLOS |
| 🔑 | `KZART` | Inspection Lot, Partial Lot, Single Unit, Interval | CHAR | 1 | 0 | — | QKZART |
| 🔑 | `ZAEHLER` | Counter for Usage Decision | CHAR | 6 | 0 | — | QVEZAEHLER |
|  | `VKATART` | Catalog | CHAR | 1 | 0 | TQ15 | QKATART |
|  | `VWERKS` | Plant | CHAR | 4 | 0 | T001W | WERKS_D |
|  | `VAUSWAHLMG` | Selected Set of the Usage Decision | CHAR | 8 | 0 | QPAM | QVMENGE |
|  | `VCODEGRP` | Code Group of the Usage Decision | CHAR | 8 | 0 | QPGR | QVGRUPPE |
|  | `VCODE` | Usage Decision Code | CHAR | 4 | 0 | QPCD | QVCODE |
|  | `VERSIONAM` | Version Number of the Selected Set Record | CHAR | 6 | 0 | — | QVERSVE |
|  | `VERSIONCD` | Version Number of the Code Record | CHAR | 6 | 0 | — | QVERSNRCD |
|  | `VBEWERTUNG` | Code Valuation | CHAR | 1 | 0 | — | QBEWERTUNG |
|  | `DBEWERTUNG` | Dynamic Modif. Valuation According to Worst Case Principle | CHAR | 1 | 0 | — | QDBEWERT |
|  | `VFOLGEAKTI` | Follow-Up Action | CHAR | 8 | 0 | TQ07 | QFOLGEAKTI |
|  | `QKENNZAHL` | Quality Score | DEC | 3 | 0 | — | QKENNZAHL |
|  | `LTEXTKZ` | Long Text for Usage Decision | CHAR | 1 | 0 | — | QLTEXTAVE |
|  | `VNAME` | Person Who Made the Usage Decision | CHAR | 12 | 0 | — | QVNAME |
|  | `VDATUM` | System Date When Usage Decision Was Recorded | DATS | 8 | 0 | — | QVEDATUM |
|  | `VEZEITERF` | System Time When Usage Decision Was Recorded | TIMS | 6 | 0 | — | QVEZEITERF |
|  | `VAENAME` | Person Who Changed the Usage Decision | CHAR | 12 | 0 | — | QVAENAME |
|  | `VAEDATUM` | System Date When Usage Decision Changed | DATS | 8 | 0 | — | QVAEDATUM |
|  | `VEZEITAEN` | System Time When Usage Decision Changed | TIMS | 6 | 0 | — | QVEZEITAEN |
|  | `STAFO` | Update Group for statistics update | CHAR | 6 | 0 | TMCB | STAFO |
|  | `TEILLOS` | Partial Lot Number | NUMC | 6 | 0 | QALT | QTLOS |
|  | `VORGLFNR` | Current Node Number from Order Counter | NUMC | 8 | 0 | — | QLFNKN |
|  | `QFOL_UP_EXE` | Follow-Up Action Execution Status | CHAR | 1 | 0 | — | QFOL_UP_EXE |
|  | `DUMMY_QAVE_INCL_EEW_PS` | Dummy function in length 1 | CHAR | 1 | 0 | — | DUMMY |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `QALS` | `PRUEFLOS` |
| `QALT` | `TEILLOS` |
| `QPAM` | `VAUSWAHLMG` |
| `QPCD` | `VCODE` |
| `QPGR` | `VCODEGRP` |
| `T000` | `MANDANT` |
| `T001W` | `VWERKS` |
| `TMCB` | `STAFO` |
| `TQ07` | `VFOLGEAKTI` |
| `TQ15` | `VKATART` |
