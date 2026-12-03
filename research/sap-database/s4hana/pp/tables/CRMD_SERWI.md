# CRMD_SERWI — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table CRMD_SERWI.

- **字段总数**: 3
- **主键字段**: 2
- **所属模块**: PP 生产计划
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `CLIENT` | Client | CLNT | 3 |
| 2 | `SRV_SERWI` | Service Profile | CHAR | 10 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `CLIENT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `SRV_SERWI` | Service Profile | CHAR | 10 | 0 | — | CRMT_SRV_SERWI |
|  | `SRV_RULE_ID` | Internal Identification of Rules of Periodic Appointments | CHAR | 25 | 0 | — | SC_RULEID |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `CLIENT` |
