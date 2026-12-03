# PBED — SAP ECC 表结构

- **字段总数**: 25
- **所属模块**: ECC pp
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `BDZEI` | Independent requirements pointer | BDZEI | — | NUMC | 12 | 0 |
| `PDATU` | Delivery/order finish date | DAT01 | — | DATS | 8 | 0 |
| `WDATU` | Reqstd date | WDATU | — | DATS | 8 | 0 |
| `AENAM` | Name of Person Who Changed Object | AENAM | — | CHAR | 12 | 0 |
| `LAEDA` | Date of Last Change | LAEDA | — | DATS | 8 | 0 |
| `MEINS` | Base Unit of Measure | MEINS | T006 | UNIT | 3 | 0 |
| `PLNMG` | Planned quantity | PLNMG | — | QUAN | 13 | 3 |
| `ENTMG` | Withdrawal quantity | ENTMG | — | QUAN | 13 | 3 |
| `UPLMG` | Originally planned quantity | UPLMG | — | QUAN | 13 | 3 |
| `ENTLI` | Date type (day, week, month, interval) | PRGRS | — | CHAR | 1 | 0 |
| `ENTLU` | Period indicator (day, week, month, posting period) | ENTLU | — | CHAR | 1 | 0 |
| `PERXX` | Planning period | PERXX | — | CHAR | 6 | 0 |
| `SERNR` | BOM explosion number | SERNR | — | CHAR | 8 | 0 |
| `VERID` | Production Version | VERID | — | CHAR | 4 | 0 |
| `ERFME` | Unit of Entry | ERFME | — | UNIT | 3 | 0 |
| `ERFMG` | Quantity in Unit of Entry | ERFMG | — | QUAN | 13 | 3 |
| `UMREZ` | Numerator for Conversion to Base Units of Measure | UMREZ | — | DEC | 5 | 0 |
| `UMREN` | Denominator for conversion to base units of measure | UMREN | — | DEC | 5 | 0 |
| `FIXMG` | Planned quantity | PLNMG | — | QUAN | 13 | 3 |
| `TXTET` | Indicator: long text exists | TXTKZ | — | CHAR | 1 | 0 |
| `LOEVR` | Deletion indicator | LOEVR | — | CHAR | 1 | 0 |
| `CUOBJ` | Configuration (internal object number) | CUOBJ | — | NUMC | 18 | 0 |
| `STPKT` | Supporting point for independent requirements | STPKT | — | CHAR | 1 | 0 |
| `TECHS` | Parameter Variant/Standard Variant | TECHS | — | CHAR | 12 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T006` | `MEINS` |
