# FINSC_CLSNGSTEP — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table FINSC_CLSNGSTEP.

- **字段总数**: 2
- **主键字段**: 2
- **所属模块**: FI/CO 财务会计与管理会计
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `CLOSINGSTEP` | Closing step | NUMC | 3 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | — | MANDT |
| 🔑 | `CLOSINGSTEP` | Closing step | NUMC | 3 | 0 | — | FINS_CLOSINGSTEP |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
