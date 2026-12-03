# COMC_ALTID_PRFL — SAP ECC 表结构

- **字段总数**: 4
- **所属模块**: ECC fi-co
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `CLIENT` | Client | MANDT | — | CLNT | 3 | 0 |
| `OBJECT_TYPE` | Object Type for Alternative IDs | COMT_ALTID_OBJECT_TYPE | — | CHAR | 10 | 0 |
| `PROFILE` | Profile for Alternative IDs | COMT_ALTID_PROFILE | — | CHAR | 30 | 0 |
| `FIRST_HIT` | Indicator: Stop Search After First Hit | COMT_ALTID_FIRST_HIT | — | CHAR | 1 | 0 |
