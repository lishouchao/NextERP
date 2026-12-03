# PBIM — SAP S/4HANA 表结构

> SAP table PBIM has 6 primary key fields: MANDT,MATNR,WERKS,BEDAE,VERSB,PBDNR.

- **字段总数**: 36
- **主键字段**: 6
- **所属模块**: PP 生产计划
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `MATNR` | Material Number | CHAR | 40 |
| 3 | `WERKS` | Plant | CHAR | 4 |
| 4 | `BEDAE` | Requirements type | CHAR | 4 |
| 5 | `VERSB` | Version Number for Independent Requirements | CHAR | 2 |
| 6 | `PBDNR` | Requirements Plan | CHAR | 10 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `MATNR` | Material Number | CHAR | 40 | 0 | MARA | MATNR |
| 🔑 | `WERKS` | Plant | CHAR | 4 | 0 | T001W | WERKS_D |
| 🔑 | `BEDAE` | Requirements type | CHAR | 4 | 0 | — | BEDAE |
| 🔑 | `VERSB` | Version Number for Independent Requirements | CHAR | 2 | 0 | — | VERSB |
| 🔑 | `PBDNR` | Requirements Plan | CHAR | 10 | 0 | — | PBDNR |
|  | `BDZEI` | Independent Requirements Pointer | NUMC | 12 | 0 | PBED | BDZEI |
|  | `ZUVKZ` | Consumption Indicator | CHAR | 1 | 0 | — | DZUVKZ |
|  | `VERVS` | Indicator: Version Active | CHAR | 1 | 0 | — | VERVS |
|  | `VERKZ` | Consumption indicator for planning requirements | CHAR | 1 | 0 | — | VERVP |
|  | `ZUOKR` | Criterion for allocation | CHAR | 16 | 0 | — | DZUOKR |
|  | `PLNKZ` | Planning Indicator | CHAR | 1 | 0 | — | PLNKZ |
|  | `TXTKZ` | Long Text Exists | CHAR | 1 | 0 | — | TXTKZ |
|  | `LOEVR` | Deletion Indicator | CHAR | 1 | 0 | — | LOEVR |
|  | `UEBKZ` | Indicator: data copied | CHAR | 1 | 0 | — | UEBKZ |
|  | `DATLP` | Date | DATS | 8 | 0 | — | DATUM |
|  | `UHRLP` | Time | TIMS | 6 | 0 | — | UZEIT |
|  | `AGGPB` | Aggregation indicator for planned independent requirements | CHAR | 1 | 0 | — | AGGPB |
|  | `PLSCN` | Planning Scenario in Long-Term Planning | NUMC | 3 | 0 | — | PLSCN |
|  | `VRSIO` | Version number in the information structure | CHAR | 3 | 0 | — | VRSIO |
|  | `MCINF` | Name of information structure | CHAR | 8 | 0 | — | MCINF |
|  | `STFNA` | Field name in the generated DDIC structure | CHAR | 30 | 0 | — | STFNA |
|  | `OPLKZ` | With no MRP | CHAR | 1 | 0 | — | OPLKZ |
|  | `MCINC` | Name of info structure - characteristic values | CHAR | 8 | 0 | — | MCINC |
|  | `VRSIC` | Version number in the information structure | CHAR | 3 | 0 | — | VRSIO |
|  | `KNTTP` | Account Assignment Category | CHAR | 1 | 0 | — | KNTTP |
|  | `SOBKZ` | Special Stock Indicator | CHAR | 1 | 0 | — | SOBKZ |
|  | `KZVBR` | Consumption posting | CHAR | 1 | 0 | — | KZVBR |
|  | `PSPEL` | Work Breakdown Structure Element (WBS Element) | NUMC | 8 | 0 | — | PS_PSP_PNR |
|  | `KDPOS` | Item number in Sales Order | NUMC | 6 | 0 | — | KDPOS |
|  | `KDAUF` | Sales Order Number | CHAR | 10 | 0 | — | KDAUF |
|  | `PROFILID` | Name of planning profile | NUMC | 12 | 0 | — | PROFILID |
|  | `KZBWS` | Valuation of Special Stock | CHAR | 1 | 0 | — | KZBWS |
|  | `PBDNR_EXT` | External Requirements Plan ID | CHAR | 10 | 0 | — | PBDNR_EXT |
|  | `SGT_RCAT` | Requirement Segment | CHAR | 40 | 0 | — | SGT_RCAT |
|  | `LASTCHANGEDTS` | UTC Time Stamp in Long Form (YYYYMMDDhhmmssmmmuuun) | DEC | 21 | 7 | — | TIMESTAMPL |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `MARA` | `MATNR` |
| `PBED` | `BDZEI` |
| `T000` | `MANDT` |
| `T001W` | `WERKS` |
