# QPSH — SAP ECC 表结构

- **字段总数**: 16
- **所属模块**: ECC qm
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `QRKART` | Control Chart Type | QQRKART | — | CHAR | 3 | 0 |
| `MESSWERTE` | Measured Values Must Be Recorded | QKZQUMK | — | CHAR | 1 | 0 |
| `TOLEROBEN` | Upper Specification Limit | QKZTOLOB | — | CHAR | 1 | 0 |
| `TOLERUNTEN` | Lower Specification Limit | QKZTOLUN | — | CHAR | 1 | 0 |
| `BEWFHLZHL` | Recording the Number of Defects | QBFHLZHL | — | CHAR | 1 | 0 |
| `PUMFKZ` | Inspection Scope | QPUMFKZ | — | CHAR | 1 | 0 |
| `ESTUKZ` | Recording Type | QESTUKZ | — | CHAR | 1 | 0 |
| `KZUMFS` | Multiple Samples | QKZUMFS | — | CHAR | 1 | 0 |
| `XGROUP` | Reference Axis of a Control Chart | QRKXGROUP | — | CHAR | 1 | 0 |
| `PINTVL` | Interval Length in Control Chart | QQRKPINTVL | — | INT1 | 3 | 0 |
| `NUMKR` | Number range number | NRNR | — | CHAR | 2 | 0 |
| `FUNCTION` | Name of Function Module | QFBNAME | TFDIR | CHAR | 30 | 0 |
| `MODALEGRAFIK` | Modal Display of Graphics | QMODGRAFIK | — | CHAR | 1 | 0 |
| `ANAME` | Name of Person Who Changed Object | AENAM | — | CHAR | 12 | 0 |
| `ADATUM` | Changed On | AEDAT | — | DATS | 8 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `TFDIR` | `FUNCTION` |
