# T5EIA — SAP ECC 表结构

- **字段总数**: 7
- **所属模块**: ECC hr
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `REGFI` | Tax modifier (employment tax) | CODAU | — | NUMC | 2 | 0 |
| `CPER1` | Payment key | CPERX | — | CHAR | 1 | 0 |
| `ENDDA` | End Date | ENDDA | — | DATS | 8 | 0 |
| `BEGDA` | Start Date | BEGDA | — | DATS | 8 | 0 |
| `INF62` | Employment tax (IRPF): Entry allowed in infotype 62 | PES_INF62 | — | CHAR | 1 | 0 |
| `CTEXT` | Text Field of Length 60 | TEXT60 | — | CHAR | 60 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
