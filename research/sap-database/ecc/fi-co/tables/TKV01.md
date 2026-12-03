# TKV01 — SAP ECC 表结构

- **字段总数**: 11
- **所属模块**: ECC fi-co
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `AWOBA` | Variances: Object Type | AWOBA | — | CHAR | 2 | 0 |
| `AWSLS` | Variance Key | AWSLS | — | CHAR | 6 | 0 |
| `AWKUM` | Variances: Cumulation | AWKUM | — | CHAR | 1 | 0 |
| `AWDEG` | Level of Detail for Variances | AWDEG | — | CHAR | 1 | 0 |
| `AWEPS` | Variances: Write Line Items | AWEPS | — | CHAR | 1 | 0 |
| `AWESO` | Calculate Target Costs | AWESO | — | CHAR | 1 | 0 |
| `AWESP` | Calculate Cost Split | AWESP | — | CHAR | 1 | 0 |
| `AWEAU` | Calculate Scrap | AWEAU | — | CHAR | 1 | 0 |
| `AWEAB` | Calculate Variances | AWEAB | — | CHAR | 1 | 0 |
| `AWEWP` | Calculate Work in Process | AWEWP | — | CHAR | 1 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
