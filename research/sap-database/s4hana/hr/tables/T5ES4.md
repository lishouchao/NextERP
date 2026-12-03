# T5ES4 — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T5ES4.

- **字段总数**: 6
- **主键字段**: 2
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `RESOL` | Legal regulation applicable | NUMC | 5 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | * | MANDT |
| 🔑 | `RESOL` | Legal regulation applicable | NUMC | 5 | 0 | — | PES_RESOL |
|  | `TIPRE` | Resolution type | NUMC | 2 | 0 | — | PES_TIPRES |
|  | `FECRE` | Date of legal regulation | DATS | 8 | 0 | — | FEDEC |
|  | `REFRE` | Associated reference | CHAR | 17 | 0 | — | PES_REFER |
|  | `TEXTO` | Text length 32 | CHAR | 32 | 0 | — | TEXT32 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
