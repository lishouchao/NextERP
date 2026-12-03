# CEPCT — SAP ECC 表结构

- **字段总数**: 8
- **所属模块**: ECC fi-co
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `SPRAS` | Language Key | SPRAS | T002 | LANG | 1 | 0 |
| `PRCTR` | Profit Center | PRCTR | CEPC | CHAR | 10 | 0 |
| `DATBI` | Valid To Date | DATBI | — | DATS | 8 | 0 |
| `KOKRS` | Controlling Area | KOKRS | CEPC | CHAR | 4 | 0 |
| `KTEXT` | General Name | KTEXT | — | CHAR | 20 | 0 |
| `LTEXT` | Long Text | LTEXT | — | CHAR | 40 | 0 |
| `MCTXT` | Search term for matchcode search | MCPCT | — | CHAR | 20 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `CEPC` | `PRCTR`, `KOKRS` |
| `T000` | `MANDT` |
| `T002` | `SPRAS` |
