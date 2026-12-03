# UKM_ITEM — SAP ECC 表结构

- **字段总数**: 4
- **所属模块**: ECC fi-co
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `CLIENT` | Client | MANDT | — | CLNT | 3 | 0 |
| `PARTNER` | Business Partner Number | BU_PARTNER | — | CHAR | 10 | 0 |
| `CREDIT_SGMNT` | Credit Segment | UKM_CREDIT_SGMNT | UKMCRED_SGM0C | CHAR | 10 | 0 |
| `IGUID` | ID of Line Item | UKM_ITEM_GUID | — | CHAR | 32 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `UKMCRED_SGM0C` | `CREDIT_SGMNT` |
