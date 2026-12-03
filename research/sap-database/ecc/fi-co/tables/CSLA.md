# CSLA — SAP ECC 表结构

- **字段总数**: 24
- **所属模块**: ECC fi-co
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | — | CLNT | 3 | 0 |
| `KOKRS` | Controlling Area | KOKRS | TKA01 | CHAR | 4 | 0 |
| `LSTAR` | Activity Type | LSTAR | — | CHAR | 6 | 0 |
| `DATBI` | Valid To Date | DATBI | — | DATS | 8 | 0 |
| `DATAB` | Valid-From Date | DATAB | — | DATS | 8 | 0 |
| `LEINH` | Activity Unit | LEINH | T006 | UNIT | 3 | 0 |
| `LATYP` | Activity Type Category | LATYP | — | CHAR | 1 | 0 |
| `LATYPI` | Variant Activity Type Category for Actual Postings | LATYPI | — | CHAR | 1 | 0 |
| `ERSDA` | Created on | ERFDT | — | DATS | 8 | 0 |
| `USNAM` | Entered by | ERFNM | — | CHAR | 12 | 0 |
| `KSTTY` | Valid Cost Center Categories | KSTTY | — | CHAR | 8 | 0 |
| `AUSEH` | Output Unit | AUSEH | T006 | UNIT | 3 | 0 |
| `AUSFK` | Output factor | AUSFK | — | DEC | 5 | 2 |
| `VKSTA` | Allocation Cost Element | VKSTA | — | CHAR | 10 | 0 |
| `LARK1` | Indicator for component relevancy CO | LARK1 | — | CHAR | 1 | 0 |
| `LARK2` | Indicator: Component Relevance, HR | LARK2 | — | CHAR | 1 | 0 |
| `SPRKZ` | Lock Indicator | SPRKZ | — | CHAR | 1 | 0 |
| `HRKFT` | Origin Group as Subdivision of Cost Element | HRKFT | — | CHAR | 4 | 0 |
| `FIXVO` | Predistribution of fixed costs for acty type/bus. process | CO_FIXVO | — | CHAR | 1 | 0 |
| `TARKZ` | Price Indicator: Calculate Allocation Price | TARKZ | TKA10 | CHAR | 3 | 0 |
| `YRATE` | Price Calculation with Period-Based Average Prices | CO_YRATE | — | CHAR | 1 | 0 |
| `TARKZ_I` | Indicator: Actual Allocation Price | CO_TARKZ_I | TKA10 | CHAR | 3 | 0 |
| `MANIST` | Indicator: Confirm quantity manually in actual | CO_MANIST | — | CHAR | 1 | 0 |
| `MANPLAN` | Indicator: Plan quantity manually set. | CO_MANPLAN | — | CHAR | 1 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T006` | `LEINH`, `AUSEH` |
| `TKA10` | `TARKZ`, `TARKZ_I` |
| `TKA01` | `KOKRS` |
