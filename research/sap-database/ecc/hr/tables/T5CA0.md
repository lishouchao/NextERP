# T5CA0 — SAP ECC 表结构

- **字段总数**: 7
- **所属模块**: ECC hr
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `MOLGA` | Country Grouping | MOLGA | T500L | CHAR | 2 | 0 |
| `APPLI` | Subapplication code | P02_APPLI | T5CBY | CHAR | 2 | 0 |
| `ACLAS` | HR-CH: EE Attributes Class | P02_ACLAS | T5CAP | CHAR | 2 | 0 |
| `ATTRI` | HR-CH: EE Attribute | P02_ATTRI | — | NUMC | 2 | 0 |
| `ENDDA` | End Date | ENDDA | — | DATS | 8 | 0 |
| `BEGDA` | Start Date | BEGDA | — | DATS | 8 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T500L` | `MOLGA` |
| `T5CAP` | `ACLAS` |
| `T5CBY` | `APPLI` |
