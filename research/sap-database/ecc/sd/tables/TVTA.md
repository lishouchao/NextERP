# TVTA — SAP ECC 表结构

- **字段总数**: 24
- **所属模块**: ECC sd
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | — | CLNT | 3 | 0 |
| `VKORG` | Sales Organization | VKORG | TVKO | CHAR | 4 | 0 |
| `VTWEG` | Distribution Channel | VTWEG | TVKOV | CHAR | 2 | 0 |
| `SPART` | Division | SPART | TVKOS | CHAR | 2 | 0 |
| `VTWKU` | Reference distrib.channel for cust.and material masters | VTWKU | TVTW | CHAR | 2 | 0 |
| `SPAKU` | Reference division for customers | SPAKU | TSPA | CHAR | 2 | 0 |
| `VTWKO` | Reference distribution channel for conditions | VTWKO | TVTW | CHAR | 2 | 0 |
| `SPAKO` | Reference division for conditions | SPAKO | TSPA | CHAR | 2 | 0 |
| `MABER` | Dunning Area | MABER | T047M | CHAR | 2 | 0 |
| `VKOAU` | Reference sales org.for sales doc.types (by sales area) | VKOAU | TVKO | CHAR | 4 | 0 |
| `VTWAU` | Distribution channel for sales doc types | VTWAU | TVTW | CHAR | 2 | 0 |
| `SPAAU` | Reference division for document types (by sales area) | SPAAU | TSPA | CHAR | 2 | 0 |
| `GSBER` | Business Area | GSBER | TGSB | CHAR | 4 | 0 |
| `REGGB` | Rule for determining the business area | REGGB | — | NUMC | 3 | 0 |
| `REVFP` | Rule for transferring the results of the availability check | REVFP | — | CHAR | 1 | 0 |
| `FIXMG` | Delivery date and quantity fixed | FIXMG | — | CHAR | 1 | 0 |
| `AFIND` | Promo determination | AFIND | — | CHAR | 1 | 0 |
| `KKBER` | Credit control area | KKBER | T014 | CHAR | 4 | 0 |
| `J_1ASNR` | Branch for domestic operations | J_1ADBRNCH | J_1BBRANCH | CHAR | 4 | 0 |
| `J_1AESNR` | Branch for export operations | J_1AEBRNCH | J_1BBRANCH | CHAR | 4 | 0 |
| `ISP_VB` | IS-M: Distribution Zone | VERBBEZ | JVTBEZIRK | CHAR | 10 | 0 |
| `ISM_BP_VTB_GROUP` | IS-M: Sales Area Group for Business Partner Selection | GROUP_SALESAREA | TJH_GR_SALESAREA | CHAR | 4 | 0 |
| `J_3GKBAUL` | ETM-Relevant Indicator | J_3GKBAUL | — | CHAR | 1 | 0 |
| `OID_CHECKC` | Check customer ship-to/sold-to warning/error/information | OID_CHECKC | — | CHAR | 1 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `TSPA` | `SPAKU`, `SPAKO`, `SPAAU` |
| `TVTW` | `VTWKU`, `VTWKO`, `VTWAU` |
| `J_1BBRANCH` | `J_1ASNR`, `J_1AESNR` |
| `TVKO` | `VKORG`, `VKOAU` |
| `JVTBEZIRK` | `ISP_VB` |
| `T014` | `KKBER` |
| `T047M` | `MABER` |
| `TGSB` | `GSBER` |
| `TJH_GR_SALESAREA` | `ISM_BP_VTB_GROUP` |
| `TVKOS` | `SPART` |
| `TVKOV` | `VTWEG` |
