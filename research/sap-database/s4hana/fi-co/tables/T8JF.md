# T8JF — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T8JF.

- **字段总数**: 14
- **主键字段**: 4
- **所属模块**: FI/CO 财务会计与管理会计
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `BUKRS` | Company Code | CHAR | 4 |
| 3 | `VNAME` | Joint venture | CHAR | 6 |
| 4 | `EGRUP` | Equity group | CHAR | 3 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `BUKRS` | Company Code | CHAR | 4 | 0 | T001 | BUKRS |
| 🔑 | `VNAME` | Joint venture | CHAR | 6 | 0 | T8JV | JV_NAME |
| 🔑 | `EGRUP` | Equity group | CHAR | 3 | 0 | — | JV_EGROUP |
|  | `OPSHARE` | Operated Share | DEC | 9 | 6 | — | JV_OPSHARE |
|  | `NOPSHARE` | Non-Operated Share | DEC | 9 | 6 | — | JV_NOSHARE |
|  | `EGROUPACT` | Equity Group Active Status | CHAR | 1 | 0 | — | JV_EGPACT |
|  | `EGROUPSUS` | Equity Group Suspended | CHAR | 1 | 0 | — | JV_EGPSUS |
|  | `GRPSUSPER` | Equity Group Suspended Period | NUMC | 3 | 0 | — | JV_GSUSPER |
|  | `GRPSUSYEAR` | JV Group Suspense Year | NUMC | 4 | 0 | — | JV_GSUSYR |
|  | `EGROUPUSUS` | JV Equity Group Unsuspensed | CHAR | 1 | 0 | — | JV_EGPUSUS |
|  | `GRPUSUSPER` | JV Group Unsuspensed Period | NUMC | 3 | 0 | — | JV_GUSUSP |
|  | `GRPUSUSYER` | JV Group Unsuspensed Year | NUMC | 4 | 0 | — | JV_GUSUSYR |
|  | `NPIGROUP` | JV Net Profit Interest Group | CHAR | 4 | 0 | T8J2A | JV_NPIGRP |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T001` | `BUKRS` |
| `T8J2A` | `NPIGROUP` |
| `T8JV` | `VNAME` |
