# QDFB — SAP ECC 表结构

- **字段总数**: 11
- **所属模块**: ECC qm
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `FBKEY` | Identifier for the Sample Determination Rule | QFBKEY | — | CHAR | 2 | 0 |
| `FBNAME` | Name of Function Module | QFBNAME | TFDIR | CHAR | 30 | 0 |
| `KZTAB` | Sample from a Sampling Scheme | QKZTAB | — | CHAR | 1 | 0 |
| `KZANT` | Percentage Sample | QKZANT | — | CHAR | 1 | 0 |
| `KZFIX` | Fixed Sample | QKZFIX | — | CHAR | 1 | 0 |
| `KZ100` | 100% Inspection | QKZ100 | — | CHAR | 1 | 0 |
| `ERSTELLER` | Name of User Who Created the Data Record | QERSTELLER | — | CHAR | 12 | 0 |
| `AENDERER` | Name of User who Most Recently Changed the Data Record | QAENDERER | — | CHAR | 12 | 0 |
| `ERSTELLDAT` | Date on Which the Data Record Was Created | QDATUMERST | — | DATS | 8 | 0 |
| `AENDERDAT` | Date on Which Data Record Was Changed | QDATUMAEND | — | DATS | 8 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `TFDIR` | `FBNAME` |
