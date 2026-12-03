# ILOA — SAP ECC 表结构

- **字段总数**: 48
- **所属模块**: ECC pm
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `ILOAN` | Location and account assignment for technical object | ILOAN | — | CHAR | 12 | 0 |
| `TPLNR` | Functional Location | TPLNR | IFLOT | CHAR | 30 | 0 |
| `ABCKZ` | ABC indicator for technical object | ABCKZ | T370C | CHAR | 1 | 0 |
| `ABCKZI` | Data origin for ABC indicator field | INH_ABCKZI | — | CHAR | 1 | 0 |
| `EQFNR` | Sort field | EQFNR | — | CHAR | 30 | 0 |
| `EQFNRI` | Data origin for sort field | INH_EQFNRI | — | CHAR | 1 | 0 |
| `SWERK` | Maintenance plant | SWERK | T001W | CHAR | 4 | 0 |
| `SWERKI` | Data origin for maintenance plant field | INH_SWERKI | — | CHAR | 1 | 0 |
| `STORT` | Location of maintenance object | PMLOC | T499S | CHAR | 10 | 0 |
| `STORTI` | Data origin for location field | INH_STORTI | — | CHAR | 1 | 0 |
| `MSGRP` | Room | RAUMNR | — | CHAR | 8 | 0 |
| `MSGRPI` | Data origin for room number field | INH_MSGRPI | — | CHAR | 1 | 0 |
| `BEBER` | Plant section | BEBER | T357 | CHAR | 3 | 0 |
| `BEBERI` | Data origin for plant section field | INH_BEBERI | — | CHAR | 1 | 0 |
| `CR_OBJTY` | Object types of the CIM resource | CR_OBJTY | — | CHAR | 2 | 0 |
| `PPSID` | Object ID of PP work center | PPSID | CRID | NUMC | 8 | 0 |
| `PPSIDI` | Data origin for PP work center field | INH_PPSIDI | — | CHAR | 1 | 0 |
| `GSBER` | Business Area | GSBER | TGSB | CHAR | 4 | 0 |
| `GSBERI` | Data origin for business area field | INH_GSBERI | — | CHAR | 1 | 0 |
| `KOKRS` | Controlling Area | KOKRS | TKA01 | CHAR | 4 | 0 |
| `KOKRSI` | Data origin for controlling area field | INH_KOKRSI | — | CHAR | 1 | 0 |
| `KOSTL` | Cost Center | KOSTL | CSKS | CHAR | 10 | 0 |
| `KOSTLI` | Data origin for cost center field | INH_KOSTLI | — | CHAR | 1 | 0 |
| `PROID` | Work Breakdown Structure Element (WBS Element) | PS_PSP_PNR | PRPS | NUMC | 8 | 0 |
| `PROIDI` | Data origin for WBS element field | INH_PROIDI | — | CHAR | 1 | 0 |
| `BUKRS` | Company Code | BUKRS | T001 | CHAR | 4 | 0 |
| `BUKRSI` | Data origin for company code field | INH_BUKRSI | — | CHAR | 1 | 0 |
| `ANLNR` | Main Asset Number | ANLN1 | ANLH | CHAR | 12 | 0 |
| `ANLNRI` | Data origin for asset main no./sub-no. fields | INH_ANLNRI | — | CHAR | 1 | 0 |
| `ANLUN` | Asset Subnumber | ANLN2 | ANLA | CHAR | 4 | 0 |
| `ANLUNI` | Data origin indicator | INHER | — | CHAR | 1 | 0 |
| `DAUFN` | Standing order number | DAUFN | AUFK | CHAR | 12 | 0 |
| `DAUFNI` | Data origin of standing order number field | INH_DAUFNI | — | CHAR | 1 | 0 |
| `AUFNR` | Settlement order | ILOM_ORDST | AUFK | CHAR | 12 | 0 |
| `AUFNRI` | Data origin for settlement order field | INH_AUFNRI | — | CHAR | 1 | 0 |
| `TPLNRI` | Data origin for functional location field | INH_TPLNRI | — | CHAR | 1 | 0 |
| `VKORG` | Sales Organization | VKORG | TVKO | CHAR | 4 | 0 |
| `VKORGI` | Data origin for sales organization field | INH_VKORGI | — | CHAR | 1 | 0 |
| `VTWEG` | Distribution Channel | VTWEG | TVKOV | CHAR | 2 | 0 |
| `VTWEGI` | Data origin of distribution channel field | INH_VTWEGI | — | CHAR | 1 | 0 |
| `SPART` | Division | SPART | TVTA | CHAR | 2 | 0 |
| `SPARTI` | Data origin for division field | INH_SPARTI | — | CHAR | 1 | 0 |
| `ADRNR` | Address number | AD_ADDRNUM | ADRC | CHAR | 10 | 0 |
| `ADRNRI` | Data origin for address field | INH_ADRNRI | — | CHAR | 1 | 0 |
| `OWNER` | Object reference indicator | ILOM_OWNER | — | CHAR | 1 | 0 |
| `VKBUR` | Sales Office | VKBUR | TVKBZ | CHAR | 4 | 0 |
| `VKGRP` | Sales Group | VKGRP | TVBVK | CHAR | 3 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `AUFK` | `DAUFN`, `AUFNR` |
| `ADRC` | `ADRNR` |
| `ANLA` | `ANLUN` |
| `ANLH` | `ANLNR` |
| `CRID` | `PPSID` |
| `CSKS` | `KOSTL` |
| `IFLOT` | `TPLNR` |
| `PRPS` | `PROID` |
| `T000` | `MANDT` |
| `T001` | `BUKRS` |
| `T001W` | `SWERK` |
| `T357` | `BEBER` |
| `T370C` | `ABCKZ` |
| `T499S` | `STORT` |
| `TGSB` | `GSBER` |
| `TKA01` | `KOKRS` |
| `TVBVK` | `VKGRP` |
| `TVKBZ` | `VKBUR` |
| `TVKO` | `VKORG` |
| `TVKOV` | `VTWEG` |
| `TVTA` | `SPART` |
