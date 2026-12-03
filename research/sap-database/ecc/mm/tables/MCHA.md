# MCHA — SAP ECC 表结构

- **字段总数**: 5
- **所属模块**: ECC mm
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `MATNR` | Material Number | MATNR | MARA | CHAR | 18 | 0 |
| `WERKS` | Plant | WERKS_D | MARC | CHAR | 4 | 0 |
| `CHARG` | Batch Number | CHARG_D | MCH1 | CHAR | 10 | 0 |
| `LVORM` | Deletion Flag for All Data on a Batch at a Plant | LVOCA | — | CHAR | 1 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `MARA` | `MATNR` |
| `MARC` | `WERKS` |
| `MCH1` | `CHARG` |
| `T000` | `MANDT` |
