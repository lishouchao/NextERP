# QASV — SAP S/4HANA 表结构

> SAP table QASV has 5 primary key fields: MANDANT,PRUEFLOS,VORGLFNR,MERKNR,PROBENR.

- **字段总数**: 27
- **主键字段**: 5
- **所属模块**: QM 质量管理
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDANT` | Client | CLNT | 3 |
| 2 | `PRUEFLOS` | Inspection Lot Number | NUMC | 12 |
| 3 | `VORGLFNR` | Current Node Number from Order Counter | NUMC | 8 |
| 4 | `MERKNR` | Inspection Characteristic Number | NUMC | 4 |
| 5 | `PROBENR` | Inspection Sample Number | NUMC | 6 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDANT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `PRUEFLOS` | Inspection Lot Number | NUMC | 12 | 0 | QALS | QPLOS |
| 🔑 | `VORGLFNR` | Current Node Number from Order Counter | NUMC | 8 | 0 | — | QLFNKN |
| 🔑 | `MERKNR` | Inspection Characteristic Number | NUMC | 4 | 0 | — | QMERKNRP |
| 🔑 | `PROBENR` | Inspection Sample Number | NUMC | 6 | 0 | — | QPROBENR |
|  | `ERSTELLER` | Name of User Who Created the Data Record | CHAR | 12 | 0 | — | QERSTELLER |
|  | `ERSTELLDAT` | System Date on Which Data Record Was Created | DATS | 8 | 0 | — | QDATUMERST |
|  | `AENDERER` | Name of User Who Last Changed Data Record | CHAR | 12 | 0 | — | QAENDERER |
|  | `AENDERDAT` | System Date on Which Data Record Was Changed | DATS | 8 | 0 | — | QDATUMAEND |
|  | `SATZSTATUS` | Specification Record Status | CHAR | 1 | 0 | TQ76 | QSTATUS |
|  | `ANNAHMEZ` | Acceptance Number | INT2 | 5 | 0 | — | QANNAHMEZ |
|  | `RUECKWEZ` | Rejection Number | INT2 | 5 | 0 | — | QRUECKWEZ |
|  | `KFAKTORNI` | Value Not Initial if Set | CHAR | 1 | 0 | — | QNINITIAL |
|  | `KFAKTOR` | K-Factor for a Variable Inspection | FLTP | 16 | 16 | — | QKFAKTOR |
|  | `ANTVERF` | Fraction Calculation | CHAR | 2 | 0 | TQ72 | QEANTVERF |
|  | `BEWREGEL` | Valuation Rule | CHAR | 2 | 0 | QDFM | QBEWERT |
|  | `FAKPLANME` | Factor for Converting MatUnitOfMeasure to SampUnitOfMeasure | FLTP | 16 | 16 | — | QUMREN |
|  | `FAKPROBME` | Factor for Converting SampUnitOfMeasure to  MatUnitOfMeasure | FLTP | 16 | 16 | — | QUMRENPME |
|  | `PROBMGFAK` | Sample Quantity Factor for Sample(Mult. Sample Unit of Msr.) | DEC | 5 | 2 | — | QPROBEFAK |
|  | `PROBEMGEH` | Sample Unit of Measure | UNIT | 3 | 0 | T006 | QPROBME |
|  | `STIPROUMF` | Sample Size that Must Be Inspected | INT4 | 10 | 0 | — | QSTIPROUMF |
|  | `PRUEFUMF` | Quantity to Be Inspected | QUAN | 13 | 3 | — | QPRUEFUMF |
|  | `MENGENEINH` | Base Unit of Measure for Sample Unit | UNIT | 3 | 0 | T006 | QPROBEMGEH |
|  | `QRKNR` | Control Chart Number | NUMC | 12 | 0 | QASH | QQRKNR |
|  | `PRSTUFE` | Inspection Stage | NUMC | 4 | 0 | QDPS | QPRSTUFE |
|  | `PRSCHAERFE` | Inspection Severity | NUMC | 3 | 0 | QDEP | QPRSCHAERF |
|  | `DUMMY_QASV_INCL_EEW_PS` | Dummy function in length 1 | CHAR | 1 | 0 | — | DUMMY |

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
