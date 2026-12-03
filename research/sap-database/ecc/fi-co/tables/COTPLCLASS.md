# COTPLCLASS — SAP ECC 表结构

- **字段总数**: 4
- **所属模块**: ECC fi-co
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `CLASS` | Template Environment | COTPL_CLASS | — | CHAR | 3 | 0 |
| `MAIN_CLASS` | General Flag | FLAG | — | CHAR | 1 | 0 |
| `APPLICATION` | Template Applications | COTPL_APPL | COTPLAPPL | CHAR | 3 | 0 |
| `DEFAULT_LINE` | Template Row Types | COTPL_LINETYPE | COTPLLINETYPE | CHAR | 1 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `COTPLAPPL` | `APPLICATION` |
| `COTPLLINETYPE` | `DEFAULT_LINE` |
