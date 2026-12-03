# T8J2A — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T8J2A.

- **字段总数**: 4
- **主键字段**: 3
- **所属模块**: FI/CO 财务会计与管理会计
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `BUKRS` | Company Code | CHAR | 4 |
| 3 | `NPIGROUP` | JV Net Profit Interest Group | CHAR | 4 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `BUKRS` | Company Code | CHAR | 4 | 0 | T001 | BUKRS |
| 🔑 | `NPIGROUP` | JV Net Profit Interest Group | CHAR | 4 | 0 | — | JV_NPIGRP |
|  | `NPIPAYPER` | JV Net Profit Interest Group Payout Percentage | DEC | 9 | 6 | — | JV_NPIPPER |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T001` | `BUKRS` |
