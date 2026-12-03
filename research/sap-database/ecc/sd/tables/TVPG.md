# TVPG — SAP ECC 表结构

- **字段总数**: 3
- **所属模块**: ECC sd
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | — | CLNT | 3 | 0 |
| `PARGR` | Partner Determination Procedure | PARGR | — | CHAR | 4 | 0 |
| `PAOBJ` | Object for which partner role group created | PAOBJ | — | CHAR | 1 | 0 |
