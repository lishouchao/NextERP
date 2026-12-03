# FEBCL — SAP ECC 表结构

- **字段总数**: 12
- **所属模块**: ECC fi-co
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `KUKEY` | Short key (surrogate) | KUKEY_EB | — | NUMC | 8 | 0 |
| `ESNUM` | Memo record number (line item number in bank statement) | ESNUM_EB | — | NUMC | 5 | 0 |
| `CSNUM` | Clearing record number | CSNUM_EB | — | NUMC | 3 | 0 |
| `AGBUK` | Company Code | BUKRS | — | CHAR | 4 | 0 |
| `KOART` | Account Type | KOART | — | CHAR | 1 | 0 |
| `AGKON` | Account Number or Key of a Worklist | AGKON | — | CHAR | 16 | 0 |
| `AGUMS` | Special G/L Indicators for Selection | AGUMS | — | CHAR | 10 | 0 |
| `XFIFO` | Indicator: Distribute automatically by due date | XFIFO_F05A | — | CHAR | 1 | 0 |
| `SELFD` | Field Name from the Document Index | FELDN_F05A | — | CHAR | 5 | 0 |
| `SELVON` | Input Field for Search Criterion for Selecting Open Items | SEL01_F05A | — | CHAR | 20 | 0 |
| `SELBIS` | Input Field for Search Criterion for Selecting Open Items | SEL01_F05A | — | CHAR | 20 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
