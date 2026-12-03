# QMAT — SAP ECC 表结构

- **字段总数**: 16
- **所属模块**: ECC qm
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `ART` | Inspection Type | QPART | TQ30 | CHAR | 8 | 0 |
| `MATNR` | Material Number | MATNR | MARA | CHAR | 18 | 0 |
| `WERKS` | Plant | WERKS_D | T001W | CHAR | 4 | 0 |
| `PPL` | Inspection with Task List | QPPL | — | CHAR | 1 | 0 |
| `SPEZUEBER` | Inspect with Material Specification | QSPEZUEBER | — | CHAR | 1 | 0 |
| `CONF` | Inspection Specifications from Configuration | QCONF | — | CHAR | 1 | 0 |
| `TLS` | Inspection Specifications from Batch Determination | QCHARG | — | CHAR | 1 | 0 |
| `APP` | Automatic Specification Assignment | QAPP_D | — | CHAR | 1 | 0 |
| `MER` | Inspect by Characteristics | QMERK | — | CHAR | 1 | 0 |
| `INSMK` | Post to Inspection Stock | QINSMK | — | CHAR | 1 | 0 |
| `AVE` | Automatic Usage Decision Planned | QAUTO_VE | — | CHAR | 1 | 0 |
| `STICHPRVER` | Sampling Procedure | QSTPRVER | — | CHAR | 8 | 0 |
| `DYNREGEL` | Dynamic Modification Rule | QDYNREGEL | — | CHAR | 3 | 0 |
| `SPROZ` | Inspection Percentage | QSPROZ | — | DEC | 3 | 0 |
| `HPZ` | 100% Inspection | QHPZ | — | CHAR | 1 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `MARA` | `MATNR` |
| `T000` | `MANDT` |
| `T001W` | `WERKS` |
| `TQ30` | `ART` |
