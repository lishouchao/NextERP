# MDLV — SAP ECC 表结构

- **字段总数**: 7
- **所属模块**: ECC mm
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `BERID` | MRP Area | BERID | — | CHAR | 10 | 0 |
| `BERTY` | Type of MRP area | BERTY | — | NUMC | 2 | 0 |
| `BERTX` | MRP area text | BERTX | — | CHAR | 40 | 0 |
| `WERZG` | Plant | WERKS_D | T001W | CHAR | 4 | 0 |
| `ORTZG` | Receiving storage location | ORTZG | T001L | CHAR | 4 | 0 |
| `SPE_BNTYP` | Business Types of MRP Area | /SPE/BNTYP | — | CHAR | 1 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T001L` | `ORTZG` |
| `T001W` | `WERZG` |
