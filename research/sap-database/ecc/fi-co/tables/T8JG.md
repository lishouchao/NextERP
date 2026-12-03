# T8JG — SAP ECC 表结构

- **字段总数**: 8
- **所属模块**: ECC fi-co
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `BUKRS` | Company Code | BUKRS | T001 | CHAR | 4 | 0 |
| `VNAME` | Joint Venture | JV_NAME | T8JV | CHAR | 6 | 0 |
| `ETYPE` | Equity type | JV_ETYPE | T8JE | CHAR | 3 | 0 |
| `FDATE` | Valid from date (inverted: 99999999 - YYYYMMDD) | FDATE | — | NUMC | 8 | 0 |
| `EGRUP` | Equity group | JV_EGROUP | T8JF | CHAR | 3 | 0 |
| `EGROUPACT` | Equity Group Active Status | JV_EGPACT | — | CHAR | 1 | 0 |
| `BCURR` | JV Default Billing Currency | JV_BCURR | — | CHAR | 2 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T001` | `BUKRS` |
| `T8JE` | `ETYPE` |
| `T8JF` | `EGRUP` |
| `T8JV` | `VNAME` |
