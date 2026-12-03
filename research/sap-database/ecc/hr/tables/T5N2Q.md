# T5N2Q — SAP ECC 表结构

- **字段总数**: 13
- **所属模块**: ECC hr
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `AUSNA` | Special Employee Groups | AUSNS | — | CHAR | 3 | 0 |
| `LEEFT` | Age Indicator (Over AOW Age) | LEEFT | — | CHAR | 1 | 0 |
| `ENDDA` | End Date | ENDDA | — | DATS | 8 | 0 |
| `BEGDA` | Start Date | BEGDA | — | DATS | 8 | 0 |
| `OTPC1` | Compensatory Allowance [overhevelingstoeslag] Percentage | OTPC1 | — | DEC | 5 | 3 |
| `OTMAX` | Maximum Compensatory Allowance [overhevelingstoeslag] | OTMAX | — | CURR | 7 | 2 |
| `LHPC1` | Wage Tax [LH] Percentage for Tax Class 1 | LHPC1 | — | DEC | 5 | 3 |
| `LHPC2` | Wage Tax [LH] Percentage for Tax Class 2 | LHPC2 | — | DEC | 5 | 3 |
| `LHPC3` | Wage Tax [LH] Percentage for Tax Class 3 | LHPC3 | — | DEC | 5 | 3 |
| `LHPC4` | Wage Tax [LH] Percentage for Tax Class 4 | LHPC4 | — | DEC | 5 | 3 |
| `LHPC5` | Wage Tax [LH] Percentage for Tax Class 5 | LHPC5 | — | DEC | 5 | 3 |
| `LHPC0` | Wage Tax [LH] Percentage for Tax Class 0 | P05_LHPC0 | — | DEC | 5 | 3 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
