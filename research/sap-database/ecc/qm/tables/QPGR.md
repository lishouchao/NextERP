# QPGR — SAP ECC 表结构

- **字段总数**: 10
- **所属模块**: ECC qm
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `KATALOGART` | Catalog | QKATART | TQ15 | CHAR | 1 | 0 |
| `CODEGRUPPE` | Code Group | QCODEGRP | — | CHAR | 8 | 0 |
| `ERSTELLER` | Name of User Who Created the Data Record | QERSTELLER | — | CHAR | 12 | 0 |
| `E_DATUM` | Date on Which the Data Record Was Created | QDATUMERST | — | DATS | 8 | 0 |
| `AENDERER` | Name of User who Most Recently Changed the Data Record | QAENDERER | — | CHAR | 12 | 0 |
| `A_DATUM` | Date on Which Data Record Was Changed | QDATUMAEND | — | DATS | 8 | 0 |
| `VERWENDUNG` | Data Record Is Used | QVERW | — | CHAR | 1 | 0 |
| `INAKTIV` | Status of Code Group or Code Record | QINAK | — | CHAR | 1 | 0 |
| `STATUS` | Status of Master Record | QLOESCHKZ1 | — | CHAR | 1 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `TQ15` | `KATALOGART` |
