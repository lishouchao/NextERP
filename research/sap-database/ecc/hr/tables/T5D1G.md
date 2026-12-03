# T5D1G — SAP ECC 表结构

- **字段总数**: 7
- **所属模块**: ECC hr
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `SVSPA` | Social Insurance Division | SVZSP | — | CHAR | 1 | 0 |
| `SVVER` | Supplementary SI | SVVER | T5D1H | CHAR | 8 | 0 |
| `BTRKL` | Contribution Scale Supplementary Pensions | P011_ZUSKL | — | CHAR | 6 | 0 |
| `ENDDA` | End Date | ENDDA | — | DATS | 8 | 0 |
| `BEGDA` | Start Date | BEGDA | — | DATS | 8 | 0 |
| `BETRG` | Social Insurance Contributions | SVBTR | — | CURR | 7 | 2 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T5D1H` | `SVVER` |
