# T5F1A — SAP ECC 表结构

- **字段总数**: 6
- **所属模块**: ECC hr
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `ORGAN` | SI contribution funds | ORGA1 | — | CHAR | 4 | 0 |
| `OTEXT` | Insurance Organizations | ORTEX | — | CHAR | 10 | 0 |
| `OLTEX` | Insurance organization text | OLTEX | — | CHAR | 25 | 0 |
| `CATEG` | Insur. org. category | P06_CATCC | — | CHAR | 3 | 0 |
| `ORG_CODE` | Official agency code | P06_ORG_CD | T5F1AF | CHAR | 9 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T5F1AF` | `ORG_CODE` |
