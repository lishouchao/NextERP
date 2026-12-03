# T8JS — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T8JS.

- **字段总数**: 18
- **主键字段**: 2
- **所属模块**: FI/CO 财务会计与管理会计
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `BSTRUCT` | JV Billing Structure | CHAR | 4 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `BSTRUCT` | JV Billing Structure | CHAR | 4 | 0 | — | JV_BILLSTR |
|  | `INT_US` | Joint Venture Region | CHAR | 1 | 0 | — | JV_INTER |
|  | `FL_JIBCL` | Flag - Selection of JIB Class | CHAR | 1 | 0 | — | JV_FLJIBCL |
|  | `FL_JIBSA` | Flag - Selection of JIB Subclass A | CHAR | 1 | 0 | — | JV_FLJIBSA |
|  | `FL_JIBSB` | Flag - Selection of JIB Subclass B | CHAR | 1 | 0 | — | JV_FLJIBSB |
|  | `FL_CEIND` | Flag - Selection of Capex/Opex Flag | CHAR | 1 | 0 | — | JV_FLCEIND |
|  | `FL_AFEIN` | Flag - Selection of AFE/non-AFE Indicator | CHAR | 1 | 0 | — | JV_FLAFEIN |
|  | `FL_AFENM` | Flag - Selection of AFE/non-AFE | CHAR | 1 | 0 | — | JV_FLAFENM |
|  | `FL_COBJT` | Flag - Selection of Cost Objects | CHAR | 1 | 0 | — | JV_FLCOBJT |
|  | `FL_ACCNT` | Flag - Selection of Accounts | CHAR | 1 | 0 | — | JV_FLACCNT |
|  | `FL_TANGI` | Flag - Selection of Tangible/Other Flag | CHAR | 1 | 0 | — | JV_FLTANGI |
|  | `FL_SUPPL` | Flag - Selection of Supplemental Detail Flag | CHAR | 1 | 0 | — | JV_FLSUPPL |
|  | `INVLEVEL` | Joint Venture Invoice Level | CHAR | 1 | 0 | — | JV_INVLVL |
|  | `EDI_COBJT` | JV EDI Cost Object Detail | CHAR | 1 | 0 | — | JV_EDCOBJT |
|  | `PROP_EG` | JV Equity Group in Property Indicator | CHAR | 1 | 0 | — | JV_PROP_EG |
|  | `PROP_COMP` | JV Component Identifier | CHAR | 15 | 0 | * | JV_COMPON |
|  | `CAP_DERI` | JV Capital derivation from JIBE master | CHAR | 1 | 0 | — | JV_CAP_DER |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
