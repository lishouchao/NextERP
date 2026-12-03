# CRMC_PARTNER_PDD — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table CRMC_PARTNER_PDD.

- **字段总数**: 5
- **主键字段**: 2
- **所属模块**: PP 生产计划
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `CLIENT` | Client | CLNT | 3 |
| 2 | `DETERM_PROC` | ID of a Partner Determination Procedure | CHAR | 8 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `CLIENT` | Client | CLNT | 3 | 0 | — | MANDT |
| 🔑 | `DETERM_PROC` | ID of a Partner Determination Procedure | CHAR | 8 | 0 | — | COMT_PARTNER_DETERM_PROC |
|  | `NO_DETERMINATION` | No Partner Determination for Partner Functions in Part.Proc. | CHAR | 1 | 0 | — | COMT_PARTNER_NO_DETERMINATION |
|  | `SCOPE` | Permitted Partner Functions | CHAR | 1 | 0 | — | COMT_PARTNER_PROC_SCOPE |
|  | `DETERM_LOG` | Partner Logging | CHAR | 1 | 0 | — | COMT_PARTNER_DETERM_LOG |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
