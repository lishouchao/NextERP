# TVRG — SAP ECC 表结构

- **字段总数**: 8
- **所属模块**: ECC sd
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | — | CLNT | 3 | 0 |
| `REGEL` | Rule for indirect date determination | VDREG_VEDA | — | CHAR | 2 | 0 |
| `BASDAT` | Baseline date for indirect date determination | VBASD_VEDA | — | CHAR | 2 | 0 |
| `ZEITR` | Time period for indirect date determination | VLAEN_VEDA | — | DEC | 3 | 0 |
| `ZEITE` | Time unit of time period in indirect date determination | VLAEE_VEDA | — | CHAR | 1 | 0 |
| `MTEND` | Last of the month switch for date determination | MTEND | — | CHAR | 1 | 0 |
| `PERCA` | Calendar used to determine dates | PERCA | TFACD | CHAR | 2 | 0 |
| `VKOPO` | Consider contract data from header or item | VKOPO | — | CHAR | 1 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `TFACD` | `PERCA` |
