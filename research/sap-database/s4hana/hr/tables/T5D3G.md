# T5D3G — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T5D3G.

- **字段总数**: 6
- **主键字段**: 3
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `ANLAG` | Type of investment/asset for capital formation | CHAR | 1 |
| 3 | `ENDDA` | End Date | DATS | 8 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | * | MANDT |
| 🔑 | `ANLAG` | Type of investment/asset for capital formation | CHAR | 1 | 0 | — | VBAFM |
| 🔑 | `ENDDA` | End Date | DATS | 8 | 0 | — | ENDDA |
|  | `BEGDA` | Start Date | DATS | 8 | 0 | — | BEGDA |
|  | `SPAZL` | Employee savings bonus in percent | NUMC | 4 | 0 | — | SPAZL |
|  | `MNKEN` | Indicator: Default Payee | CHAR | 1 | 0 | — | MNKEN |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
