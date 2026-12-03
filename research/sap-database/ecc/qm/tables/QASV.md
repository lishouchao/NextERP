# QASV — SAP ECC 表结构

- **字段总数**: 26
- **所属模块**: ECC qm
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDANT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `PRUEFLOS` | Inspection Lot Number | QPLOS | QALS | NUMC | 12 | 0 |
| `VORGLFNR` | Current Node Number from Order Counter APLZL | QLFNKN | — | NUMC | 8 | 0 |
| `MERKNR` | Inspection Characteristic Number | QMERKNRP | — | NUMC | 4 | 0 |
| `PROBENR` | Sample Number | QPROBENR | — | NUMC | 6 | 0 |
| `ERSTELLER` | Name of User Who Created the Data Record | QERSTELLER | — | CHAR | 12 | 0 |
| `ERSTELLDAT` | Date on Which the Data Record Was Created | QDATUMERST | — | DATS | 8 | 0 |
| `AENDERER` | Name of User who Most Recently Changed the Data Record | QAENDERER | — | CHAR | 12 | 0 |
| `AENDERDAT` | Date on Which Data Record Was Changed | QDATUMAEND | — | DATS | 8 | 0 |
| `SATZSTATUS` | Specification Record Status | QSTATUS | TQ76 | CHAR | 1 | 0 |
| `ANNAHMEZ` | Acceptance Number | QANNAHMEZ | — | INT2 | 5 | 0 |
| `RUECKWEZ` | Rejection Number | QRUECKWEZ | — | INT2 | 5 | 0 |
| `KFAKTORNI` | Value Not Initial if Set | QNINITIAL | — | CHAR | 1 | 0 |
| `KFAKTOR` | K-Factor for a Variable Inspection | QKFAKTOR | — | FLTP | 16 | 16 |
| `ANTVERF` | Fraction Calculation | QEANTVERF | TQ72 | CHAR | 2 | 0 |
| `BEWREGEL` | Valuation Rule | QBEWERT | QDFM | CHAR | 2 | 0 |
| `FAKPLANME` | Factor for Converting MatUnitOfMeasure to SampUnitOfMeasure | QUMREN | — | FLTP | 16 | 16 |
| `FAKPROBME` | Factor for Converting SampUnitOfMeasure to MatUnitOfMeasure | QUMRENPME | — | FLTP | 16 | 16 |
| `PROBMGFAK` | Sample Quantity Factor for Sample(Mult. Sample Unit of Msr.) | QPROBEFAK | — | DEC | 5 | 2 |
| `PROBEMGEH` | Sample Unit of Measure | QPROBME | T006 | UNIT | 3 | 0 |
| `STIPROUMF` | Sample Size that Must Be Inspected | QSTIPROUMF | — | INT4 | 10 | 0 |
| `PRUEFUMF` | Quantity to Be Inspected | QPRUEFUMF | — | QUAN | 13 | 3 |
| `MENGENEINH` | Base Unit of Measure for the Sample Unit | QPROBEMGEH | T006 | UNIT | 3 | 0 |
| `QRKNR` | Control Chart Number | QQRKNR | QASH | NUMC | 12 | 0 |
| `PRSTUFE` | Inspection Stage | QPRSTUFE | QDPS | NUMC | 4 | 0 |
| `PRSCHAERFE` | Inspection Severity | QPRSCHAERF | QDEP | NUMC | 3 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T006` | `PROBEMGEH`, `MENGENEINH` |
| `QALS` | `PRUEFLOS` |
| `QASH` | `QRKNR` |
| `QDEP` | `PRSCHAERFE` |
| `QDFM` | `BEWREGEL` |
| `QDPS` | `PRSTUFE` |
| `T000` | `MANDANT` |
| `TQ72` | `ANTVERF` |
| `TQ76` | `SATZSTATUS` |
