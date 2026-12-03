# CATSPS — SAP ECC 表结构

- **字段总数**: 17
- **所属模块**: ECC hr
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | — | CLNT | 3 | 0 |
| `COUNTER` | Counter for Records in Time Recording | CATSCOUNTE | — | CHAR | 12 | 0 |
| `STOKZ` | Indicator: Document Has Been Reversed | CO_STOKZ | — | CHAR | 1 | 0 |
| `PERNR` | Personnel Number | PERNR_D | — | NUMC | 8 | 0 |
| `WORKDATE` | Date | CATSDATE | — | DATS | 8 | 0 |
| `RNPLNR` | Network number | NW_AUFNR | AUFK | CHAR | 12 | 0 |
| `RAUFPL` | Routing number of operations in the order | CO_AUFPL | — | NUMC | 10 | 0 |
| `RAPLZL` | General counter for order | CO_APLZL | — | NUMC | 8 | 0 |
| `KAPID` | Capacity ID | KAPID | — | NUMC | 8 | 0 |
| `SPLIT` | Split number | CY_SPLIT | — | INT1 | 3 | 0 |
| `ARBID` | Object ID | OBJEKTID | — | NUMC | 8 | 0 |
| `WERKS` | Plant | WERKS_D | — | CHAR | 4 | 0 |
| `CATSHOURS` | Hours | CATSHOURS | — | QUAN | 4 | 2 |
| `MEINH` | Unit of Measure for Display | MEINH | — | UNIT | 3 | 0 |
| `OFMNW` | Remaining work | REMNW | — | QUAN | 7 | 1 |
| `PEDD` | Forecast finish date of operation from confirmation | CO_PEDD | — | DATS | 8 | 0 |
| `LSTAR` | Activity Type | LSTAR | — | CHAR | 6 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `AUFK` | `RNPLNR` |
