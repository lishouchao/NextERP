# COMC_TEXT_P — SAP ECC 表结构

- **字段总数**: 3
- **所属模块**: ECC fi-co
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `CLIENT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `OBJECT` | Text Object | COMT_TEXT_TEXTOBJECT | COMC_TEXT_O | CHAR | 10 | 0 |
| `TEXTPROCEDURE` | Text Schema | COMT_TEXT_DET_PROCEDURE | — | CHAR | 8 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `COMC_TEXT_O` | `OBJECT` |
| `T000` | `CLIENT` |
