# VBWF01 — SAP ECC 表结构

- **字段总数**: 12
- **所属模块**: ECC sd
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `WFVAR` | Workflow variant | WFVAR | — | CHAR | 4 | 0 |
| `XWFBU` | Release via workflow when posting | XWFBU | — | CHAR | 1 | 0 |
| `HWBWF` | Amnt from Which a Release Approval Procedure Is To Run | HWBWF | — | CURR | 13 | 2 |
| `WAERS` | Currency Key | WAERS | TCURC | CUKY | 5 | 0 |
| `SUBNR` | Account Assignment Approval Subworkflow | SUBN2 | — | CHAR | 14 | 0 |
| `VARBT` | Amount Release Variant | VARBT | — | CHAR | 3 | 0 |
| `VARGS` | Full Release Variant | VARGS | — | CHAR | 3 | 0 |
| `XWFZG` | Release items for payment | XWFZG | — | CHAR | 1 | 0 |
| `HWZWF` | Amount from Which a Release for Payment Is To Be Carried Out | HWZWF | — | CURR | 13 | 2 |
| `VARZF` | Payment Release Variant | VARZF | — | CHAR | 3 | 0 |
| `XERRL` | Release by Creator Permitted? | XERRL | — | CHAR | 1 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `TCURC` | `WAERS` |
