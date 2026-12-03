# QPSH — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table QPSH.

- **字段总数**: 16
- **主键字段**: 2
- **所属模块**: QM 质量管理
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `QRKART` | Control Chart Type | CHAR | 3 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `QRKART` | Control Chart Type | CHAR | 3 | 0 | — | QQRKART |
|  | `MESSWERTE` | Measured Values Must Be Recorded | CHAR | 1 | 0 | — | QKZQUMK |
|  | `TOLEROBEN` | Upper Specification Limit | CHAR | 1 | 0 | — | QKZTOLOB |
|  | `TOLERUNTEN` | Lower Specification Limit | CHAR | 1 | 0 | — | QKZTOLUN |
|  | `BEWFHLZHL` | Recording the Number of Defects | CHAR | 1 | 0 | — | QBFHLZHL |
|  | `PUMFKZ` | Inspection Scope | CHAR | 1 | 0 | — | QPUMFKZ |
|  | `ESTUKZ` | Recording Type | CHAR | 1 | 0 | — | QESTUKZ |
|  | `KZUMFS` | Multiple Samples | CHAR | 1 | 0 | — | QKZUMFS |
|  | `XGROUP` | Reference Axis of a Control Chart | CHAR | 1 | 0 | — | QRKXGROUP |
|  | `PINTVL` | Interval Length in Control Chart | INT1 | 3 | 0 | — | QQRKPINTVL |
|  | `NUMKR` | Number range number | CHAR | 2 | 0 | — | NRNR |
|  | `FUNCTION` | Name of Function Module | CHAR | 30 | 0 | TFDIR | QFBNAME |
|  | `MODALEGRAFIK` | Modal Display of Graphics | CHAR | 1 | 0 | — | QMODGRAFIK |
|  | `ANAME` | Name of Person Who Changed Object | CHAR | 12 | 0 | — | AENAM |
|  | `ADATUM` | Last Changed On | DATS | 8 | 0 | — | AEDAT |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `TFDIR` | `FUNCTION` |
