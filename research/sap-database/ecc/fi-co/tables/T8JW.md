# T8JW — SAP ECC 表结构

- **字段总数**: 5
- **所属模块**: ECC fi-co
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `RECID` | Internal Recovery Indicator | JV_RECINDI | — | CHAR | 2 | 0 |
| `XRECR` | Indicator: recovery indicator is billable | JV_RECOVER | — | CHAR | 1 | 0 |
| `XINTN` | Not Used at this Time. | JV_INTERN | — | CHAR | 1 | 0 |
| `SUPBILLDTL` | JV Supplemental Billing detail | JV_SUBBDTL | — | CHAR | 1 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
