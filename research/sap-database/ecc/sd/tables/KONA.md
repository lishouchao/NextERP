# KONA — SAP ECC 表结构

- **字段总数**: 62
- **所属模块**: ECC sd
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `KNUMA` | Agreement (various conditions grouped together) | KNUMA | — | CHAR | 10 | 0 |
| `VKORG` | Sales Organization | VKORG | TVKO | CHAR | 4 | 0 |
| `VTWEG` | Distribution Channel | VTWEG | TVKOV | CHAR | 2 | 0 |
| `SPART` | Division | SPART | TVTA | CHAR | 2 | 0 |
| `VKBUR` | Sales Office | VKBUR | TVKBZ | CHAR | 4 | 0 |
| `VKGRP` | Sales Group | VKGRP | TVBVK | CHAR | 3 | 0 |
| `BOART` | Agreement type | BOART | T6B1 | CHAR | 4 | 0 |
| `ABTYP` | Category of the rebate agreement | BOABTYP | — | CHAR | 1 | 0 |
| `KAPPL` | Application | KAPPL | T681A | CHAR | 2 | 0 |
| `ERNAM` | Name of Person who Created the Object | ERNAM | — | CHAR | 12 | 0 |
| `ERDAT` | Date on Which Record Was Created | ERDAT | — | DATS | 8 | 0 |
| `ERZET` | Entry time | ERZET | — | TIMS | 6 | 0 |
| `AENAM` | Name of Person Who Changed Object | AENAM | — | CHAR | 12 | 0 |
| `AEDAT` | Changed On | AEDAT | — | DATS | 8 | 0 |
| `AEZET` | Time last change was made | AEZET | — | TIMS | 6 | 0 |
| `BONEM` | Rebate recipient | BONEM | KNA1 | CHAR | 10 | 0 |
| `WAERS` | Currency Key | WAERS | TCURC | CUKY | 5 | 0 |
| `MAXBO` | Maximum rebate (not used) | MAXBO | — | CURR | 13 | 2 |
| `ABREX` | External description for agreement | ABREX | — | CHAR | 20 | 0 |
| `EKORG` | Purchasing Organization | EKORG | T024E | CHAR | 4 | 0 |
| `BOLIF` | Condition granter | BOGEW | LFA1 | CHAR | 10 | 0 |
| `ABSPZ` | Scope of verification level of rebate agreement | ABSPZ | — | CHAR | 1 | 0 |
| `BOSTA` | Status of the agreement | BOSTA | — | CHAR | 1 | 0 |
| `DATAB` | Agreement valid-from date | ABDATAB | — | DATS | 8 | 0 |
| `DATBI` | Agreement valid-to date | ABDATBI | — | DATS | 8 | 0 |
| `KOBOG` | Condition type/table group for agreements | KOBOG | T6B2 | CHAR | 4 | 0 |
| `BOTEXT` | Description of agreement (e.g. sales deal, promotion) | BOTEXT | — | CHAR | 40 | 0 |
| `ZLSCH` | Payment Method | DZLSCH | T042Z | CHAR | 1 | 0 |
| `VALTG` | Additional value days | VALTG | — | NUMC | 2 | 0 |
| `VALDT` | Fixed value date | VALDT | — | DATS | 8 | 0 |
| `ZTERM` | Terms of Payment Key | DZTERM | — | CHAR | 4 | 0 |
| `UKNUMA` | Higher-level agreement | KNUMA_UEB | KONA | CHAR | 10 | 0 |
| `IDENT1` | Settlement calendar for rebate arrangements | WFCID1 | TFACD | CHAR | 2 | 0 |
| `IDENT2` | Arrangement calendar for rebate arrangements | WFCID2 | TFACD | CHAR | 2 | 0 |
| `UMNAM` | Person responsible for BVol. comparison f. final settlement | UMNAM | — | CHAR | 12 | 0 |
| `UMSDA` | Date of last business volume comparison for final settlement | UMSDA | — | DATS | 8 | 0 |
| `UMSAE` | Business volume comparison required for final settlement | UMSAEF | — | CHAR | 1 | 0 |
| `EKGRP` | Purchasing Group | EKGRP | T024 | CHAR | 3 | 0 |
| `AKTNR` | Promotion | WAKTION | WAKH | CHAR | 10 | 0 |
| `ABEIN` | Scope of statem. f. rebate arr. (Purchasing) -no longer used | ABEIN | — | CHAR | 1 | 0 |
| `BUKRS` | Company code for subsequent settlement | BUKRS_AB | T001 | CHAR | 4 | 0 |
| `VKNUMA` | Preceding arrangement for automatic renewal | KNUMA_VOR | KONA | CHAR | 10 | 0 |
| `FORZP` | Subsequent settlement: time of LIS update | FORZP | — | CHAR | 1 | 0 |
| `FOART` | Subsequent settlement: update type (scale/condition basis) | FOART_NA | — | CHAR | 1 | 0 |
| `IDENT3` | Settlement periods for agreements | WFCID3 | TFACD | CHAR | 2 | 0 |
| `ABPAR` | Indicator for type of settlement partner (vendor/customer) | WABPAR | — | CHAR | 1 | 0 |
| `KFRST` | Release status | KFRST | — | CHAR | 1 | 0 |
| `ANGRP` | Trigger Group Message Determination | ANGRP | TMAN2 | CHAR | 2 | 0 |
| `ANBEDNFE` | Trigger condition, message determination | ANBEDNFE | TMAN3 | CHAR | 4 | 0 |
| `NAUMF_ENAW` | Default aggregation level "Detailed statement" | NAUMF_ENAW | TMAB | CHAR | 2 | 0 |
| `NAUMF_SNAW` | Default aggregation level "Statement of statistical data" | NAUMF_SNAW | TMAB | CHAR | 2 | 0 |
| `NAUMF_ANAW` | Default Summarization Level: "Statement of Settlement Docs" | NAUMF_ANAW | TMAB | CHAR | 2 | 0 |
| `UMSAEP` | Business volume comparison required for parital settlement | UMSAEP | — | CHAR | 1 | 0 |
| `UMNAMP` | Pers. responsible for last BVol. comparison, partial settlm. | UMNAMP | — | CHAR | 12 | 0 |
| `UMSDAP` | Date of last business vol. comparison for partial settlement | UMSDAP | — | DATS | 8 | 0 |
| `BON_ENH_VAKEY` | Indicates Enhanced Rebate Settlement | BON_ENH_VAKEY | — | CHAR | 1 | 0 |
| `BON_ENH_INDIRECT` | Indicator for Indirect Settlement Types | BON_ENH_INDIRECT | — | CHAR | 1 | 0 |
| `BON_ENH_PERIOD_S` | Indicates Periodic Settlement | BON_ENH_PERIOD_S | — | CHAR | 1 | 0 |
| `BON_ENH_CTYP` | Contract Type | RANTYP | — | CHAR | 1 | 0 |
| `BON_ENH_CNO` | Contract Number | RANL | — | CHAR | 13 | 0 |
| `BON_ENH_TTYP` | Flow Type | SBEWART | — | CHAR | 4 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `TFACD` | `IDENT1`, `IDENT2`, `IDENT3` |
| `TMAB` | `NAUMF_ENAW`, `NAUMF_SNAW`, `NAUMF_ANAW` |
| `KONA` | `UKNUMA`, `VKNUMA` |
| `KNA1` | `BONEM` |
| `LFA1` | `BOLIF` |
| `T000` | `MANDT` |
| `T001` | `BUKRS` |
| `T024` | `EKGRP` |
| `T024E` | `EKORG` |
| `T042Z` | `ZLSCH` |
| `T681A` | `KAPPL` |
| `T6B1` | `BOART` |
| `T6B2` | `KOBOG` |
| `TCURC` | `WAERS` |
| `TMAN2` | `ANGRP` |
| `TMAN3` | `ANBEDNFE` |
| `TVBVK` | `VKGRP` |
| `TVKBZ` | `VKBUR` |
| `TVKO` | `VKORG` |
| `TVKOV` | `VTWEG` |
| `TVTA` | `SPART` |
| `WAKH` | `AKTNR` |
