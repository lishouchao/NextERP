# MDMA_PRF — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table MDMA_PRF.

- **字段总数**: 3
- **主键字段**: 2
- **所属模块**: MM 物料管理
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `MDMA_PROFILE` | MRP Area Profile | CHAR | 12 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | — | MANDT |
| 🔑 | `MDMA_PROFILE` | MRP Area Profile | CHAR | 12 | 0 | — | MDMA_PROFILE |
|  | `MDMA_PROFILE_DESC` | MRP Area Profile Description | CHAR | 40 | 0 | — | MDMA_PROFILE_DESC |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
