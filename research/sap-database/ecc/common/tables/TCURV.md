# TCURV — SAP ECC 表结构

- **字段总数**: 4
- **所属模块**: ECC common
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `KURST` | Exchange Rate Type | KURST_CURR | — | CHAR | 4 | 0 |
| `XINVR` | Indicator: Calculation allowed with inverted exchange rate ? | XINVR_CURV | — | CHAR | 1 | 0 |
| `BWAER` | Reference currency for currency translation | BWAER_CURV | TCURC | CUKY | 5 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `TCURC` | `BWAER` |
