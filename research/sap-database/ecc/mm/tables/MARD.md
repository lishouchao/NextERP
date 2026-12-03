# MARD — SAP ECC 表结构

- **字段总数**: 25
- **所属模块**: ECC mm
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `MATNR` | Material Number | MATNR | MARA | CHAR | 18 | 0 |
| `WERKS` | Plant | WERKS_D | MARC | CHAR | 4 | 0 |
| `LGORT` | Storage Location | LGORT_D | T001L | CHAR | 4 | 0 |
| `PSTAT` | Maintenance status | PSTAT_D | — | CHAR | 15 | 0 |
| `LVORM` | Flag Material for Deletion at Storage Location Level | LVOLG | — | CHAR | 1 | 0 |
| `LFGJA` | Fiscal Year of Current Period | LFGJA | — | NUMC | 4 | 0 |
| `LFMON` | Current period (posting period) | LFMON | — | NUMC | 2 | 0 |
| `SPERR` | Physical Inventory Blocking Indicator | SPERR | — | CHAR | 1 | 0 |
| `LABST` | Valuated Unrestricted-Use Stock | LABST | — | QUAN | 13 | 3 |
| `UMLME` | Stock in transfer (from one storage location to another) | UMLMD | — | QUAN | 13 | 3 |
| `INSME` | Stock in Quality Inspection | INSME | — | QUAN | 13 | 3 |
| `EINME` | Total Stock of All Restricted Batches | EINME | — | QUAN | 13 | 3 |
| `SPEME` | Blocked Stock | SPEME | — | QUAN | 13 | 3 |
| `RETME` | Blocked Stock Returns | RETME | — | QUAN | 13 | 3 |
| `VMLAB` | Valuated unrestricted-use stock in previous period | VMLAB | — | QUAN | 13 | 3 |
| `VMUML` | Stock in Transfer in Previous Period | VMUML | — | QUAN | 13 | 3 |
| `VMINS` | Stock in Quality Inspection in Previous Period | VMINS | — | QUAN | 13 | 3 |
| `VMEIN` | Restricted-Use Stock in Previous Period | VMEIN | — | QUAN | 13 | 3 |
| `VMSPE` | Blocked stock of previous period | VMSPE | — | QUAN | 13 | 3 |
| `VMRET` | Blocked Stock Returns in Previous Period | VMRET | — | QUAN | 13 | 3 |
| `KZILL` | Physical inventory indicator for whse stock in current year | KZILL | — | CHAR | 3 | 0 |
| `KZILQ` | Phys. inventory ind. f. stock in qual. insp. in current year | KZILQ | — | CHAR | 3 | 0 |
| `KZILE` | Physical inventory indicator for restricted-use stock | KZILE | — | CHAR | 3 | 0 |
| `KZILS` | Physical inventory indicator for blocked stock | KZILS | — | CHAR | 3 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `MARA` | `MATNR` |
| `MARC` | `WERKS` |
| `T000` | `MANDT` |
| `T001L` | `LGORT` |
