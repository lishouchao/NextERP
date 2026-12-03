# PBED — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table PBED.

- **字段总数**: 30
- **主键字段**: 3
- **所属模块**: PP 生产计划
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `BDZEI` | Independent Requirements Pointer | NUMC | 12 |
| 3 | `PDATU` | Delivery/order finish date | DATS | 8 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `BDZEI` | Independent Requirements Pointer | NUMC | 12 | 0 | — | BDZEI |
| 🔑 | `PDATU` | Delivery/order finish date | DATS | 8 | 0 | — | DAT01 |
|  | `WDATU` | Reqstd date | DATS | 8 | 0 | — | WDATU |
|  | `AENAM` | Name of Person Who Changed Object | CHAR | 12 | 0 | — | AENAM |
|  | `LAEDA` | Date of Last Change | DATS | 8 | 0 | — | LAEDA |
|  | `MEINS` | Base Unit of Measure | UNIT | 3 | 0 | T006 | MEINS |
|  | `PLNMG` | Planned quantity | QUAN | 13 | 3 | — | PLNMG |
|  | `ENTMG` | Withdrawal Quantity | QUAN | 13 | 3 | — | ENTMG |
|  | `UPLMG` | Originally planned quantity | QUAN | 13 | 3 | — | UPLMG |
|  | `ENTLI` | Date type (day, week, month, interval) | CHAR | 1 | 0 | — | PRGRS |
|  | `ENTLU` | Period indicator (day, week, month, posting period) | CHAR | 1 | 0 | — | ENTLU |
|  | `PERXX` | Planning period | CHAR | 6 | 0 | — | PERXX |
|  | `SERNR` | BOM explosion number | CHAR | 8 | 0 | — | SERNR |
|  | `VERID` | Production Version | CHAR | 4 | 0 | — | VERID |
|  | `ERFME` | Unit of entry | UNIT | 3 | 0 | — | ERFME |
|  | `ERFMG` | Quantity in unit of entry | QUAN | 13 | 3 | — | ERFMG |
|  | `UMREZ` | Numerator for Conversion to Base Units of Measure | DEC | 5 | 0 | — | UMREZ |
|  | `UMREN` | Denominator for conversion to base units of measure | DEC | 5 | 0 | — | UMREN |
|  | `FIXMG` | Planned quantity | QUAN | 13 | 3 | — | PLNMG |
|  | `TXTET` | Long Text Exists | CHAR | 1 | 0 | — | TXTKZ |
|  | `LOEVR` | Deletion Indicator | CHAR | 1 | 0 | — | LOEVR |
|  | `CUOBJ` | Configuration (internal object number) | NUMC | 18 | 0 | — | CUOBJ |
|  | `STPKT` | Supporting point for independent requirements | CHAR | 1 | 0 | — | STPKT |
|  | `TECHS` | Parameter Variant/Standard Variant | CHAR | 12 | 0 | — | TECHS |
|  | `ACC_PAST` | Indicator: Accepted Forecast Demand in the Past | CHAR | 1 | 0 | — | PPH_ACC_FCDM_PAST |
|  | `FSH_SEASON_YEAR` | Season Year | CHAR | 4 | 0 | — | FSH_SAISJ |
|  | `FSH_SEASON` | Season | CHAR | 10 | 0 | — | FSH_SAISO |
|  | `FSH_COLLECTION` | Fashion Collection | CHAR | 10 | 0 | * | FSH_COLLECTION |
|  | `FSH_THEME` | Fashion Theme | CHAR | 10 | 0 | — | FSH_THEME |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T006` | `MEINS` |
