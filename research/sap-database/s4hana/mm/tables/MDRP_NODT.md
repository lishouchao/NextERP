# MDRP_NODT — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table MDRP_NODT.

- **字段总数**: 8
- **主键字段**: 1
- **所属模块**: MM 物料管理
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `NODETYPE` | Node type: supply chain network | CHAR | 3 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `NODETYPE` | Node type: supply chain network | CHAR | 3 | 0 | — | NODETYPE |
|  | `ICONBIG` | Icon in text fields (substitute display, alias) | CHAR | 4 | 0 | * | ICON_D |
|  | `ICONMIDDLE` | Icon in text fields (substitute display, alias) | CHAR | 4 | 0 | * | ICON_D |
|  | `ICONSMALL` | Icon in text fields (substitute display, alias) | CHAR | 4 | 0 | * | ICON_D |
|  | `PLANTFLG` | Indicator: node = plant | CHAR | 1 | 0 | — | PLANTFLG |
|  | `SUPPFLG` | Indicator node = vendor | CHAR | 1 | 0 | — | SUPPFLG |
|  | `CUSTFLG` | Indicator: node = customer | CHAR | 1 | 0 | — | CUSTFLG |
|  | `STOCKFLG` | Indicator: node = warehouse | CHAR | 1 | 0 | — | STOCKFLG |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
