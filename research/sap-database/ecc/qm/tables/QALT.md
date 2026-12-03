# QALT — SAP ECC 表结构

- **字段总数**: 22
- **所属模块**: ECC qm
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDANT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `PRUEFLOS` | Inspection Lot Number | QPLOS | QALS | NUMC | 12 | 0 |
| `TEILLOS` | Partial lot number | QTLOS | — | NUMC | 6 | 0 |
| `OBJNR` | Object number | J_OBJNR | ONR00 | CHAR | 22 | 0 |
| `LS_POSNR` | Delivery Item | POSNR_VL | VBUP | NUMC | 6 | 0 |
| `MATNR` | Material Number | MATNR | MARA | CHAR | 18 | 0 |
| `CHARG` | Batch Number | CHARG_D | MCH1 | CHAR | 10 | 0 |
| `LAGORTCHRG` | Storage Location | LGORT_D | T001L | CHAR | 4 | 0 |
| `MENGENEINH` | Base Unit of Measure for The Inspection Lot Quantity | QLOSMENGEH | T006 | UNIT | 3 | 0 |
| `MENGE` | Partial lot quantity | QMENGETLOS | — | QUAN | 13 | 3 |
| `MENGEIST` | Actual Lot Quantity | QLMENGEIST | — | QUAN | 13 | 3 |
| `KTEXTTLOS` | Short Text for Partial Lot | QTXTTL | — | CHAR | 40 | 0 |
| `LTEXTKZ` | ID: Long text exists for partial lot | QLTEXTTLOS | — | CHAR | 1 | 0 |
| `PRUEFER` | Name of the Inspector | QPRUEFER | — | CHAR | 12 | 0 |
| `ENSTEHDAT` | Date of Lot Creation | QENTST | — | DATS | 8 | 0 |
| `ENSTEHZEIT` | Time at which partial lot was created | QZEITENSTE | — | TIMS | 6 | 0 |
| `ERSTELLER` | Name of Person who Created the Object | ERNAM | — | CHAR | 12 | 0 |
| `ERSTELDAT` | Date on Which Record Was Created | ERDAT | — | DATS | 8 | 0 |
| `ERSTELZEIT` | Time at which data record was created | QZEITERSTL | — | TIMS | 6 | 0 |
| `AENDERER` | Name of Person Who Changed Object | AENAM | — | CHAR | 12 | 0 |
| `AENDERDAT` | Changed On | AEDAT | — | DATS | 8 | 0 |
| `AENDERZEIT` | Time at which data record was last changed | QZEITAEND | — | TIMS | 6 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `MARA` | `MATNR` |
| `MCH1` | `CHARG` |
| `ONR00` | `OBJNR` |
| `QALS` | `PRUEFLOS` |
| `T000` | `MANDANT` |
| `T001L` | `LAGORTCHRG` |
| `T006` | `MENGENEINH` |
| `VBUP` | `LS_POSNR` |
