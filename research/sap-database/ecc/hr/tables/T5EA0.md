# T5EA0 — SAP ECC 表结构

- **字段总数**: 4
- **所属模块**: ECC hr
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `ESQUE` | Seniority calculation procedure | PES_AESQU | — | CHAR | 8 | 0 |
| `MTDEV` | Seniority: Payment method | PES_AMTDV | T5EA1 | CHAR | 2 | 0 |
| `MTVAL` | Seniority: Valuation method | PES_AMTVL | T5EA3 | NUMC | 3 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T5EA1` | `MTDEV` |
| `T5EA3` | `MTVAL` |
