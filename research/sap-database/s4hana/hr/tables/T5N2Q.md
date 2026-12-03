# T5N2Q — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T5N2Q.

- **字段总数**: 13
- **主键字段**: 4
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `AUSNA` | Special Employee Groups | CHAR | 3 |
| 3 | `LEEFT` | Age Indicator (Over AOW Age) | CHAR | 1 |
| 4 | `ENDDA` | End Date | DATS | 8 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `AUSNA` | Special Employee Groups | CHAR | 3 | 0 | — | AUSNS |
| 🔑 | `LEEFT` | Age Indicator (Over AOW Age) | CHAR | 1 | 0 | — | LEEFT |
| 🔑 | `ENDDA` | End Date | DATS | 8 | 0 | — | ENDDA |
|  | `BEGDA` | Start Date | DATS | 8 | 0 | — | BEGDA |
|  | `OTPC1` | Compensatory Allowance [overhevelingstoeslag] Percentage | DEC | 5 | 3 | — | OTPC1 |
|  | `OTMAX` | Maximum Compensatory Allowance [overhevelingstoeslag] | CURR | 7 | 2 | — | OTMAX |
|  | `LHPC1` | Wage Tax [LH] Percentage for Tax Class 1 | DEC | 5 | 3 | — | LHPC1 |
|  | `LHPC2` | Wage Tax [LH] Percentage for Tax Class 2 | DEC | 5 | 3 | — | LHPC2 |
|  | `LHPC3` | Wage Tax [LH] Percentage for Tax Class 3 | DEC | 5 | 3 | — | LHPC3 |
|  | `LHPC4` | Wage Tax [LH] Percentage for Tax Class 4 | DEC | 5 | 3 | — | LHPC4 |
|  | `LHPC5` | Wage Tax [LH] Percentage for Tax Class 5 | DEC | 5 | 3 | — | LHPC5 |
|  | `LHPC0` | Wage Tax [LH] Percentage for Tax Class 0 | DEC | 5 | 3 | — | P05_LHPC0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
