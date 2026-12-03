# T5A2F — SAP ECC 表结构

- **字段总数**: 6
- **所属模块**: ECC hr
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | — | CLNT | 3 | 0 |
| `FZAMT` | Tax office number | FZAMA | — | NUMC | 4 | 0 |
| `FTEXT` | Tax Office Text | FAMTX | — | CHAR | 57 | 0 |
| `STRAS` | House number and street | STRAS | — | CHAR | 30 | 0 |
| `PSTLZ` | Postal Code | PSTLZ | — | CHAR | 10 | 0 |
| `ORT01` | City | ORT01 | — | CHAR | 25 | 0 |
