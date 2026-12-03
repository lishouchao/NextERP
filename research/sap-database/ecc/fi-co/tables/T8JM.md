# T8JM — SAP ECC 表结构

- **字段总数**: 6
- **所属模块**: ECC fi-co
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `BUKRS` | Company Code | BUKRS | T001 | CHAR | 4 | 0 |
| `FUNDGROUP` | JV Funding group | JV_FUNDGP | — | CHAR | 6 | 0 |
| `TDFORM` | Form Name | TDFORM | — | CHAR | 16 | 0 |
| `BRFORM` | Layout set name for Branch Letters | JV_TDFORM | — | CHAR | 16 | 0 |
| `OUTPUT_TYPE` | Output Type for PDF Display | JV_OUTPUTTYPE | — | CHAR | 1 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T001` | `BUKRS` |
