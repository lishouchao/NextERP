# T8JF — SAP ECC 表结构

- **字段总数**: 14
- **所属模块**: ECC fi-co
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `BUKRS` | Company Code | BUKRS | T001 | CHAR | 4 | 0 |
| `VNAME` | Joint Venture | JV_NAME | T8JV | CHAR | 6 | 0 |
| `EGRUP` | Equity group | JV_EGROUP | — | CHAR | 3 | 0 |
| `OPSHARE` | Operated Share | JV_OPSHARE | — | DEC | 9 | 6 |
| `NOPSHARE` | Non-Operated Share | JV_NOSHARE | — | DEC | 9 | 6 |
| `EGROUPACT` | Equity Group Active Status | JV_EGPACT | — | CHAR | 1 | 0 |
| `EGROUPSUS` | Equity Group Suspended | JV_EGPSUS | — | CHAR | 1 | 0 |
| `GRPSUSPER` | Equity Group Suspended Period | JV_GSUSPER | — | NUMC | 3 | 0 |
| `GRPSUSYEAR` | JV Group Suspense Year | JV_GSUSYR | — | NUMC | 4 | 0 |
| `EGROUPUSUS` | JV Equity Group Unsuspensed | JV_EGPUSUS | — | CHAR | 1 | 0 |
| `GRPUSUSPER` | JV Group Unsuspensed Period | JV_GUSUSP | — | NUMC | 3 | 0 |
| `GRPUSUSYER` | JV Group Unsuspensed Year | JV_GUSUSYR | — | NUMC | 4 | 0 |
| `NPIGROUP` | JV Net Profit Interest Group | JV_NPIGRP | T8J2A | CHAR | 4 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T001` | `BUKRS` |
| `T8J2A` | `NPIGROUP` |
| `T8JV` | `VNAME` |
