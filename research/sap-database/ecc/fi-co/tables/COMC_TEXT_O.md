# COMC_TEXT_O — SAP ECC 表结构

- **字段总数**: 4
- **所属模块**: ECC fi-co
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `CLIENT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `OBJECT` | Text Object | COMT_TEXT_TEXTOBJECT | TTXOB | CHAR | 10 | 0 |
| `KEYSTRUCTURE` | Key Structure for Text | COMT_TEXT_KEYSTRUCTURE | DD02L | CHAR | 30 | 0 |
| `COMSTRUCTURE` | Structure for Communication with Text Processing | COMT_TEXT_COMSTRUCTURE | DD02L | CHAR | 30 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `DD02L` | `KEYSTRUCTURE`, `COMSTRUCTURE` |
| `T000` | `CLIENT` |
| `TTXOB` | `OBJECT` |
