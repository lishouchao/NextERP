# TVKD — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table TVKD.

- **字段总数**: 2
- **主键字段**: 2
- **所属模块**: SD 销售与分销
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `KALKS` | Customer Classification for Pricing Procedure Determination | CHAR | 2 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | * | MANDT |
| 🔑 | `KALKS` | Customer Classification for Pricing Procedure Determination | CHAR | 2 | 0 | — | KALKS |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
