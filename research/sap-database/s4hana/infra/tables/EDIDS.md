# EDIDS — SAP S/4HANA 表结构

> SAP table EDIDS has 5 primary key fields: MANDT,DOCNUM,LOGDAT,LOGTIM,COUNTR.

- **字段总数**: 26
- **主键字段**: 5
- **所属模块**: 基础设施(跨模块)
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `DOCNUM` | IDoc number | NUMC | 16 |
| 3 | `LOGDAT` | Date of status information | DATS | 8 |
| 4 | `LOGTIM` | Time of status information | TIMS | 6 |
| 5 | `COUNTR` | IDoc status counter | NUMC | 16 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | * | MANDT |
| 🔑 | `DOCNUM` | IDoc number | NUMC | 16 | 0 | — | EDI_DOCNUM |
| 🔑 | `LOGDAT` | Date of status information | DATS | 8 | 0 | — | EDI_LOGDAT |
| 🔑 | `LOGTIM` | Time of status information | TIMS | 6 | 0 | — | EDI_LOGTIM |
| 🔑 | `COUNTR` | IDoc status counter | NUMC | 16 | 0 | — | EDI_COUNTR |
|  | `CREDAT` | Date status record was created | DATS | 8 | 0 | — | EDI_CREDAT |
|  | `CRETIM` | Time status record was created | TIMS | 6 | 0 | — | EDI_CRETIM |
|  | `STATUS` | Status of IDoc | CHAR | 2 | 0 | * | EDI_STATUS |
|  | `UNAME` | User Name | CHAR | 12 | 0 | — | EDI_UNAME |
|  | `REPID` | Program Name | CHAR | 30 | 0 | — | EDI_REPID |
|  | `ROUTID` | Name of subroutine (routine, function module) | CHAR | 30 | 0 | — | EDI_ROUTID |
|  | `STACOD` | Status code | CHAR | 8 | 0 | — | EDI_STACOD |
|  | `STATXT` | Text for status code | CHAR | 70 | 0 | — | EDI_STATX_ |
|  | `SEGNUM` | Number of SAP segment | NUMC | 6 | 0 | — | IDOCSSGNUM |
|  | `SEGFLD` | Field Name in SAP Segment | CHAR | 30 | 0 | — | EDI_SEGFLD |
|  | `STAPA1` | Parameter 1 | CHAR | 50 | 0 | — | EDI_STAPA1 |
|  | `STAPA2` | Parameter 2 | CHAR | 50 | 0 | — | EDI_STAPA2 |
|  | `STAPA3` | Parameter 3 | CHAR | 50 | 0 | — | EDI_STAPA3 |
|  | `STAPA4` | Parameter 4 | CHAR | 50 | 0 | — | EDI_STAPA4 |
|  | `STATYP` | Type of system error message (A, W, E, S, I) | CHAR | 1 | 0 | — | EDI_SYMSTY |
|  | `STAMQU` | Status message qualifier | CHAR | 3 | 0 | — | EDI_STAMQU |
|  | `STAMID` | Status message ID | CHAR | 20 | 0 | — | EDI_STAMID |
|  | `STAMNO` | Status message number | NUMC | 3 | 0 | — | EDI_STAMNO |
|  | `TID` | Transaction ID | CHAR | 24 | 0 | — | EDI_TID |
|  | `APPL_LOG` | Application Log | CHAR | 20 | 0 | — | EDI_ALOG |
|  | `_DATAAGING` | Data Filter Value for Data Aging | DATS | 8 | 0 | — | DATA_TEMPERATURE |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
