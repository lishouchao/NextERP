# TVC6 — SAP ECC 表结构

- **字段总数**: 6
- **所属模块**: ECC sd
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `STGRU` | Sales activity status group | STGRU_CAS | — | NUMC | 3 | 0 |
| `KTAST` | Status of sales activity | KTAST | TVC3 | CHAR | 1 | 0 |
| `KTAGR` | Reason for sales activity | KTAGR | TVC2 | CHAR | 3 | 0 |
| `KTAER` | Outcome of sales activities | KTAER | TVC1 | CHAR | 3 | 0 |
| `KTAEB` | Analysis of sales activity outcome | KTAEB | TVC7 | CHAR | 3 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `TVC1` | `KTAER` |
| `TVC2` | `KTAGR` |
| `TVC3` | `KTAST` |
| `TVC7` | `KTAEB` |
