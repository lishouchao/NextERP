# QPSP — SAP ECC 表结构

- **字段总数**: 7
- **所属模块**: ECC qm
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `SPCKRIT` | SPC Criterion | QSPCKRIT | — | CHAR | 3 | 0 |
| `FUNCTION` | Name of Function Module | QFBNAME | TFDIR | CHAR | 30 | 0 |
| `AP_PLANV` | Key for task list usage | AP_PLANV | TC23 | CHAR | 3 | 0 |
| `KZRASTER` | Control Chart Assignment for Each Inspection Point | QQRKKZRAST | — | CHAR | 1 | 0 |
| `ANAME` | Name of Person Who Changed Object | AENAM | — | CHAR | 12 | 0 |
| `ADATUM` | Changed On | AEDAT | — | DATS | 8 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `TC23` | `AP_PLANV` |
| `TFDIR` | `FUNCTION` |
