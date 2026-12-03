# T5ES4 — SAP ECC 表结构

- **字段总数**: 6
- **所属模块**: ECC hr
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | — | CLNT | 3 | 0 |
| `RESOL` | Legal regulation applicable | PES_RESOL | — | NUMC | 5 | 0 |
| `TIPRE` | Resolution type | PES_TIPRES | — | NUMC | 2 | 0 |
| `FECRE` | Date of legal regulation | FEDEC | — | DATS | 8 | 0 |
| `REFRE` | Associated reference | PES_REFER | — | CHAR | 17 | 0 |
| `TEXTO` | Text length 32 | TEXT32 | — | CHAR | 32 | 0 |
