# IFIMASTFIXASSET — SAP S/4HANA 表结构

> SAP table IFIMASTFIXASSET has 3 primary key fields: MANDT,COMPANYCODE,MASTERFIXEDASSET.

- **字段总数**: 5
- **主键字段**: 3
- **所属模块**: PM 工厂维护
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `COMPANYCODE` | Company Code | CHAR | 4 |
| 3 | `MASTERFIXEDASSET` | Main Asset Number | CHAR | 12 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | — | MANDT |
| 🔑 | `COMPANYCODE` | Company Code | CHAR | 4 | 0 | T001 | BUKRS |
| 🔑 | `MASTERFIXEDASSET` | Main Asset Number | CHAR | 12 | 0 | — | ANLN1 |
|  | `MASTERFIXEDASSETDESCRIPTION` | Asset Main Number Text | CHAR | 50 | 0 | — | ANLHTXT |
|  | `ASSETAUTHORIZATIONCONTEXT` | Asset Authorization Context | CHAR | 10 | 0 | — | FAA_AUTHCNTXT |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T001` | `COMPANYCODE` |
