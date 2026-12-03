# MCHB — SAP S/4HANA 表结构

> SAP table MCHB has 5 primary key fields: MANDT,MATNR,WERKS,LGORT,CHARG.

- **字段总数**: 55
- **主键字段**: 5
- **所属模块**: MM 物料管理
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `MATNR` | Material Number | CHAR | 40 |
| 3 | `WERKS` | Plant | CHAR | 4 |
| 4 | `LGORT` | Storage location | CHAR | 4 |
| 5 | `CHARG` | Batch Number | CHAR | 10 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `MATNR` | Material Number | CHAR | 40 | 0 | MARA | MATNR |
| 🔑 | `WERKS` | Plant | CHAR | 4 | 0 | MARC | WERKS_D |
| 🔑 | `LGORT` | Storage location | CHAR | 4 | 0 | MARD | LGORT_D |
| 🔑 | `CHARG` | Batch Number | CHAR | 10 | 0 | MCHA | CHARG_D |
|  | `LVORM` | Deletion Flag for All Data on a Batch Stock | CHAR | 1 | 0 | — | LVOCB |
|  | `ERSDA` | Created On | DATS | 8 | 0 | — | ERSDA |
|  | `ERNAM` | Name of Person Responsible for Creating the Object | CHAR | 12 | 0 | — | ERNAM |
|  | `LAEDA` | Date of Last Change | DATS | 8 | 0 | — | LAEDA |
|  | `AENAM` | Name of Person Who Changed Object | CHAR | 12 | 0 | — | AENAM |
|  | `LFGJA` | Fiscal Year of Current Period | NUMC | 4 | 0 | — | LFGJA |
|  | `LFMON` | Current period (posting period) | NUMC | 2 | 0 | — | LFMON |
|  | `SPERC` | Physical Inventory Blocking Indicator | CHAR | 1 | 0 | — | SPERR |
|  | `CLABS` | Valuated Unrestricted-Use Stock | QUAN | 13 | 3 | — | LABST |
|  | `CUMLM` | Stock in transfer (from one storage location to another) | QUAN | 13 | 3 | — | UMLMD |
|  | `CINSM` | Stock in Quality Inspection | QUAN | 13 | 3 | — | INSME |
|  | `CEINM` | Total Stock of All Restricted Batches | QUAN | 13 | 3 | — | EINME |
|  | `CSPEM` | Blocked Stock | QUAN | 13 | 3 | — | SPEME |
|  | `CRETM` | Blocked Stock Returns | QUAN | 13 | 3 | — | RETME |
|  | `CVMLA` | Valuated unrestricted-use stock in previous period | QUAN | 13 | 3 | — | VMLAB |
|  | `CVMUM` | Stock in Transfer in Previous Period | QUAN | 13 | 3 | — | VMUML |
|  | `CVMIN` | Stock in Quality Inspection in Previous Period | QUAN | 13 | 3 | — | VMINS |
|  | `CVMEI` | Restricted-Use Stock in Previous Period | QUAN | 13 | 3 | — | VMEIN |
|  | `CVMSP` | Blocked stock of previous period | QUAN | 13 | 3 | — | VMSPE |
|  | `CVMRE` | Blocked Stock Returns in Previous Period | QUAN | 13 | 3 | — | VMRET |
|  | `KZICL` | Physical inventory indicator for whse stock in current year | CHAR | 3 | 0 | — | KZILL |
|  | `KZICQ` | Phys. inventory ind. f. stock in qual. insp. in current year | CHAR | 3 | 0 | — | KZILQ |
|  | `KZICE` | Physical inventory indicator for restricted-use stock | CHAR | 3 | 0 | — | KZILE |
|  | `KZICS` | Physical inventory indicator for blocked stock | CHAR | 3 | 0 | — | KZILS |
|  | `KZVCL` | Physical inventory indicator for stock in previous year | CHAR | 3 | 0 | — | KZVLL |
|  | `KZVCQ` | Phys. inventory ind. f. stock in qual. insp. in prev. period | CHAR | 3 | 0 | — | KZVLQ |
|  | `KZVCE` | Physical inventory ind. for restricted-use stock, prev.pd | CHAR | 3 | 0 | — | KZVLE |
|  | `KZVCS` | Phys. inventory indicator for blocked stock in prev. period | CHAR | 3 | 0 | — | KZVLS |
|  | `HERKL` | Country/Region of Origin of Material (Non-Preferential Ori.) | CHAR | 3 | 0 | T005 | HERKL |
|  | `CHDLL` | Date of Last Posted Count | DATS | 8 | 0 | — | DLINL |
|  | `CHJIN` | Fiscal year of current physical inventory indicator | NUMC | 4 | 0 | — | GJINV |
|  | `CHRUE` | MCHBH rec. already exists for per. before last of MCHB per. | CHAR | 1 | 0 | — | CHRUE |
|  | `SGT_SCAT` | Stock Segment | CHAR | 40 | 0 | — | SGT_SCAT |
|  | `FSH_SEASON_YEAR` | Season Year | CHAR | 4 | 0 | — | FSH_SAISJ |
|  | `FSH_SEASON` | Season | CHAR | 10 | 0 | — | FSH_SAISO |
|  | `FSH_COLLECTION` | Fashion Collection | CHAR | 10 | 0 | * | FSH_COLLECTION |
|  | `FSH_THEME` | Fashion Theme | CHAR | 10 | 0 | — | FSH_THEME |
|  | `FSH_SALLOC_QTY` | Allocated Stock Quantity | QUAN | 13 | 3 | — | FSH_SALLOC_QTY |
|  | `/CWM/CLABS` | Valuated Unrestricted-Use Stock | QUAN | 13 | 3 | — | LABST |
|  | `/CWM/CINSM` | Stock in Quality Inspection | QUAN | 13 | 3 | — | INSME |
|  | `/CWM/CEINM` | Total Stock of All Restricted Batches | QUAN | 13 | 3 | — | EINME |
|  | `/CWM/CSPEM` | Blocked Stock | QUAN | 13 | 3 | — | SPEME |
|  | `/CWM/CRETM` | Blocked Stock Returns | QUAN | 13 | 3 | — | RETME |
|  | `/CWM/CUMLM` | Stock in transfer (from one storage location to another) | QUAN | 13 | 3 | — | UMLMD |
|  | `/CWM/CVMLA` | Valuated unrestricted-use stock in previous period | QUAN | 13 | 3 | — | VMLAB |
|  | `/CWM/CVMIN` | Stock in Quality Inspection in Previous Period | QUAN | 13 | 3 | — | VMINS |
|  | `/CWM/CVMEI` | Restricted-Use Stock in Previous Period | QUAN | 13 | 3 | — | VMEIN |
|  | `/CWM/CVMSP` | Blocked stock of previous period | QUAN | 13 | 3 | — | VMSPE |
|  | `/CWM/CVMRE` | Blocked Stock Returns in Previous Period | QUAN | 13 | 3 | — | VMRET |
|  | `/CWM/CVMUM` | Stock in Transfer in Previous Period | QUAN | 13 | 3 | — | VMUML |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `MARA` | `MATNR` |
| `MARC` | `WERKS` |
| `MARD` | `LGORT` |
| `MCHA` | `CHARG` |
| `T000` | `MANDT` |
| `T005` | `HERKL` |
