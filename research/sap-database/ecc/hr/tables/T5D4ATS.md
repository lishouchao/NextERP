# T5D4ATS — SAP ECC 表结构

- **字段总数**: 2
- **所属模块**: ECC hr
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `TTSCH` | DEUEV Current Position | P01_D3_TTSCH | — | CHAR | 5 | 0 |
| `TTSTX` | DEUEV Occupational Code 2010 Text | P01_D3_TTSTX | — | CHAR | 230 | 0 |
