# FINS_GLACC_SUBTY — SAP S/4HANA 表结构

> SAP table FINS_GLACC_SUBTY has 2 primary key fields: GLACCOUNT_TYPE,GLACCOUNT_SUBTYPE.

- **字段总数**: 4
- **主键字段**: 2
- **所属模块**: FI/CO 财务会计与管理会计
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `GLACCOUNT_TYPE` | Type of a General Ledger Account | CHAR | 1 |
| 2 | `GLACCOUNT_SUBTYPE` | Subtype of a GL Account | CHAR | 1 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `GLACCOUNT_TYPE` | Type of a General Ledger Account | CHAR | 1 | 0 | — | GLACCOUNT_TYPE |
| 🔑 | `GLACCOUNT_SUBTYPE` | Subtype of a GL Account | CHAR | 1 | 0 | — | GLACCOUNT_SUBTYPE |
|  | `FAUSS` | Field Status Definition for G/L Accounts | CHAR | 40 | 0 | — | FAUSS |
|  | `MAIN_SUBTYPE` | Subtype of a GL Account | CHAR | 1 | 0 | FINS_GLACC_SUBTY | GLACCOUNT_SUBTYPE |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `FINS_GLACC_SUBTY` | `MAIN_SUBTYPE` |
