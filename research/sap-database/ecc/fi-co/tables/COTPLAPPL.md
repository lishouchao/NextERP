# COTPLAPPL — SAP ECC 表结构

- **字段总数**: 5
- **所属模块**: ECC fi-co
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `APPLICATION` | Template Applications | COTPL_APPL | — | CHAR | 3 | 0 |
| `SOURCE_REP` | Template: Name of Reference Report | ABC_S_REP | — | CHAR | 40 | 0 |
| `COLDEF_REP` | Template: Name of Include for Column Definition | COLDEF_REP | — | CHAR | 40 | 0 |
| `POSCALL_REP` | Template: Name of Include for Executing Row Type | POSCALL_REF | — | CHAR | 40 | 0 |
| `CONST_REP` | Template: Name of Constants Include | CONST_REP | — | CHAR | 40 | 0 |
