# T5F99R_WPFUN — SAP ECC 表结构

- **字段总数**: 4
- **所属模块**: ECC hr
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `MOLGA` | Country Grouping | MOLGA | T500L | CHAR | 2 | 0 |
| `WPFUN` | Functional Area | P_99S_WPFUN | — | NUMC | 4 | 0 |
| `WPTXT` | Functional Area Text | P_99S_WPTXT | — | CHAR | 60 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T500L` | `MOLGA` |
