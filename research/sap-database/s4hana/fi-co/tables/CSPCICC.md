# CSPCICC — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table CSPCICC.

- **字段总数**: 3
- **主键字段**: 3
- **所属模块**: FI/CO 财务会计与管理会计
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `SPC2K` | Indicator for SPEC2000 (ATA or AECMA version) | CHAR | 1 |
| 3 | `ADICC` | Interchangeability Code | NUMC | 2 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | * | MANDT |
| 🔑 | `SPC2K` | Indicator for SPEC2000 (ATA or AECMA version) | CHAR | 1 | 0 | — | SPC2K |
| 🔑 | `ADICC` | Interchangeability Code | NUMC | 2 | 0 | — | ADICC |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
