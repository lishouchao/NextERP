# TKV01 — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table TKV01.

- **字段总数**: 11
- **主键字段**: 3
- **所属模块**: FI/CO 财务会计与管理会计
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `AWOBA` | Variances: Object Type | CHAR | 2 |
| 3 | `AWSLS` | Variance Key | CHAR | 6 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `AWOBA` | Variances: Object Type | CHAR | 2 | 0 | — | AWOBA |
| 🔑 | `AWSLS` | Variance Key | CHAR | 6 | 0 | — | AWSLS |
|  | `AWKUM` | Variances: Cumulation | CHAR | 1 | 0 | — | AWKUM |
|  | `AWDEG` | Level of Detail for Variances | CHAR | 1 | 0 | — | AWDEG |
|  | `AWEPS` | Variances: Write Line Items | CHAR | 1 | 0 | — | AWEPS |
|  | `AWESO` | Calculate Target Costs | CHAR | 1 | 0 | — | AWESO |
|  | `AWESP` | Calculate Cost Split | CHAR | 1 | 0 | — | AWESP |
|  | `AWEAU` | Calculate Scrap | CHAR | 1 | 0 | — | AWEAU |
|  | `AWEAB` | Calculate Variances | CHAR | 1 | 0 | — | AWEAB |
|  | `AWEWP` | Calculate Work in Process | CHAR | 1 | 0 | — | AWEWP |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
