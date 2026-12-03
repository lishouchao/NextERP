# NRIV — SAP ECC 表结构

- **字段总数**: 9
- **所属模块**: ECC common
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `CLIENT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `OBJECT` | Name of number range object | NROBJ | TNRO | CHAR | 10 | 0 |
| `SUBOBJECT` | Number range object subobject value | NRSOBJ | — | CHAR | 6 | 0 |
| `NRRANGENR` | Number range number | NRNR | — | CHAR | 2 | 0 |
| `TOYEAR` | To fiscal year | NRYEAR | — | NUMC | 4 | 0 |
| `FROMNUMBER` | From number | NRFROM | — | CHAR | 20 | 0 |
| `TONUMBER` | To number | NRTO | — | CHAR | 20 | 0 |
| `NRLEVEL` | Number range status | NRLEVEL | — | NUMC | 20 | 0 |
| `EXTERNIND` | Internal (' ') or external ('X') number range flag | NRIND | — | CHAR | 1 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `CLIENT` |
| `TNRO` | `OBJECT` |
