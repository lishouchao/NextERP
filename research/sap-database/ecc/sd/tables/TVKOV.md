# TVKOV — SAP ECC 表结构

- **字段总数**: 9
- **所属模块**: ECC sd
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `VKORG` | Sales Organization | VKORG | TVKO | CHAR | 4 | 0 |
| `VTWEG` | Distribution Channel | VTWEG | TVTW | CHAR | 2 | 0 |
| `VTWKO` | Reference distribution channel for conditions | VTWKO | TVTW | CHAR | 2 | 0 |
| `VTWAU` | Distribution channel for sales doc types | VTWAU | TVTW | CHAR | 2 | 0 |
| `VTWKU` | Reference distrib.channel for cust.and material masters | VTWKU | TVTW | CHAR | 2 | 0 |
| `VLGFI` | Reference Plant of the Category "Store" (Material Master) | VLGFI | T001W | CHAR | 4 | 0 |
| `VLTYP` | Distribution chain category | VLTYP | — | CHAR | 1 | 0 |
| `VLKEB` | Allowed pricing levels below distribution chain level | VLKEB | — | CHAR | 1 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `TVTW` | `VTWEG`, `VTWKO`, `VTWAU`, `VTWKU` |
| `T000` | `MANDT` |
| `T001W` | `VLGFI` |
| `TVKO` | `VKORG` |
