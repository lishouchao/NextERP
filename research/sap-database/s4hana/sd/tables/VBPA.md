# VBPA — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table VBPA.

- **字段总数**: 31
- **主键字段**: 4
- **所属模块**: SD 销售与分销
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `VBELN` | Sales and Distribution Document Number | CHAR | 10 |
| 3 | `POSNR` | Item number of the SD document | NUMC | 6 |
| 4 | `PARVW` | Partner Function | CHAR | 2 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `VBELN` | Sales and Distribution Document Number | CHAR | 10 | 0 | — | VBELN |
| 🔑 | `POSNR` | Item number of the SD document | NUMC | 6 | 0 | — | POSNR |
| 🔑 | `PARVW` | Partner Function | CHAR | 2 | 0 | TPAR | PARVW |
|  | `KUNNR` | Customer Number | CHAR | 10 | 0 | KNA1 | KUNNR |
|  | `LIFNR` | Account Number of Supplier | CHAR | 10 | 0 | LFA1 | LIFNR |
|  | `PERNR` | Personnel Number | NUMC | 8 | 0 | — | PERNR_D |
|  | `PARNR` | Number of Contact Person | NUMC | 10 | 0 | — | PARNR |
|  | `ADRNR` | Address | CHAR | 10 | 0 | — | ADRNR |
|  | `ABLAD` | Unloading Point | CHAR | 25 | 0 | — | ABLAD |
|  | `LAND1` | Country/Region Key | CHAR | 3 | 0 | T005 | LAND1 |
|  | `ADRDA` | Address indicator | CHAR | 1 | 0 | — | ADRDA |
|  | `XCPDK` | Indicator: Is the account a one-time account? | CHAR | 1 | 0 | — | XCPDK |
|  | `HITYP` | Customer hierarchy type | CHAR | 1 | 0 | THIT | HITYP_KH |
|  | `PRFRE` | Relevant for price determination ID | CHAR | 1 | 0 | — | PRFRE |
|  | `BOKRE` | Indicator: Customer Is Rebate-Relevant | CHAR | 1 | 0 | — | BOKRE |
|  | `HISTUNR` | Level number within hierarchy | NUMC | 2 | 0 | — | HISTUNR |
|  | `KNREF` | Customer description of partner (plant, storage location) | CHAR | 30 | 0 | — | KNREF |
|  | `LZONE` | Transportation zone to or from which the goods are delivered | CHAR | 10 | 0 | — | LZONE |
|  | `HZUOR` | Assignment to Hierarchy | NUMC | 2 | 0 | — | HZUOR |
|  | `STCEG` | VAT Registration Number | CHAR | 20 | 0 | — | STCEG |
|  | `PARVW_FF` | Indicator 'further partners in this function' (VBPA2) | CHAR | 1 | 0 | — | PARTNER_FF |
|  | `ADRNP` | Person Number | CHAR | 10 | 0 | ADRP | AD_PERSNUM |
|  | `KALE` | Maintain appointments in calendar | CHAR | 1 | 0 | — | KALE |
|  | `_DATAAGING` | Data Filter Value for Data Aging | DATS | 8 | 0 | — | DATA_TEMPERATURE |
|  | `ASSIGNED_BP` | Business Partner Number | CHAR | 10 | 0 | BUT000 | BU_PARTNER |
|  | `ADDR_OPERATION` | Address Determination in Document | CHAR | 6 | 0 | TB008S | SD_ADDR_OPERATION |
|  | `ADDR_TYPE` | Address type (1=Organization, 2=Person, 3=Contact person) | CHAR | 1 | 0 | — | AD_ADRTYPE |
|  | `BP_REF_ADRNR` | BP Reference Address Number | CHAR | 10 | 0 | — | SDPD_BP_REF_ADDRNUM |
|  | `DUMMY_SDDOCPARTNER_INCL_EEW_PS` | Dummy function in length 1 | CHAR | 1 | 0 | — | DUMMY |
|  | `SDM_VERSION` | SDM: Version field for VBPA | CHAR | 2 | 0 | — | SD_SDM_VERSION_VBPA |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `ADRP` | `ADRNP` |
| `BUT000` | `ASSIGNED_BP` |
| `KNA1` | `KUNNR` |
| `LFA1` | `LIFNR` |
| `T000` | `MANDT` |
| `T005` | `LAND1` |
| `TB008S` | `ADDR_OPERATION` |
| `THIT` | `HITYP` |
| `TPAR` | `PARVW` |
