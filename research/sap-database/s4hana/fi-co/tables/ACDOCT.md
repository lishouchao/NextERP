# ACDOCT — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table ACDOCT.

- **字段总数**: 123
- **主键字段**: 123
- **所属模块**: FI/CO 财务会计与管理会计
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `RCLNT` | Client | CLNT | 3 |
| 2 | `RYEAR` | General Ledger Fiscal Year | NUMC | 4 |
| 3 | `OBJNR00` | Object Number for Table Group | INT4 | 10 |
| 4 | `OBJNR01` | Object Number for Table Group | INT4 | 10 |
| 5 | `OBJNR02` | Object Number for Table Group | INT4 | 10 |
| 6 | `OBJNR03` | Object Number for Table Group | INT4 | 10 |
| 7 | `OBJNR04` | Object Number for Table Group | INT4 | 10 |
| 8 | `OBJNR05` | Object Number for Table Group | INT4 | 10 |
| 9 | `OBJNR06` | Object Number for Table Group | INT4 | 10 |
| 10 | `OBJNR07` | Object Number for Table Group | INT4 | 10 |
| 11 | `OBJNR08` | Object Number for Table Group | INT4 | 10 |
| 12 | `DRCRK` | Debit/Credit Indicator | CHAR | 1 |
| 13 | `RPMAX` | Period | NUMC | 3 |
| 14 | `ACTIV` | FI-SL Business Transaction | CHAR | 4 |
| 15 | `RMVCT` | Transaction type | CHAR | 3 |
| 16 | `RTCUR` | Currency Key | CUKY | 5 |
| 17 | `RUNIT` | Base Unit of Measure | UNIT | 3 |
| 18 | `AWTYP` | Reference procedure | CHAR | 5 |
| 19 | `RLDNR` | Ledger in General Ledger Accounting | CHAR | 2 |
| 20 | `RRCTY` | Record Type | CHAR | 1 |
| 21 | `RVERS` | Version | CHAR | 3 |
| 22 | `LOGSYS` | Logical system | CHAR | 10 |
| 23 | `RACCT` | Account Number | CHAR | 10 |
| 24 | `COST_ELEM` | Cost Element | CHAR | 10 |
| 25 | `RBUKRS` | Company Code | CHAR | 4 |
| 26 | `RCNTR` | Cost Center | CHAR | 10 |
| 27 | `PRCTR` | Profit Center | CHAR | 10 |
| 28 | `RFAREA` | Functional Area | CHAR | 16 |
| 29 | `RBUSA` | Business Area | CHAR | 4 |
| 30 | `KOKRS` | Controlling Area | CHAR | 4 |
| 31 | `SEGMENT` | Segment for Segmental Reporting | CHAR | 10 |
| 32 | `SCNTR` | Sender cost center | CHAR | 10 |
| 33 | `PPRCTR` | Partner Profit Center | CHAR | 10 |
| 34 | `SFAREA` | Partner Functional Area | CHAR | 16 |
| 35 | `SBUSA` | Trading partner's business area | CHAR | 4 |
| 36 | `RASSC` | Company ID of Trading Partner | CHAR | 6 |
| 37 | `PSEGMENT` | Partner Segment for Segmental Reporting | CHAR | 10 |
| 38 | `TSLVT` | Balance Carryforward in Transaction Currency | CURR | 23 |
| 39 | `TSL01` | Total of Transactions of the Period in Transaction Currency | CURR | 23 |
| 40 | `TSL02` | Total of Transactions of the Period in Transaction Currency | CURR | 23 |
| 41 | `TSL03` | Total of Transactions of the Period in Transaction Currency | CURR | 23 |
| 42 | `TSL04` | Total of Transactions of the Period in Transaction Currency | CURR | 23 |
| 43 | `TSL05` | Total of Transactions of the Period in Transaction Currency | CURR | 23 |
| 44 | `TSL06` | Total of Transactions of the Period in Transaction Currency | CURR | 23 |
| 45 | `TSL07` | Total of Transactions of the Period in Transaction Currency | CURR | 23 |
| 46 | `TSL08` | Total of Transactions of the Period in Transaction Currency | CURR | 23 |
| 47 | `TSL09` | Total of Transactions of the Period in Transaction Currency | CURR | 23 |
| 48 | `TSL10` | Total of Transactions of the Period in Transaction Currency | CURR | 23 |
| 49 | `TSL11` | Total of Transactions of the Period in Transaction Currency | CURR | 23 |
| 50 | `TSL12` | Total of Transactions of the Period in Transaction Currency | CURR | 23 |
| 51 | `TSL13` | Total of Transactions of the Period in Transaction Currency | CURR | 23 |
| 52 | `TSL14` | Total of Transactions of the Period in Transaction Currency | CURR | 23 |
| 53 | `TSL15` | Total of Transactions of the Period in Transaction Currency | CURR | 23 |
| 54 | `TSL16` | Total of Transactions of the Period in Transaction Currency | CURR | 23 |
| 55 | `HSLVT` | Balance Carried Forward in Local Currency | CURR | 23 |
| 56 | `HSL01` | Total of Transactions of the Period in Local Currency | CURR | 23 |
| 57 | `HSL02` | Total of Transactions of the Period in Local Currency | CURR | 23 |
| 58 | `HSL03` | Total of Transactions of the Period in Local Currency | CURR | 23 |
| 59 | `HSL04` | Total of Transactions of the Period in Local Currency | CURR | 23 |
| 60 | `HSL05` | Total of Transactions of the Period in Local Currency | CURR | 23 |
| 61 | `HSL06` | Total of Transactions of the Period in Local Currency | CURR | 23 |
| 62 | `HSL07` | Total of Transactions of the Period in Local Currency | CURR | 23 |
| 63 | `HSL08` | Total of Transactions of the Period in Local Currency | CURR | 23 |
| 64 | `HSL09` | Total of Transactions of the Period in Local Currency | CURR | 23 |
| 65 | `HSL10` | Total of Transactions of the Period in Local Currency | CURR | 23 |
| 66 | `HSL11` | Total of Transactions of the Period in Local Currency | CURR | 23 |
| 67 | `HSL12` | Total of Transactions of the Period in Local Currency | CURR | 23 |
| 68 | `HSL13` | Total of Transactions of the Period in Local Currency | CURR | 23 |
| 69 | `HSL14` | Total of Transactions of the Period in Local Currency | CURR | 23 |
| 70 | `HSL15` | Total of Transactions of the Period in Local Currency | CURR | 23 |
| 71 | `HSL16` | Total of Transactions of the Period in Local Currency | CURR | 23 |
| 72 | `KSLVT` | Total of Transactions of the Period in Group Currency | CURR | 23 |
| 73 | `KSL01` | Total of Transactions of the Period in Group Currency | CURR | 23 |
| 74 | `KSL02` | Total of Transactions of the Period in Group Currency | CURR | 23 |
| 75 | `KSL03` | Total of Transactions of the Period in Group Currency | CURR | 23 |
| 76 | `KSL04` | Total of Transactions of the Period in Group Currency | CURR | 23 |
| 77 | `KSL05` | Total of Transactions of the Period in Group Currency | CURR | 23 |
| 78 | `KSL06` | Total of Transactions of the Period in Group Currency | CURR | 23 |
| 79 | `KSL07` | Total of Transactions of the Period in Group Currency | CURR | 23 |
| 80 | `KSL08` | Total of Transactions of the Period in Group Currency | CURR | 23 |
| 81 | `KSL09` | Total of Transactions of the Period in Group Currency | CURR | 23 |
| 82 | `KSL10` | Total of Transactions of the Period in Group Currency | CURR | 23 |
| 83 | `KSL11` | Total of Transactions of the Period in Group Currency | CURR | 23 |
| 84 | `KSL12` | Total of Transactions of the Period in Group Currency | CURR | 23 |
| 85 | `KSL13` | Total of Transactions of the Period in Group Currency | CURR | 23 |
| 86 | `KSL14` | Total of Transactions of the Period in Group Currency | CURR | 23 |
| 87 | `KSL15` | Total of Transactions of the Period in Group Currency | CURR | 23 |
| 88 | `KSL16` | Total of Transactions of the Period in Group Currency | CURR | 23 |
| 89 | `OSLVT` | Balance Carried Forward in Fourth Currency | CURR | 23 |
| 90 | `OSL01` | Total Transactions for the Period in the Fourth Currency | CURR | 23 |
| 91 | `OSL02` | Total Transactions for the Period in the Fourth Currency | CURR | 23 |
| 92 | `OSL03` | Total Transactions for the Period in the Fourth Currency | CURR | 23 |
| 93 | `OSL04` | Total Transactions for the Period in the Fourth Currency | CURR | 23 |
| 94 | `OSL05` | Total Transactions for the Period in the Fourth Currency | CURR | 23 |
| 95 | `OSL06` | Total Transactions for the Period in the Fourth Currency | CURR | 23 |
| 96 | `OSL07` | Total Transactions for the Period in the Fourth Currency | CURR | 23 |
| 97 | `OSL08` | Total Transactions for the Period in the Fourth Currency | CURR | 23 |
| 98 | `OSL09` | Total Transactions for the Period in the Fourth Currency | CURR | 23 |
| 99 | `OSL10` | Total Transactions for the Period in the Fourth Currency | CURR | 23 |
| 100 | `OSL11` | Total Transactions for the Period in the Fourth Currency | CURR | 23 |
| 101 | `OSL12` | Total Transactions for the Period in the Fourth Currency | CURR | 23 |
| 102 | `OSL13` | Total Transactions for the Period in the Fourth Currency | CURR | 23 |
| 103 | `OSL14` | Total Transactions for the Period in the Fourth Currency | CURR | 23 |
| 104 | `OSL15` | Total Transactions for the Period in the Fourth Currency | CURR | 23 |
| 105 | `OSL16` | Total Transactions for the Period in the Fourth Currency | CURR | 23 |
| 106 | `MSLVT` | Balance Carried Forward of Quantity | QUAN | 23 |
| 107 | `MSL01` | Total of the Transactions of Period in Units of Measure | QUAN | 23 |
| 108 | `MSL02` | Total of the Transactions of Period in Units of Measure | QUAN | 23 |
| 109 | `MSL03` | Total of the Transactions of Period in Units of Measure | QUAN | 23 |
| 110 | `MSL04` | Total of the Transactions of Period in Units of Measure | QUAN | 23 |
| 111 | `MSL05` | Total of the Transactions of Period in Units of Measure | QUAN | 23 |
| 112 | `MSL06` | Total of the Transactions of Period in Units of Measure | QUAN | 23 |
| 113 | `MSL07` | Total of the Transactions of Period in Units of Measure | QUAN | 23 |
| 114 | `MSL08` | Total of the Transactions of Period in Units of Measure | QUAN | 23 |
| 115 | `MSL09` | Total of the Transactions of Period in Units of Measure | QUAN | 23 |
| 116 | `MSL10` | Total of the Transactions of Period in Units of Measure | QUAN | 23 |
| 117 | `MSL11` | Total of the Transactions of Period in Units of Measure | QUAN | 23 |
| 118 | `MSL12` | Total of the Transactions of Period in Units of Measure | QUAN | 23 |
| 119 | `MSL13` | Total of the Transactions of Period in Units of Measure | QUAN | 23 |
| 120 | `MSL14` | Total of the Transactions of Period in Units of Measure | QUAN | 23 |
| 121 | `MSL15` | Total of the Transactions of Period in Units of Measure | QUAN | 23 |
| 122 | `MSL16` | Total of the Transactions of Period in Units of Measure | QUAN | 23 |
| 123 | `TIMESTAMP` | UTC Time Stamp in Short Form (YYYYMMDDhhmmss) | DEC | 15 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `RCLNT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `RYEAR` | General Ledger Fiscal Year | NUMC | 4 | 0 | — | GJAHR_POS |
| 🔑 | `OBJNR00` | Object Number for Table Group | INT4 | 10 | 0 | — | G_OBJNR |
| 🔑 | `OBJNR01` | Object Number for Table Group | INT4 | 10 | 0 | — | G_OBJNR |
| 🔑 | `OBJNR02` | Object Number for Table Group | INT4 | 10 | 0 | — | G_OBJNR |
| 🔑 | `OBJNR03` | Object Number for Table Group | INT4 | 10 | 0 | — | G_OBJNR |
| 🔑 | `OBJNR04` | Object Number for Table Group | INT4 | 10 | 0 | — | G_OBJNR |
| 🔑 | `OBJNR05` | Object Number for Table Group | INT4 | 10 | 0 | — | G_OBJNR |
| 🔑 | `OBJNR06` | Object Number for Table Group | INT4 | 10 | 0 | — | G_OBJNR |
| 🔑 | `OBJNR07` | Object Number for Table Group | INT4 | 10 | 0 | — | G_OBJNR |
| 🔑 | `OBJNR08` | Object Number for Table Group | INT4 | 10 | 0 | — | G_OBJNR |
| 🔑 | `DRCRK` | Debit/Credit Indicator | CHAR | 1 | 0 | — | SHKZG |
| 🔑 | `RPMAX` | Period | NUMC | 3 | 0 | — | RPMAX |
| 🔑 | `ACTIV` | FI-SL Business Transaction | CHAR | 4 | 0 | T022 | ACTI1 |
| 🔑 | `RMVCT` | Transaction type | CHAR | 3 | 0 | T856 | RMVCT |
| 🔑 | `RTCUR` | Currency Key | CUKY | 5 | 0 | — | RTCUR |
| 🔑 | `RUNIT` | Base Unit of Measure | UNIT | 3 | 0 | — | MEINS |
| 🔑 | `AWTYP` | Reference procedure | CHAR | 5 | 0 | TTYP | AWTYP |
| 🔑 | `RLDNR` | Ledger in General Ledger Accounting | CHAR | 2 | 0 | V_FAGL_T881_DBAL | FAGL_RLDNR |
| 🔑 | `RRCTY` | Record Type | CHAR | 1 | 0 | — | RRCTY |
| 🔑 | `RVERS` | Version | CHAR | 3 | 0 | T894 | RVERS |
| 🔑 | `LOGSYS` | Logical system | CHAR | 10 | 0 | TBDLS | LOGSYS |
| 🔑 | `RACCT` | Account Number | CHAR | 10 | 0 | SKB1 | RACCT |
| 🔑 | `COST_ELEM` | Cost Element | CHAR | 10 | 0 | CSKB | KSTAR |
| 🔑 | `RBUKRS` | Company Code | CHAR | 4 | 0 | T001 | BUKRS |
| 🔑 | `RCNTR` | Cost Center | CHAR | 10 | 0 | CSKS | KOSTL |
| 🔑 | `PRCTR` | Profit Center | CHAR | 10 | 0 | CEPC | PRCTR |
| 🔑 | `RFAREA` | Functional Area | CHAR | 16 | 0 | TFKB | FKBER |
| 🔑 | `RBUSA` | Business Area | CHAR | 4 | 0 | TGSB | GSBER |
| 🔑 | `KOKRS` | Controlling Area | CHAR | 4 | 0 | TKA01 | KOKRS |
| 🔑 | `SEGMENT` | Segment for Segmental Reporting | CHAR | 10 | 0 | FAGL_SEGM | FB_SEGMENT |
| 🔑 | `SCNTR` | Sender cost center | CHAR | 10 | 0 | CSKS | SKOST |
| 🔑 | `PPRCTR` | Partner Profit Center | CHAR | 10 | 0 | CEPC | PPRCTR |
| 🔑 | `SFAREA` | Partner Functional Area | CHAR | 16 | 0 | TFKB | SFKBER |
| 🔑 | `SBUSA` | Trading partner's business area | CHAR | 4 | 0 | TGSB | PARGB |
| 🔑 | `RASSC` | Company ID of Trading Partner | CHAR | 6 | 0 | T880 | RASSC |
| 🔑 | `PSEGMENT` | Partner Segment for Segmental Reporting | CHAR | 10 | 0 | FAGL_SEGM | FB_PSEGMENT |
| 🔑 | `TSLVT` | Balance Carryforward in Transaction Currency | CURR | 23 | 2 | — | TSLVT12 |
| 🔑 | `TSL01` | Total of Transactions of the Period in Transaction Currency | CURR | 23 | 2 | — | TSLXX12 |
| 🔑 | `TSL02` | Total of Transactions of the Period in Transaction Currency | CURR | 23 | 2 | — | TSLXX12 |
| 🔑 | `TSL03` | Total of Transactions of the Period in Transaction Currency | CURR | 23 | 2 | — | TSLXX12 |
| 🔑 | `TSL04` | Total of Transactions of the Period in Transaction Currency | CURR | 23 | 2 | — | TSLXX12 |
| 🔑 | `TSL05` | Total of Transactions of the Period in Transaction Currency | CURR | 23 | 2 | — | TSLXX12 |
| 🔑 | `TSL06` | Total of Transactions of the Period in Transaction Currency | CURR | 23 | 2 | — | TSLXX12 |
| 🔑 | `TSL07` | Total of Transactions of the Period in Transaction Currency | CURR | 23 | 2 | — | TSLXX12 |
| 🔑 | `TSL08` | Total of Transactions of the Period in Transaction Currency | CURR | 23 | 2 | — | TSLXX12 |
| 🔑 | `TSL09` | Total of Transactions of the Period in Transaction Currency | CURR | 23 | 2 | — | TSLXX12 |
| 🔑 | `TSL10` | Total of Transactions of the Period in Transaction Currency | CURR | 23 | 2 | — | TSLXX12 |
| 🔑 | `TSL11` | Total of Transactions of the Period in Transaction Currency | CURR | 23 | 2 | — | TSLXX12 |
| 🔑 | `TSL12` | Total of Transactions of the Period in Transaction Currency | CURR | 23 | 2 | — | TSLXX12 |
| 🔑 | `TSL13` | Total of Transactions of the Period in Transaction Currency | CURR | 23 | 2 | — | TSLXX12 |
| 🔑 | `TSL14` | Total of Transactions of the Period in Transaction Currency | CURR | 23 | 2 | — | TSLXX12 |
| 🔑 | `TSL15` | Total of Transactions of the Period in Transaction Currency | CURR | 23 | 2 | — | TSLXX12 |
| 🔑 | `TSL16` | Total of Transactions of the Period in Transaction Currency | CURR | 23 | 2 | — | TSLXX12 |
| 🔑 | `HSLVT` | Balance Carried Forward in Local Currency | CURR | 23 | 2 | — | HSLVT12 |
| 🔑 | `HSL01` | Total of Transactions of the Period in Local Currency | CURR | 23 | 2 | — | HSLXX12 |
| 🔑 | `HSL02` | Total of Transactions of the Period in Local Currency | CURR | 23 | 2 | — | HSLXX12 |
| 🔑 | `HSL03` | Total of Transactions of the Period in Local Currency | CURR | 23 | 2 | — | HSLXX12 |
| 🔑 | `HSL04` | Total of Transactions of the Period in Local Currency | CURR | 23 | 2 | — | HSLXX12 |
| 🔑 | `HSL05` | Total of Transactions of the Period in Local Currency | CURR | 23 | 2 | — | HSLXX12 |
| 🔑 | `HSL06` | Total of Transactions of the Period in Local Currency | CURR | 23 | 2 | — | HSLXX12 |
| 🔑 | `HSL07` | Total of Transactions of the Period in Local Currency | CURR | 23 | 2 | — | HSLXX12 |
| 🔑 | `HSL08` | Total of Transactions of the Period in Local Currency | CURR | 23 | 2 | — | HSLXX12 |
| 🔑 | `HSL09` | Total of Transactions of the Period in Local Currency | CURR | 23 | 2 | — | HSLXX12 |
| 🔑 | `HSL10` | Total of Transactions of the Period in Local Currency | CURR | 23 | 2 | — | HSLXX12 |
| 🔑 | `HSL11` | Total of Transactions of the Period in Local Currency | CURR | 23 | 2 | — | HSLXX12 |
| 🔑 | `HSL12` | Total of Transactions of the Period in Local Currency | CURR | 23 | 2 | — | HSLXX12 |
| 🔑 | `HSL13` | Total of Transactions of the Period in Local Currency | CURR | 23 | 2 | — | HSLXX12 |
| 🔑 | `HSL14` | Total of Transactions of the Period in Local Currency | CURR | 23 | 2 | — | HSLXX12 |
| 🔑 | `HSL15` | Total of Transactions of the Period in Local Currency | CURR | 23 | 2 | — | HSLXX12 |
| 🔑 | `HSL16` | Total of Transactions of the Period in Local Currency | CURR | 23 | 2 | — | HSLXX12 |
| 🔑 | `KSLVT` | Total of Transactions of the Period in Group Currency | CURR | 23 | 2 | — | KSLXX12 |
| 🔑 | `KSL01` | Total of Transactions of the Period in Group Currency | CURR | 23 | 2 | — | KSLXX12 |
| 🔑 | `KSL02` | Total of Transactions of the Period in Group Currency | CURR | 23 | 2 | — | KSLXX12 |
| 🔑 | `KSL03` | Total of Transactions of the Period in Group Currency | CURR | 23 | 2 | — | KSLXX12 |
| 🔑 | `KSL04` | Total of Transactions of the Period in Group Currency | CURR | 23 | 2 | — | KSLXX12 |
| 🔑 | `KSL05` | Total of Transactions of the Period in Group Currency | CURR | 23 | 2 | — | KSLXX12 |
| 🔑 | `KSL06` | Total of Transactions of the Period in Group Currency | CURR | 23 | 2 | — | KSLXX12 |
| 🔑 | `KSL07` | Total of Transactions of the Period in Group Currency | CURR | 23 | 2 | — | KSLXX12 |
| 🔑 | `KSL08` | Total of Transactions of the Period in Group Currency | CURR | 23 | 2 | — | KSLXX12 |
| 🔑 | `KSL09` | Total of Transactions of the Period in Group Currency | CURR | 23 | 2 | — | KSLXX12 |
| 🔑 | `KSL10` | Total of Transactions of the Period in Group Currency | CURR | 23 | 2 | — | KSLXX12 |
| 🔑 | `KSL11` | Total of Transactions of the Period in Group Currency | CURR | 23 | 2 | — | KSLXX12 |
| 🔑 | `KSL12` | Total of Transactions of the Period in Group Currency | CURR | 23 | 2 | — | KSLXX12 |
| 🔑 | `KSL13` | Total of Transactions of the Period in Group Currency | CURR | 23 | 2 | — | KSLXX12 |
| 🔑 | `KSL14` | Total of Transactions of the Period in Group Currency | CURR | 23 | 2 | — | KSLXX12 |
| 🔑 | `KSL15` | Total of Transactions of the Period in Group Currency | CURR | 23 | 2 | — | KSLXX12 |
| 🔑 | `KSL16` | Total of Transactions of the Period in Group Currency | CURR | 23 | 2 | — | KSLXX12 |
| 🔑 | `OSLVT` | Balance Carried Forward in Fourth Currency | CURR | 23 | 2 | — | OSLVT12 |
| 🔑 | `OSL01` | Total Transactions for the Period in the Fourth Currency | CURR | 23 | 2 | — | OSLXX12 |
| 🔑 | `OSL02` | Total Transactions for the Period in the Fourth Currency | CURR | 23 | 2 | — | OSLXX12 |
| 🔑 | `OSL03` | Total Transactions for the Period in the Fourth Currency | CURR | 23 | 2 | — | OSLXX12 |
| 🔑 | `OSL04` | Total Transactions for the Period in the Fourth Currency | CURR | 23 | 2 | — | OSLXX12 |
| 🔑 | `OSL05` | Total Transactions for the Period in the Fourth Currency | CURR | 23 | 2 | — | OSLXX12 |
| 🔑 | `OSL06` | Total Transactions for the Period in the Fourth Currency | CURR | 23 | 2 | — | OSLXX12 |
| 🔑 | `OSL07` | Total Transactions for the Period in the Fourth Currency | CURR | 23 | 2 | — | OSLXX12 |
| 🔑 | `OSL08` | Total Transactions for the Period in the Fourth Currency | CURR | 23 | 2 | — | OSLXX12 |
| 🔑 | `OSL09` | Total Transactions for the Period in the Fourth Currency | CURR | 23 | 2 | — | OSLXX12 |
| 🔑 | `OSL10` | Total Transactions for the Period in the Fourth Currency | CURR | 23 | 2 | — | OSLXX12 |
| 🔑 | `OSL11` | Total Transactions for the Period in the Fourth Currency | CURR | 23 | 2 | — | OSLXX12 |
| 🔑 | `OSL12` | Total Transactions for the Period in the Fourth Currency | CURR | 23 | 2 | — | OSLXX12 |
| 🔑 | `OSL13` | Total Transactions for the Period in the Fourth Currency | CURR | 23 | 2 | — | OSLXX12 |
| 🔑 | `OSL14` | Total Transactions for the Period in the Fourth Currency | CURR | 23 | 2 | — | OSLXX12 |
| 🔑 | `OSL15` | Total Transactions for the Period in the Fourth Currency | CURR | 23 | 2 | — | OSLXX12 |
| 🔑 | `OSL16` | Total Transactions for the Period in the Fourth Currency | CURR | 23 | 2 | — | OSLXX12 |
| 🔑 | `MSLVT` | Balance Carried Forward of Quantity | QUAN | 23 | 3 | — | MSLVT12 |
| 🔑 | `MSL01` | Total of the Transactions of Period in Units of Measure | QUAN | 23 | 3 | — | MSLXX12 |
| 🔑 | `MSL02` | Total of the Transactions of Period in Units of Measure | QUAN | 23 | 3 | — | MSLXX12 |
| 🔑 | `MSL03` | Total of the Transactions of Period in Units of Measure | QUAN | 23 | 3 | — | MSLXX12 |
| 🔑 | `MSL04` | Total of the Transactions of Period in Units of Measure | QUAN | 23 | 3 | — | MSLXX12 |
| 🔑 | `MSL05` | Total of the Transactions of Period in Units of Measure | QUAN | 23 | 3 | — | MSLXX12 |
| 🔑 | `MSL06` | Total of the Transactions of Period in Units of Measure | QUAN | 23 | 3 | — | MSLXX12 |
| 🔑 | `MSL07` | Total of the Transactions of Period in Units of Measure | QUAN | 23 | 3 | — | MSLXX12 |
| 🔑 | `MSL08` | Total of the Transactions of Period in Units of Measure | QUAN | 23 | 3 | — | MSLXX12 |
| 🔑 | `MSL09` | Total of the Transactions of Period in Units of Measure | QUAN | 23 | 3 | — | MSLXX12 |
| 🔑 | `MSL10` | Total of the Transactions of Period in Units of Measure | QUAN | 23 | 3 | — | MSLXX12 |
| 🔑 | `MSL11` | Total of the Transactions of Period in Units of Measure | QUAN | 23 | 3 | — | MSLXX12 |
| 🔑 | `MSL12` | Total of the Transactions of Period in Units of Measure | QUAN | 23 | 3 | — | MSLXX12 |
| 🔑 | `MSL13` | Total of the Transactions of Period in Units of Measure | QUAN | 23 | 3 | — | MSLXX12 |
| 🔑 | `MSL14` | Total of the Transactions of Period in Units of Measure | QUAN | 23 | 3 | — | MSLXX12 |
| 🔑 | `MSL15` | Total of the Transactions of Period in Units of Measure | QUAN | 23 | 3 | — | MSLXX12 |
| 🔑 | `MSL16` | Total of the Transactions of Period in Units of Measure | QUAN | 23 | 3 | — | MSLXX12 |
| 🔑 | `TIMESTAMP` | UTC Time Stamp in Short Form (YYYYMMDDhhmmss) | DEC | 15 | 0 | — | TIMESTAMP |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `CEPC` | `PRCTR`, `PPRCTR` |
| `CSKS` | `RCNTR`, `SCNTR` |
| `FAGL_SEGM` | `SEGMENT`, `PSEGMENT` |
| `TFKB` | `RFAREA`, `SFAREA` |
| `TGSB` | `RBUSA`, `SBUSA` |
| `CSKB` | `COST_ELEM` |
| `SKB1` | `RACCT` |
| `T000` | `RCLNT` |
| `T001` | `RBUKRS` |
| `T022` | `ACTIV` |
| `T856` | `RMVCT` |
| `T880` | `RASSC` |
| `T894` | `RVERS` |
| `TBDLS` | `LOGSYS` |
| `TKA01` | `KOKRS` |
| `TTYP` | `AWTYP` |
| `V_FAGL_T881_DBAL` | `RLDNR` |
