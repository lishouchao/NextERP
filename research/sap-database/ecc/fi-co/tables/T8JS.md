# T8JS — SAP ECC 表结构

- **字段总数**: 18
- **所属模块**: ECC fi-co
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `BSTRUCT` | JV Billing Structure | JV_BILLSTR | — | CHAR | 4 | 0 |
| `INT_US` | Joint Venture Region | JV_INTER | — | CHAR | 1 | 0 |
| `FL_JIBCL` | Flag - Selection of JIB Class | JV_FLJIBCL | — | CHAR | 1 | 0 |
| `FL_JIBSA` | Flag - Selection of JIB Subclass A | JV_FLJIBSA | — | CHAR | 1 | 0 |
| `FL_JIBSB` | Flag - Selection of JIB Subclass B | JV_FLJIBSB | — | CHAR | 1 | 0 |
| `FL_CEIND` | Flag - Selection of Capex/Opex Flag | JV_FLCEIND | — | CHAR | 1 | 0 |
| `FL_AFEIN` | Flag - Selection of AFE/non-AFE Indicator | JV_FLAFEIN | — | CHAR | 1 | 0 |
| `FL_AFENM` | Flag - Selection of AFE/non-AFE | JV_FLAFENM | — | CHAR | 1 | 0 |
| `FL_COBJT` | Flag - Selection of Cost Objects | JV_FLCOBJT | — | CHAR | 1 | 0 |
| `FL_ACCNT` | Flag - Selection of Accounts | JV_FLACCNT | — | CHAR | 1 | 0 |
| `FL_TANGI` | Flag - Selection of Tangible/Other Flag | JV_FLTANGI | — | CHAR | 1 | 0 |
| `FL_SUPPL` | Flag - Selection of Supplemental Detail Flag | JV_FLSUPPL | — | CHAR | 1 | 0 |
| `INVLEVEL` | Joint Venture Invoice Level | JV_INVLVL | — | CHAR | 1 | 0 |
| `EDI_COBJT` | JV EDI Cost Object Detail | JV_EDCOBJT | — | CHAR | 1 | 0 |
| `PROP_EG` | JV Equity Group in Property Indicator | JV_PROP_EG | — | CHAR | 1 | 0 |
| `PROP_COMP` | JV Component Identifier | JV_COMPON | — | CHAR | 15 | 0 |
| `CAP_DERI` | JV Capital derivation from JIBE master | JV_CAP_DER | — | CHAR | 1 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
