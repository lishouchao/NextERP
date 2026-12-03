# VBSK — SAP ECC 表结构

- **字段总数**: 26
- **所属模块**: ECC sd
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `SAMMG` | Group | SAMMG | — | CHAR | 10 | 0 |
| `SMART` | Group type | SMART | TVSA | CHAR | 1 | 0 |
| `ERNAM` | Name of Person who Created the Object | ERNAM | — | CHAR | 12 | 0 |
| `ERDAT` | Date on Which Record Was Created | ERDAT | — | DATS | 8 | 0 |
| `UZEIT` | Time | UZEIT | — | TIMS | 6 | 0 |
| `VBNUM` | Number of created documents | VBNUM | — | NUMC | 4 | 0 |
| `ERNUM` | Number of errors that occurred | ERNUM | — | NUMC | 4 | 0 |
| `BRGEW` | Gross weight of all processed documents | BRGEW_SG | — | QUAN | 13 | 3 |
| `GEWEI` | Weight Unit | GEWEI | T006 | UNIT | 3 | 0 |
| `VOLUM` | Volume of all processed documents | VOLUM_SG | — | QUAN | 13 | 3 |
| `VOLEH` | Volume unit | VOLEH | T006 | UNIT | 3 | 0 |
| `VSTEL` | Shipping Point/Receiving Point | VSTEL | TVST | CHAR | 4 | 0 |
| `VTEXT` | Description | BEZEI30 | — | CHAR | 30 | 0 |
| `MAXZT` | Maximum labor capacity of the shipping point in days | MAXZT | — | DEC | 5 | 2 |
| `PROGRAMM` | ABAP Program Name | PROGRAMM | — | CHAR | 40 | 0 |
| `SELSET` | ABAP: Name of variant (without program name) | VARIANT | — | CHAR | 14 | 0 |
| `BATCH` | Indicator: Processing in background | BATCH_COLL | — | CHAR | 1 | 0 |
| `ANZLP` | Number of delivery items created in collective processing | ANZLP | — | INT4 | 10 | 0 |
| `ANZGP` | Number of items read in collective processing | ANZGP | — | INT4 | 10 | 0 |
| `ANZGI` | Number of indexes read in collective processing | ANZGI | — | INT4 | 10 | 0 |
| `KWPRO` | Picking wave profile | KW_PROFIL | T318 | CHAR | 6 | 0 |
| `KAPTP` | Shift definition | KAPTPROG | — | CHAR | 4 | 0 |
| `LGNUM` | Warehouse Number / Warehouse Complex | LGNUM | T300 | CHAR | 3 | 0 |
| `BEDAT` | Date of deliveries in picking waves | BELEG_DATUM | — | DATS | 8 | 0 |
| `WRAST` | Timeslot group | WRAST | — | CHAR | 4 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T006` | `GEWEI`, `VOLEH` |
| `T000` | `MANDT` |
| `T300` | `LGNUM` |
| `T318` | `KWPRO` |
| `TVSA` | `SMART` |
| `TVST` | `VSTEL` |
