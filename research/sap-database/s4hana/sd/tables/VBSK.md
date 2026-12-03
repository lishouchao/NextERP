# VBSK — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table VBSK.

- **字段总数**: 27
- **主键字段**: 2
- **所属模块**: L2 收敛
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `SAMMG` | Group | CHAR | 10 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `SAMMG` | Group | CHAR | 10 | 0 | — | SAMMG |
|  | `SMART` | Group Type | CHAR | 1 | 0 | TVSA | SMART |
|  | `ERNAM` | Name of Person Responsible for Creating the Object | CHAR | 12 | 0 | — | ERNAM |
|  | `ERDAT` | Date on which the record was created | DATS | 8 | 0 | — | ERDAT |
|  | `UZEIT` | Time | TIMS | 6 | 0 | — | UZEIT |
|  | `VBNUM` | Number of created documents | NUMC | 4 | 0 | — | VBNUM |
|  | `ERNUM` | Number of errors that occurred | NUMC | 4 | 0 | — | ERNUM |
|  | `BRGEW` | Gross weight of all processed documents | QUAN | 13 | 3 | — | BRGEW_SG |
|  | `GEWEI` | Weight Unit | UNIT | 3 | 0 | T006 | GEWEI |
|  | `VOLUM` | Volume of all processed documents | QUAN | 13 | 3 | — | VOLUM_SG |
|  | `VOLEH` | Volume unit | UNIT | 3 | 0 | T006 | VOLEH |
|  | `VSTEL` | Shipping Point / Receiving Point | CHAR | 4 | 0 | TVST | VSTEL |
|  | `VTEXT` | Description | CHAR | 30 | 0 | — | BEZEI30 |
|  | `MAXZT` | Maximum labor capacity of the shipping point in days | DEC | 5 | 2 | — | MAXZT |
|  | `PROGRAMM` | ABAP Program Name | CHAR | 40 | 0 | — | PROGRAMM |
|  | `SELSET` | ABAP: Name of variant (without program name) | CHAR | 14 | 0 | — | VARIANT |
|  | `BATCH` | Indicator: Processing in background | CHAR | 1 | 0 | — | BATCH_COLL |
|  | `ANZLP` | Number of delivery items created in collective processing | INT4 | 10 | 0 | — | ANZLP |
|  | `ANZGP` | Number of items read in collective processing | INT4 | 10 | 0 | — | ANZGP |
|  | `ANZGI` | Number of indexes read in collective processing | INT4 | 10 | 0 | — | ANZGI |
|  | `KWPRO` | Picking wave profile | CHAR | 6 | 0 | T318 | KW_PROFIL |
|  | `KAPTP` | Shift Definition | CHAR | 4 | 0 | — | KAPTPROG |
|  | `LGNUM` | Warehouse Number / Warehouse Complex | CHAR | 3 | 0 | T300 | LGNUM |
|  | `BEDAT` | Date of deliveries in picking waves | DATS | 8 | 0 | — | BELEG_DATUM |
|  | `WRAST` | Timeslot group | CHAR | 4 | 0 | — | WRAST |
|  | `COLLECTIVERUN_UUID` | Globally Unique Identifier | RAW | 16 | 0 | — | GUID |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T006` | `GEWEI`, `VOLEH` |
| `T000` | `MANDT` |
| `T300` | `LGNUM` |
| `T318` | `KWPRO` |
| `TVSA` | `SMART` |
| `TVST` | `VSTEL` |
