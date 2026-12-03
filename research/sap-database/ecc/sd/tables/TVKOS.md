# TVKOS — SAP ECC 表结构

- **字段总数**: 6
- **所属模块**: ECC sd
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `VKORG` | Sales Organization | VKORG | TVKO | CHAR | 4 | 0 |
| `SPART` | Division | SPART | TSPA | CHAR | 2 | 0 |
| `SPAKU` | Reference division for customers | SPAKU | TSPA | CHAR | 2 | 0 |
| `SPAKO` | Reference division for conditions | SPAKO | TSPA | CHAR | 2 | 0 |
| `SPAAU` | Reference division for document types (by sales area) | SPAAU | TSPA | CHAR | 2 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `TSPA` | `SPART`, `SPAKU`, `SPAKO`, `SPAAU` |
| `T000` | `MANDT` |
| `TVKO` | `VKORG` |
