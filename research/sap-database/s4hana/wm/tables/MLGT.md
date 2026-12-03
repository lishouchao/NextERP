# MLGT — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table MLGT.

- **字段总数**: 12
- **主键字段**: 4
- **所属模块**: WM 仓库管理
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `MATNR` | Material Number | CHAR | 40 |
| 3 | `LGNUM` | Warehouse Number / Warehouse Complex | CHAR | 3 |
| 4 | `LGTYP` | Storage Type | CHAR | 3 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `MATNR` | Material Number | CHAR | 40 | 0 | MARA | MATNR |
| 🔑 | `LGNUM` | Warehouse Number / Warehouse Complex | CHAR | 3 | 0 | MLGN | LGNUM |
| 🔑 | `LGTYP` | Storage Type | CHAR | 3 | 0 | T301 | LGTYP |
|  | `LVORM` | Deletion flag for all material data of a storage type | CHAR | 1 | 0 | — | LVOLT |
|  | `LGPLA` | Storage Bin | CHAR | 10 | 0 | LAGP | LGPLA |
|  | `LPMAX` | Maximum storage bin quantity | QUAN | 13 | 3 | — | MLGT_LPMAX |
|  | `LPMIN` | Minimum storage bin quantity | QUAN | 13 | 3 | — | MLGT_LPMIN |
|  | `MAMNG` | Control quantity | QUAN | 13 | 3 | — | MLGT_MAMNG |
|  | `NSMNG` | Replenishment quantity | QUAN | 13 | 3 | — | MLGT_NSMNG |
|  | `KOBER` | Picking Area | CHAR | 3 | 0 | T30A | KOBER |
|  | `RDMNG` | Rounding qty | QUAN | 13 | 3 | — | MLGT_RDMNG |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `LAGP` | `LGPLA` |
| `MARA` | `MATNR` |
| `MLGN` | `LGNUM` |
| `T000` | `MANDT` |
| `T301` | `LGTYP` |
| `T30A` | `KOBER` |
