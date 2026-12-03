# T5N1E — SAP ECC 表结构

- **字段总数**: 7
- **所属模块**: ECC hr
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `ZKVGP` | Private Health Insurance Group | P05_ZKVGP | — | CHAR | 2 | 0 |
| `PKLAS` | Contribution Scale for Health Insurance | P05_PKLAS | — | CHAR | 2 | 0 |
| `ZKLFT` | Minimum Age (Health Insurance Group) | P05_ZKLFT | — | CHAR | 2 | 0 |
| `ENDDA` | End Date | ENDDA | — | DATS | 8 | 0 |
| `BEGDA` | Start Date | BEGDA | — | DATS | 8 | 0 |
| `ZKBDR` | Private Health Insurance Premium | P05_ZKBDR | — | CURR | 6 | 2 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
