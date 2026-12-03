# TVAG — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table TVAG.

- **字段总数**: 8
- **主键字段**: 2
- **所属模块**: SD 销售与分销
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `ABGRU` | Reason for Rejection of Sales Documents | CHAR | 2 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `ABGRU` | Reason for Rejection of Sales Documents | CHAR | 2 | 0 | — | ABGRU_VA |
|  | `DRAGR` | Output Settings | CHAR | 1 | 0 | — | DRAGR |
|  | `EP_OFF` | Resource Item Open Again | CHAR | 1 | 0 | — | EP_OFF |
|  | `FK_ERL` | Not Relevant for Billing | CHAR | 1 | 0 | — | FK_ERL |
|  | `KOWRR` | Statistical Values | CHAR | 1 | 0 | — | KOWRR |
|  | `FSH_PQR_SPEC` | Relevant for Partial Quantity Rejection | CHAR | 1 | 0 | — | FSH_PQR_SPEC |
|  | `FSH_ARUNREJ_SPEC` | Drop Requirements for STO and SO Items | CHAR | 1 | 0 | — | FSH_ARUNREJ_ACT |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
