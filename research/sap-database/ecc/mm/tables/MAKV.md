# MAKV — SAP ECC 表结构

- **字段总数**: 7
- **所属模块**: ECC mm
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `MATNR` | Material Number | MATNR | MARC | CHAR | 18 | 0 |
| `WERKS` | Plant | WERKS_D | T001W | CHAR | 4 | 0 |
| `CSPLIT` | Apportionment Structure | CSPLIT | — | CHAR | 4 | 0 |
| `SCTYP` | Structure type | CO_SCTYP | — | CHAR | 1 | 0 |
| `SCNAM` | Structure | CO_SCNAM | TSC0A | CHAR | 2 | 0 |
| `KTEXT` | Text (20 Characters) | TEXT20 | — | CHAR | 20 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `MARC` | `MATNR` |
| `T000` | `MANDT` |
| `T001W` | `WERKS` |
| `TSC0A` | `SCNAM` |
