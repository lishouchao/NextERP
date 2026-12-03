# CRMS4C_PSO_PRF — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table CRMS4C_PSO_PRF.

- **字段总数**: 2
- **主键字段**: 2
- **所属模块**: PP 生产计划
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `CLIENT` | Client | CLNT | 3 |
| 2 | `PROC_STP_OVW_PRFL` | Profile for Process Step Overview | CHAR | 8 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `CLIENT` | Client | CLNT | 3 | 0 | — | MANDT |
| 🔑 | `PROC_STP_OVW_PRFL` | Profile for Process Step Overview | CHAR | 8 | 0 | — | CRMS4_PROC_STP_OVW_PRFL |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
