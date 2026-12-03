# TVFAP — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table TVFAP.

- **字段总数**: 6
- **主键字段**: 2
- **所属模块**: SD 销售与分销
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `FAUPR` | Shipment Cost Information Profile | CHAR | 14 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `FAUPR` | Shipment Cost Information Profile | CHAR | 14 | 0 | — | FAUPR |
|  | `TPLST` | Transportation planning point | CHAR | 4 | 0 | TTDS | TPLST |
|  | `SHTYP` | Shipment type | CHAR | 4 | 0 | TVTK | SHTYP |
|  | `KALSM` | Pricing Procedure in Pricing | CHAR | 6 | 0 | T683 | KALSMASD |
|  | `SABWL` | Immediate processing | CHAR | 1 | 0 | — | SABWL |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T683` | `KALSM` |
| `TTDS` | `TPLST` |
| `TVTK` | `SHTYP` |
