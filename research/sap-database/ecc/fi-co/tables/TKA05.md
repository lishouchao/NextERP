# TKA05 — SAP ECC 表结构

- **字段总数**: 12
- **所属模块**: ECC fi-co
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | — | CLNT | 3 | 0 |
| `KOSAR` | Cost Center Category | KOSAR | — | CHAR | 1 | 0 |
| `BKZKP` | Lock Indicator for Actual Primary Postings | BKZKP | — | CHAR | 1 | 0 |
| `BKZKS` | Lock Indicator for Actual Secondary Costs | BKZKS | — | CHAR | 1 | 0 |
| `BKZER` | Lock Indicator for Actual Revenue Postings | BKZER | — | CHAR | 1 | 0 |
| `BKZOB` | Lock Indicator for Commitment Update | BKZOB | — | CHAR | 1 | 0 |
| `PKZKP` | Lock Indicator for Plan Primary Costs | PKZKP | — | CHAR | 1 | 0 |
| `PKZKS` | Lock Indicator for Plan Secondary Costs | PKZKS | — | CHAR | 1 | 0 |
| `PKZER` | Lock Indicator for Planning Revenues | PKZER | — | CHAR | 1 | 0 |
| `VMETH` | Indicator for Allowed Allocation Methods | VMETH | — | CHAR | 2 | 0 |
| `MGEFL` | Indicator for Recording Consumption Quantities | MGEFL | — | CHAR | 1 | 0 |
| `FUNC_AREA` | Functional Area | FKBER | TFKB | CHAR | 16 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `TFKB` | `FUNC_AREA` |
