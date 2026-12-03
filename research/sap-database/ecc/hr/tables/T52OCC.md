# T52OCC — SAP ECC 表结构

- **字段总数**: 4
- **所属模块**: ECC hr
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MOLGA` | Country Grouping | MOLGA | T500L | CHAR | 2 | 0 |
| `OCCAT` | Category for off-cycle reason | PAY_OCCAT | — | CHAR | 2 | 0 |
| `PAYTY` | Payroll type | PAYTY | — | CHAR | 1 | 0 |
| `OCRTY` | Type of off-cycle reason | PAY_OCRTY | — | CHAR | 1 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T500L` | `MOLGA` |
