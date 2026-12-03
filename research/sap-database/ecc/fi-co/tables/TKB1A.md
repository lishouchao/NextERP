# TKB1A — SAP ECC 表结构

- **字段总数**: 18
- **所属模块**: ECC fi-co
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `APROF` | Settlement profile | APROF | — | CHAR | 6 | 0 |
| `PREIS` | Identifier for "cost component structure" | ABRPREIS | — | CHAR | 1 | 0 |
| `EPUPD` | "Proof of origin" - Indicator | ABREPUPD | — | CHAR | 1 | 0 |
| `HPROZ` | Identifier for "100% validation" | HPROZ | — | CHAR | 1 | 0 |
| `MAXBR` | Maximum number of distribution rules | ABRMAXBR | — | NUMC | 3 | 0 |
| `BETRA` | Identifier "Settlement by amount" | ABRBETRA | — | CHAR | 1 | 0 |
| `MENGE` | Identifier "settlement by quantity" | ABRMENGE | — | CHAR | 1 | 0 |
| `PROZE` | Identifier for "percentage-rate settlement" | ABRPROZE | — | CHAR | 1 | 0 |
| `AQZIF` | Identifier "settlement by equivalence number" | ABRAQZIF | — | CHAR | 1 | 0 |
| `ABSCH` | Default value for allocation structure | ABRABSCH | TKB5A | CHAR | 2 | 0 |
| `URSCH` | Proposal for Source Structure | ABRURSCH | — | CHAR | 2 | 0 |
| `KOVOR` | Default receiver object type | ABRKOVOR | — | CHAR | 2 | 0 |
| `ABSAK` | Settlement to G/L account | ABSAK | — | CHAR | 1 | 0 |
| `ABKST` | Settlement to cost center | ABKST | — | CHAR | 1 | 0 |
| `ABAUF` | Settlement to order | ABAUF | — | CHAR | 1 | 0 |
| `ABPRO` | Settlement to a WBS element | ABPRO | — | CHAR | 1 | 0 |
| `ABANL` | Settlement to fixed asset | ABANL | — | CHAR | 1 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `TKB5A` | `ABSCH` |
