# QDDR — SAP ECC 表结构

- **字段总数**: 12
- **所属模块**: ECC qm
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `DYNREGEL` | Dynamic Modification Rule | QDYNREGEL | — | CHAR | 3 | 0 |
| `KZDYNAUT` | Immediate Dynamic Modification at Inspection Lot Creation | QKZDYNAUT | — | CHAR | 1 | 0 |
| `KZDYNKGR` | Dynamic Modification by Statistic | QKZDYNKGR | — | CHAR | 1 | 0 |
| `PRSTUFEANF` | Initial Inspection Stage | QPRSTUFEAN | QDPS | NUMC | 4 | 0 |
| `RESETTIMEQL` | Reset Time Period for Quality Level in Days | QRESTIMEQL | — | NUMC | 4 | 0 |
| `KZNVWDR` | Dynamic Modification Rule Cannot Be Used | QKZNVWDR | — | CHAR | 1 | 0 |
| `KZVWDRPL` | Dynamic Modification Rule Is Used in Task List | QKZVWDRPL | — | CHAR | 1 | 0 |
| `ERSTELLER` | Name of User Who Created the Data Record | QERSTELLER | — | CHAR | 12 | 0 |
| `AENDERER` | Name of User who Most Recently Changed the Data Record | QAENDERER | — | CHAR | 12 | 0 |
| `ERSTELLDAT` | Date on Which the Data Record Was Created | QDATUMERST | — | DATS | 8 | 0 |
| `AENDERDAT` | Date on Which Data Record Was Changed | QDATUMAEND | — | DATS | 8 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `QDPS` | `PRSTUFEANF` |
| `T000` | `MANDT` |
