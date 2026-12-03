# TKKAA — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table TKKAA.

- **字段总数**: 13
- **主键字段**: 2
- **所属模块**: FI/CO 财务会计与管理会计
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `ABGSL` | Results Analysis Key | CHAR | 6 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `ABGSL` | Results Analysis Key | CHAR | 6 | 0 | — | ABGR_SCHL_CUST |
|  | `SLERG` | Results Analysis Key for Results Analysis | CHAR | 1 | 0 | — | SL_ERG_KZ |
|  | `SLAIB` | Results Analysis Key for Asset Under Construction | CHAR | 1 | 0 | — | SL_AIB_KZ |
|  | `SLWIPI` | Results Analysis Key for WIP at Actual Costs | CHAR | 1 | 0 | — | SL_WIPI_KZ |
|  | `SLWIPP` | Results Analysis Key for WIP at Plan Costs/Reporting Points | CHAR | 1 | 0 | — | SL_WIPP_KZ |
|  | `RFLG1` | Key for Event Based Revenue Recognition | CHAR | 1 | 0 | — | SL_TBRR_IND |
|  | `RFLG2` | Key for Event Based WIP | CHAR | 1 | 0 | — | SL_EBW_IND |
|  | `RFLG3` | Reserved for SAP Development | CHAR | 1 | 0 | — | RESERV_FLG |
|  | `RFLG4` | Reserved for SAP Development | CHAR | 1 | 0 | — | RESERV_FLG |
|  | `RFLG5` | Reserved for SAP Development | CHAR | 1 | 0 | — | RESERV_FLG |
|  | `TBRR_AREA` | Area of recognition key | CHAR | 4 | 0 | — | FINS_TRR_REC_KEY_AREA |
|  | `TBRR_HIDE` | Show or hide revenue recognition key | CHAR | 1 | 0 | — | FINS_TRR_REC_KEY_HIDE |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
