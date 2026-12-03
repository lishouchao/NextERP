# TVRMAVK — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table TVRMAVK.

- **字段总数**: 3
- **主键字段**: 2
- **所属模块**: SD 销售与分销
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `VORGA` | Repair procedure: Action | CHAR | 3 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `VORGA` | Repair procedure: Action | CHAR | 3 | 0 | — | RMA_VORGA |
|  | `KALSU` | Procedure for material determination | CHAR | 6 | 0 | T683 | KALSU |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T683` | `KALSU` |
