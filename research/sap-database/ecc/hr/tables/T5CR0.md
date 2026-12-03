# T5CR0 — SAP ECC 表结构

- **字段总数**: 10
- **所属模块**: ECC hr
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `MOLGA` | Country Grouping | MOLGA | T500L | CHAR | 2 | 0 |
| `APPLI` | Subapplication | P_APPL | T596A | CHAR | 4 | 0 |
| `GESCH` | Gender Key | GESCH | — | CHAR | 1 | 0 |
| `ENDGD` | Latest Date of Birth | P02_ENDGD | — | DATS | 8 | 0 |
| `BEGGD` | Earliest Date of Birth | P02_BEGGD | — | DATS | 8 | 0 |
| `RALTR` | Statutory Pension Age | P02_RALTER | — | NUMC | 3 | 0 |
| `REDAT` | Key Date for Start of Pension | P02_RDATUM | — | DATS | 8 | 0 |
| `REGEL` | Special Processing Rule for Determining the Pension Age | P02_REGEL | — | CHAR | 2 | 0 |
| `RPARM` | Rule Parameter for Special Processing | P02_RPARM | — | CHAR | 4 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T500L` | `MOLGA` |
| `T596A` | `APPLI` |
