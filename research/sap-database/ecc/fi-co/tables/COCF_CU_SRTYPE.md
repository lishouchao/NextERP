# COCF_CU_SRTYPE — SAP ECC 表结构

- **字段总数**: 10
- **所属模块**: ECC fi-co
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | — | CLNT | 3 | 0 |
| `SRTYPE` | Shift Report Type | COCF_SR_SRTYPE | — | CHAR | 10 | 0 |
| `NO_GAPS` | Shift Reports Without Gaps | COCF_CU_SR_NOGAPS | — | CHAR | 1 | 0 |
| `USE_SIGN` | Use Digital Signature | COCF_CU_SR_USESIGN | — | CHAR | 1 | 0 |
| `SIGN_STRATEGY` | Signature Strategy | SIGNSTRAT | TC85 | CHAR | 8 | 0 |
| `VERIFY_SIGN` | Always Check Document When Loading | COCF_CU_SR_VERIFY_SIGN | — | CHAR | 1 | 0 |
| `ONE_REP` | Only One Active Shift Report Allowed | COCF_CU_SR_ONEREP | — | CHAR | 1 | 0 |
| `USE_BUTTON_MAIL` | Display 'Send E-Mail' Function Key | COCF_CU_SRN_USE_MAIL | — | CHAR | 1 | 0 |
| `ORIGIN` | Origin or Use of Shift Note or Report | COCF_SRN_ORIGIN | — | NUMC | 2 | 0 |
| `PROTECT_PDF` | Prohibit Changes to PDF Documents | COCF_PROTECT_PDF | — | CHAR | 1 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `TC85` | `SIGN_STRATEGY` |
