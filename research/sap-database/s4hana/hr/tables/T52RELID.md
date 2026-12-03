# T52RELID — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T52RELID.

- **字段总数**: 4
- **主键字段**: 1
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `RELID` | Area identifier for cluster in tables PCLx | CHAR | 2 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `RELID` | Area identifier for cluster in tables PCLx | CHAR | 2 | 0 | — | RELID_PCL |
|  | `TYPENAME` | Type name in dictionary for HR cluster tables PCLx | CHAR | 30 | 0 | — | HRPCLX_TYPE |
|  | `VERSION` | Version of an Area in a PCLx Cluster | CHAR | 2 | 0 | — | PVRSN |
|  | `TABNAME` | Name of PCLx Cluster Table | CHAR | 4 | 0 | — | HRPCLX_TABNAME |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
