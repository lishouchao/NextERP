# QDPK — SAP ECC 表结构

- **字段总数**: 17
- **所属模块**: ECC qm
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `STPRPLAN` | Sampling Scheme | QSTPRPLAN | — | CHAR | 3 | 0 |
| `KZATTR` | Indicator: Attributive Inspection | QKZATTR | — | CHAR | 1 | 0 |
| `KZVARS` | Indicator: Variable Inspection According to S-Method | QKZVARSP | — | CHAR | 1 | 0 |
| `KZOHNEBEWP` | Without Valuation Parameters | QKZOHNBEWP | — | CHAR | 1 | 0 |
| `KZLOS` | Indicator: Lot-Based Inspection | QKZLOS | — | CHAR | 1 | 0 |
| `KZTAKT` | Interval-Related Inspection | QKZTAKT | — | CHAR | 1 | 0 |
| `KZOHNEP` | Indicator: No Parameter at Item Level | QKZOHNEP | — | CHAR | 1 | 0 |
| `KZAQL` | Indicator: Use AQL Values | QKZAQL | — | CHAR | 1 | 0 |
| `KZNVWPK` | Indicator: Sampling Scheme Cannot Be Used | QKZNVWPK | — | CHAR | 1 | 0 |
| `KZVWPKSV` | Indicator: Sampling Scheme Is Used in Procedure | QKZVWPKSV | — | CHAR | 1 | 0 |
| `ERSTELLER` | Name of User Who Created the Data Record | QERSTELLER | — | CHAR | 12 | 0 |
| `ERSTELLDAT` | Date on Which the Data Record Was Created | QDATUMERST | — | DATS | 8 | 0 |
| `ZEITERSTL` | Time at which data record was created | QZEITERSTL | — | TIMS | 6 | 0 |
| `AENDERER` | Name of User who Most Recently Changed the Data Record | QAENDERER | — | CHAR | 12 | 0 |
| `AENDERDAT` | Date on Which Data Record Was Changed | QDATUMAEND | — | DATS | 8 | 0 |
| `ZEITAEND` | Time at which data record was last changed | QZEITAEND | — | TIMS | 6 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
