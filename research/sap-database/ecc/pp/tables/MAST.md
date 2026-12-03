# MAST — SAP ECC 表结构

- **字段总数**: 13
- **所属模块**: ECC pp
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `MATNR` | Material Number | MATNR | MARA | CHAR | 18 | 0 |
| `WERKS` | Plant | WERKS_D | T001W | CHAR | 4 | 0 |
| `STLAN` | BOM Usage | STLAN | T416 | CHAR | 1 | 0 |
| `STLNR` | Bill of material | STNUM | — | CHAR | 8 | 0 |
| `STLAL` | Alternative BOM | STALT | — | CHAR | 2 | 0 |
| `LOSVN` | From Lot Size | LOSVN | — | QUAN | 13 | 3 |
| `LOSBS` | To Lot Size | LOSBS | — | QUAN | 13 | 3 |
| `ANDAT` | Date record created on | ANDAT | — | DATS | 8 | 0 |
| `ANNAM` | User who created record | ANNAM | — | CHAR | 12 | 0 |
| `AEDAT` | Changed On | AEDAT | — | DATS | 8 | 0 |
| `AENAM` | Name of Person Who Changed Object | AENAM | — | CHAR | 12 | 0 |
| `CSLTY` | Indicator: configured material (material variant) | CSLTY | — | CHAR | 1 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `MARA` | `MATNR` |
| `T000` | `MANDT` |
| `T001W` | `WERKS` |
| `T416` | `STLAN` |
