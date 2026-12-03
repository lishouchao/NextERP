# TCURC — SAP ECC 表结构

- **字段总数**: 6
- **所属模块**: ECC common
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | — | CLNT | 3 | 0 |
| `WAERS` | Currency Key | WAERS_CURC | — | CUKY | 5 | 0 |
| `ISOCD` | ISO currency code | ISOCD | — | CHAR | 3 | 0 |
| `ALTWR` | Alternative key for currencies | ALTWR | — | CHAR | 3 | 0 |
| `GDATU` | Date until which the currency is valid | DATUM_CURC | — | DATS | 8 | 0 |
| `XPRIMARY` | Primary SAP Currency Code for ISO Code | XPRIMARY | — | CHAR | 1 | 0 |
