# MARDH — SAP ECC 表结构

- **字段总数**: 14
- **所属模块**: ECC mm
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | — | CLNT | 3 | 0 |
| `MATNR` | Material Number | MATNR | — | CHAR | 18 | 0 |
| `WERKS` | Plant | WERKS_D | T001W | CHAR | 4 | 0 |
| `LGORT` | Storage Location | LGORT_D | T001L | CHAR | 4 | 0 |
| `LFGJA` | Fiscal Year of Current Period | LFGJA | — | NUMC | 4 | 0 |
| `LFMON` | Current period (posting period) | LFMON | — | NUMC | 2 | 0 |
| `LABST` | Valuated Unrestricted-Use Stock | LABST | — | QUAN | 13 | 3 |
| `UMLME` | Stock in transfer (from one storage location to another) | UMLMD | — | QUAN | 13 | 3 |
| `INSME` | Stock in Quality Inspection | INSME | — | QUAN | 13 | 3 |
| `EINME` | Total Stock of All Restricted Batches | EINME | — | QUAN | 13 | 3 |
| `SPEME` | Blocked Stock | SPEME | — | QUAN | 13 | 3 |
| `RETME` | Blocked Stock Returns | RETME | — | QUAN | 13 | 3 |
| `VKLAB` | Stock value of a value-only material at sales price | VKLAB | — | CURR | 13 | 2 |
| `VKUML` | Sales value in stock transfer (SLOc to SLoc) | VKUML | — | CURR | 13 | 2 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T001L` | `LGORT` |
| `T001W` | `WERKS` |
