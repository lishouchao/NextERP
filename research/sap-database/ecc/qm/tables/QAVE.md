# QAVE — SAP ECC 表结构

- **字段总数**: 25
- **所属模块**: ECC qm
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDANT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `PRUEFLOS` | Inspection Lot Number | QPLOS | QALS | NUMC | 12 | 0 |
| `KZART` | Inspection Lot, Partial Lot, Single Unit, Interval | QKZART | — | CHAR | 1 | 0 |
| `ZAEHLER` | Counter for Usage Decision | QVEZAEHLER | — | CHAR | 6 | 0 |
| `VKATART` | Catalog | QKATART | TQ15 | CHAR | 1 | 0 |
| `VWERKS` | Plant | WERKS_D | T001W | CHAR | 4 | 0 |
| `VAUSWAHLMG` | Selected Set of the Usage Decision | QVMENGE | QPAM | CHAR | 8 | 0 |
| `VCODEGRP` | Code Group of the Usage Decision | QVGRUPPE | QPGR | CHAR | 8 | 0 |
| `VCODE` | Usage Decision Code | QVCODE | QPCD | CHAR | 4 | 0 |
| `VERSIONAM` | Version Number of the Selected Set Record | QVERSVE | — | CHAR | 6 | 0 |
| `VERSIONCD` | Version Number of the Code Record | QVERSNRCD | — | CHAR | 6 | 0 |
| `VBEWERTUNG` | Code Valuation | QBEWERTUNG | — | CHAR | 1 | 0 |
| `DBEWERTUNG` | Dynamic Modif. Valuation According to Worst Case Principle | QDBEWERT | — | CHAR | 1 | 0 |
| `VFOLGEAKTI` | Follow-Up Action | QFOLGEAKTI | TQ07 | CHAR | 8 | 0 |
| `QKENNZAHL` | Quality Score | QKENNZAHL | — | DEC | 3 | 0 |
| `LTEXTKZ` | Long Text for Usage Decision | QLTEXTAVE | — | CHAR | 1 | 0 |
| `VNAME` | Person who Made the Usage Decision | QVNAME | — | CHAR | 12 | 0 |
| `VDATUM` | Date of Code Used for Usage Decision | QVEDATUM | — | DATS | 8 | 0 |
| `VEZEITERF` | Time when Usage Decision Was Recorded | QVEZEITERF | — | TIMS | 6 | 0 |
| `VAENAME` | Person who Changed the Usage Decision | QVAENAME | — | CHAR | 12 | 0 |
| `VAEDATUM` | Change Date of Usage Decision | QVAEDATUM | — | DATS | 8 | 0 |
| `VEZEITAEN` | Time when Usage Decision Changed | QVEZEITAEN | — | TIMS | 6 | 0 |
| `STAFO` | Update group for statistics update | STAFO | TMCB | CHAR | 6 | 0 |
| `TEILLOS` | Partial lot number | QTLOS | QALT | NUMC | 6 | 0 |
| `VORGLFNR` | Current Node Number from Order Counter APLZL | QLFNKN | — | NUMC | 8 | 0 |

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
