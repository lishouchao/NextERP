# T5M8O — SAP ECC 表结构

- **字段总数**: 3
- **所属模块**: ECC hr
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | — | CLNT | 3 | 0 |
| `INST` | Pension institutions | P09_INST | — | CHAR | 2 | 0 |
| `INBEZ` | Name of pension institution | P09_INBEZ | — | CHAR | 60 | 0 |
