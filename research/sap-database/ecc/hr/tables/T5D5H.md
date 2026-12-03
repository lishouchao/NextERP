# T5D5H — SAP ECC 表结构

- **字段总数**: 9
- **所属模块**: ECC hr
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | — | CLNT | 3 | 0 |
| `STMOD` | Supplementary Pension: Tax Model | P01P_ZVSTEU | — | CHAR | 2 | 0 |
| `ENDDA` | End Date | ENDDA | — | DATS | 8 | 0 |
| `BEGDA` | Start Date | BEGDA | — | DATS | 8 | 0 |
| `STVER` | Tax Indicator | PAUST | — | CHAR | 1 | 0 |
| `MOPAS` | Maximum Amount of Monthly Flat-Rate Tax | MOPAS | — | CURR | 5 | 2 |
| `JAPAS` | Maximum Annual Amount of Flat-Rate Tax | JAPAS | — | CURR | 7 | 2 |
| `STVMJ` | Indicator: Tax Procedure Monthly or Annually | STVMJ | — | CHAR | 1 | 0 |
| `STFMJ` | Tax-Free Quota, Section 3, No. 56 EStG Monthly/Annually | P01P_STFMJ | — | CHAR | 1 | 0 |
