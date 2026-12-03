# COCF_CU_SRTYPE — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table COCF_CU_SRTYPE.

- **字段总数**: 10
- **主键字段**: 2
- **所属模块**: FI/CO 财务会计与管理会计
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `SRTYPE` | Shift Report Type | CHAR | 10 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | * | MANDT |
| 🔑 | `SRTYPE` | Shift Report Type | CHAR | 10 | 0 | — | COCF_SR_SRTYPE |
|  | `NO_GAPS` | Shift Reports Without Gaps | CHAR | 1 | 0 | — | COCF_CU_SR_NOGAPS |
|  | `USE_SIGN` | Use Digital Signature | CHAR | 1 | 0 | — | COCF_CU_SR_USESIGN |
|  | `SIGN_STRATEGY` | Signature Strategy | CHAR | 8 | 0 | TC85 | SIGNSTRAT |
|  | `VERIFY_SIGN` | Always Check Document When Loading | CHAR | 1 | 0 | — | COCF_CU_SR_VERIFY_SIGN |
|  | `ONE_REP` | Only One Active Shift Report Allowed | CHAR | 1 | 0 | — | COCF_CU_SR_ONEREP |
|  | `USE_BUTTON_MAIL` | Display 'Send E-Mail' Function Key | CHAR | 1 | 0 | — | COCF_CU_SRN_USE_MAIL |
|  | `ORIGIN` | Origin or Use of Shift Note or Report | NUMC | 2 | 0 | — | COCF_SRN_ORIGIN |
|  | `PROTECT_PDF` | Prohibit Changes to PDF Documents | CHAR | 1 | 0 | — | COCF_PROTECT_PDF |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `TC85` | `SIGN_STRATEGY` |
