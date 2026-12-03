# TVBUR — SAP ECC 表结构

- **字段总数**: 10
- **所属模块**: ECC sd
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | — | CLNT | 3 | 0 |
| `VKBUR` | Sales Office | VKBUR | — | CHAR | 4 | 0 |
| `ADRNR` | Address | ADRNR | — | CHAR | 10 | 0 |
| `ERNAM` | User Who Created Data Record | CATS_ERNAM | — | CHAR | 12 | 0 |
| `TXNAM_ADR` | Text name for form text module short address | TXNAM_ADR | — | CHAR | 16 | 0 |
| `TXNAM_KOP` | Text name for form text module letter header | TXNAM_KOP | — | CHAR | 16 | 0 |
| `TXNAM_FUS` | Text name for formula text module footer lines | TXNAM_FUS | — | CHAR | 16 | 0 |
| `TXNAM_GRU` | Text name for form text module: Greeting | TXNAM_GRU | — | CHAR | 16 | 0 |
| `TXNAM_SDB` | Text names for layout-set module SDS sender | TXNAM_SDB | — | CHAR | 16 | 0 |
| `ISPVKBURUE` | IS-M: Higher level sales office | ISPVKBURUE | TVBUR | CHAR | 4 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `TVBUR` | `ISPVKBURUE` |
