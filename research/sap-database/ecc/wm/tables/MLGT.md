# MLGT — SAP ECC 表结构

- **字段总数**: 12
- **所属模块**: ECC wm
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `MATNR` | Material Number | MATNR | MARA | CHAR | 18 | 0 |
| `LGNUM` | Warehouse Number / Warehouse Complex | LGNUM | MLGN | CHAR | 3 | 0 |
| `LGTYP` | Storage Type | LGTYP | T301 | CHAR | 3 | 0 |
| `LVORM` | Deletion flag for all material data of a storage type | LVOLT | — | CHAR | 1 | 0 |
| `LGPLA` | Storage Bin | LGPLA | LAGP | CHAR | 10 | 0 |
| `LPMAX` | Maximum storage bin quantity | MLGT_LPMAX | — | QUAN | 13 | 3 |
| `LPMIN` | Minimum storage bin quantity | MLGT_LPMIN | — | QUAN | 13 | 3 |
| `MAMNG` | Control quantity | MLGT_MAMNG | — | QUAN | 13 | 3 |
| `NSMNG` | Replenishment quantity | MLGT_NSMNG | — | QUAN | 13 | 3 |
| `KOBER` | Picking Area | KOBER | T30A | CHAR | 3 | 0 |
| `RDMNG` | Rounding qty | MLGT_RDMNG | — | QUAN | 13 | 3 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `LAGP` | `LGPLA` |
| `MARA` | `MATNR` |
| `MLGN` | `LGNUM` |
| `T000` | `MANDT` |
| `T301` | `LGTYP` |
| `T30A` | `KOBER` |
