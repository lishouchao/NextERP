# TVMS — SAP ECC 表结构

- **字段总数**: 22
- **所属模块**: ECC sd
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `VMSTA` | Distribution-chain-specific material status | VMSTA | — | CHAR | 2 | 0 |
| `SPVBA` | Blocked for inquiry | SPVBA | — | CHAR | 1 | 0 |
| `SPVBB` | Blocked for quotation | SPVBB | — | CHAR | 1 | 0 |
| `SPVBC` | Blocked for sales order | SPVBC | — | CHAR | 1 | 0 |
| `SPVBD` | Blocked for product proposal | SPVBD | — | CHAR | 1 | 0 |
| `SPVBE` | Blocked for scheduling agreement | SPVBE | — | CHAR | 1 | 0 |
| `SPVBF` | Blocked for value contract | SPVBF_VMS | — | CHAR | 1 | 0 |
| `SPVBG` | Blocked for contract | SPVBG | — | CHAR | 1 | 0 |
| `SPVBH` | Blocked for returns | SPVBH | — | CHAR | 1 | 0 |
| `SPVBI` | Blocked for free of charge delivery | SPVBI | — | CHAR | 1 | 0 |
| `SPVBJ` | Blocked for delivery | SPVBJ | — | CHAR | 1 | 0 |
| `SPVBK` | Blocked for credit memo request | SPVBK | — | CHAR | 1 | 0 |
| `SPVBL` | Blocked for debit memo request | SPVBL | — | CHAR | 1 | 0 |
| `LIFSP` | Schedule line blocked for delivery | LIFSP_EP | TVLS | CHAR | 2 | 0 |
| `WAUFT` | Blocked for allocation table | WAUFT | — | CHAR | 1 | 0 |
| `WREPL` | Blocked for Replenishment | WREPL | — | CHAR | 1 | 0 |
| `WSTOR` | Blocked for store order | WSTOR | — | CHAR | 1 | 0 |
| `JSPQP` | Locked for Quantity Planning | JSPQP | — | CHAR | 1 | 0 |
| `JSPOG` | Locked for Order Generation | JSPOG | — | CHAR | 1 | 0 |
| `JSPRP` | Locked for Returns | JSPRP | — | CHAR | 1 | 0 |
| `JSPIP` | Locked for Insert Planning | JSPIP | — | CHAR | 1 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `TVLS` | `LIFSP` |
