# TVVD — SAP ECC 表结构

- **字段总数**: 9
- **所属模块**: ECC sd
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `VPROF` | Profile with default values for contract data | VPROF | — | CHAR | 4 | 0 |
| `VLAUFK` | Validity period category of contract | VLAUK_VEDA | TVLZ | CHAR | 2 | 0 |
| `VKUESCH` | Assignment cancellation procedure/cancellation rule | VKUES_VEDA | TVKS | CHAR | 4 | 0 |
| `VAKTSCH` | Action at end of contract | VASCH_VEDA | TVAS | CHAR | 4 | 0 |
| `VBEGREG` | Rule for calculating contract start date | VBREG_VEDA | TVRG | CHAR | 2 | 0 |
| `VENDREG` | Rule for contract end date | RGVTE | TVRG | CHAR | 2 | 0 |
| `VASDR` | Date rule for action | VASDR | TVRG | CHAR | 2 | 0 |
| `ISMSTARTDATEREG` | IS-M: Rule for Start of Billing Period | ISMSTARTDATEREG | TVRG | CHAR | 2 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `TVRG` | `VBEGREG`, `VENDREG`, `VASDR`, `ISMSTARTDATEREG` |
| `T000` | `MANDT` |
| `TVAS` | `VAKTSCH` |
| `TVKS` | `VKUESCH` |
| `TVLZ` | `VLAUFK` |
