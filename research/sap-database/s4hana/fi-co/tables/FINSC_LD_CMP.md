# FINSC_LD_CMP — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table FINSC_LD_CMP.

- **字段总数**: 39
- **主键字段**: 3
- **所属模块**: FI/CO 财务会计与管理会计
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `RLDNR` | Ledger in General Ledger Accounting | CHAR | 2 |
| 3 | `BUKRS` | Company Code | CHAR | 4 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `RLDNR` | Ledger in General Ledger Accounting | CHAR | 2 | 0 | FINSC_LEDGER | FINS_LEDGER |
| 🔑 | `BUKRS` | Company Code | CHAR | 4 | 0 | T001 | BUKRS |
|  | `CURTPH` | Currency Type of Currency 1 | CHAR | 2 | 0 | FINSC_CURTYPE | FINS_CURTYPE_H |
|  | `MLRELINDH` | HSL is relevant in Material Ledger | CHAR | 1 | 0 | — | FINS_ML_CUR_IND_H |
|  | `CURTPK` | Currency Type of Currency 2 | CHAR | 2 | 0 | FINSC_CURTYPE | FINS_CURTYPE_K |
|  | `CURPOSK` | Currency position in NewGL for KSL | CHAR | 1 | 0 | — | FINS_CUR_POS_K |
|  | `MLRELINDK` | KSL is relevant in Material Ledger | CHAR | 1 | 0 | — | FINS_ML_CUR_IND_K |
|  | `CURTPO` | Currency Type of Freely Defined Currency 1 | CHAR | 2 | 0 | FINSC_CURTYPE | FINS_CURTYPE_O |
|  | `CURPOSO` | Currency position in NewGL for OSL | CHAR | 1 | 0 | — | FINS_CUR_POS_O |
|  | `MLRELINDO` | OSL is relevant in Material Ledger | CHAR | 1 | 0 | — | FINS_ML_CUR_IND_O |
|  | `CURTPV` | Currency Type of Freely Defined Currency 2 | CHAR | 2 | 0 | FINSC_CURTYPE | FINS_CURTYPE_V |
|  | `CURPOSV` | Currency position in NewGL for VSL | CHAR | 1 | 0 | — | FINS_CUR_POS_V |
|  | `MLRELINDV` | VSL is relevant in Material Ledger | CHAR | 1 | 0 | — | FINS_ML_CUR_IND_V |
|  | `CURTPB` | Currency Type of Third Freely Defined Currency | CHAR | 2 | 0 | FINSC_CURTYPE | FINS_CURTYPE_B |
|  | `CURPOSB` | Currency position in NewGL for BSL | CHAR | 1 | 0 | — | FINS_CUR_POS_B |
|  | `MLRELINDB` | BSL is relevant in Material Ledger | CHAR | 1 | 0 | — | FINS_ML_CUR_IND_B |
|  | `CURTPC` | Currency Type of Freely Defined Currency 4 | CHAR | 2 | 0 | FINSC_CURTYPE | FINS_CURTYPE_C |
|  | `CURPOSC` | Currency position in NewGL for CSL | CHAR | 1 | 0 | — | FINS_CUR_POS_C |
|  | `MLRELINDC` | CSL is relevant in Material Ledger | CHAR | 1 | 0 | — | FINS_ML_CUR_IND_C |
|  | `CURTPD` | Currency Type of Freely Defined Currency 5 | CHAR | 2 | 0 | FINSC_CURTYPE | FINS_CURTYPE_D |
|  | `CURPOSD` | Currency position in NewGL for DSL | CHAR | 1 | 0 | — | FINS_CUR_POS_D |
|  | `MLRELINDD` | DSL is relevant in Material Ledger | CHAR | 1 | 0 | — | FINS_ML_CUR_IND_D |
|  | `CURTPE` | Currency Type of Freely Defined Currency 6 | CHAR | 2 | 0 | FINSC_CURTYPE | FINS_CURTYPE_E |
|  | `CURPOSE` | Currency position in NewGL for ESL | CHAR | 1 | 0 | — | FINS_CUR_POS_E |
|  | `MLRELINDE` | ESL is relevant in Material Ledger | CHAR | 1 | 0 | — | FINS_ML_CUR_IND_E |
|  | `CURTPF` | Currency Type of Freely Defined Currency 7 | CHAR | 2 | 0 | FINSC_CURTYPE | FINS_CURTYPE_F |
|  | `CURPOSF` | Currency position in NewGL for FSL | CHAR | 1 | 0 | — | FINS_CUR_POS_F |
|  | `MLRELINDF` | FSL is relevant in Material Ledger | CHAR | 1 | 0 | — | FINS_ML_CUR_IND_F |
|  | `CURTPG` | Currency Type of Freely Defined Currency 8 | CHAR | 2 | 0 | FINSC_CURTYPE | FINS_CURTYPE_G |
|  | `CURPOSG` | Currency position in NewGL for GSL | CHAR | 1 | 0 | — | FINS_CUR_POS_G |
|  | `MLRELINDG` | GSL is relevant in Material Ledger | CHAR | 1 | 0 | — | FINS_ML_CUR_IND_G |
|  | `PERIV` | Fiscal Year Variant | CHAR | 2 | 0 | T009 | PERIV |
|  | `PARGLACCTS` | Parallel Accounting Using Additional G/L Accounts | CHAR | 1 | 0 | — | FINS_PARALLEL_GLACCT |
|  | `OPVAR` | Posting Period Variant | CHAR | 4 | 0 | T010O | OPVAR |
|  | `TOYEAR` | Fiscal Year Until which a General Ledger Is Activated | NUMC | 4 | 0 | — | FAGL_TOYEAR |
|  | `WRITE_DOCNR_LD` | Provide a ledger specific doc. number in universal journal | CHAR | 1 | 0 | — | FINS_WRITE_DOCNR_LD |
|  | `ACC_PRINCIPLE` | Accounting Principle for Ledger/Company Code | CHAR | 4 | 0 | TACC_PRINCIPLE | ACC_PRINCIPLE_LD_CMP |
|  | `FUNCTIONAL_CURRENCY` | Functional Currency Type | CHAR | 2 | 0 | FINSC_CURTYPE | FINSC_FUNCTIONAL_CURTYPE |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `FINSC_CURTYPE` | `CURTPH`, `CURTPK`, `CURTPO`, `CURTPV`, `CURTPB`, `CURTPC`, `CURTPD`, `CURTPE` 等 11 个 |
| `FINSC_LEDGER` | `RLDNR` |
| `T000` | `MANDT` |
| `T001` | `BUKRS` |
| `T009` | `PERIV` |
| `T010O` | `OPVAR` |
| `TACC_PRINCIPLE` | `ACC_PRINCIPLE` |
