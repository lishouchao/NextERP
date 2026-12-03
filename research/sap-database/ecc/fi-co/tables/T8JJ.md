# T8JJ — SAP ECC 表结构

- **字段总数**: 8
- **所属模块**: ECC fi-co
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `BUKRS` | Company Code | BUKRS | T001 | CHAR | 4 | 0 |
| `RECID` | Recovery Indicator | JV_RECIND | — | CHAR | 2 | 0 |
| `XRECR` | Indicator: recovery indicator is billable | JV_RECOVER | — | CHAR | 1 | 0 |
| `XINTN` | Not Used at this Time. | JV_INTERN | — | CHAR | 1 | 0 |
| `MAPRECID` | Suspense Recovery Indicator | JV_MAPRI | T8JJ | CHAR | 2 | 0 |
| `XCPAY` | Indicator: pay from corporate funding group | JV_CORPPAY | — | CHAR | 1 | 0 |
| `BILLB` | RI relevant for billing | JV_BILLB | — | CHAR | 1 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T001` | `BUKRS` |
| `T8JJ` | `MAPRECID` |
