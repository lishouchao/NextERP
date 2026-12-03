# T52GI — SAP ECC 表结构

- **字段总数**: 5
- **所属模块**: ECC hr
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `MOLGA` | Country Grouping | MOLGA | T500L | CHAR | 2 | 0 |
| `JURIS` | Code for jurisdiction | P_JURIS | T52G0 | CHAR | 4 | 0 |
| `GCATE` | Code for category | P_GCATE | T52G2 | CHAR | 1 | 0 |
| `GFCOD` | Garnishee fee rule | P_GFCOD | — | CHAR | 1 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T500L` | `MOLGA` |
| `T52G0` | `JURIS` |
| `T52G2` | `GCATE` |
