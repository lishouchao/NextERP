# TVKWZ — SAP ECC 表结构

- **字段总数**: 4
- **所属模块**: ECC sd
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `VKORG` | Sales Organization | VKORG | TVKO | CHAR | 4 | 0 |
| `VTWEG` | Reference distrib.channel for cust.and material masters | VTWKU | TVKOV | CHAR | 2 | 0 |
| `WERKS` | Plant (Own or External) | WERKS_EXT | T001W | CHAR | 4 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T001W` | `WERKS` |
| `TVKO` | `VKORG` |
| `TVKOV` | `VTWEG` |
