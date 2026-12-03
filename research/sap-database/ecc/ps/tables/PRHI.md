# PRHI — SAP ECC 表结构

- **字段总数**: 6
- **所属模块**: ECC ps
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `POSNR` | WBS Element | PS_POSNR | PRPS | NUMC | 8 | 0 |
| `PSPHI` | Current number of the appropriate project | PS_PSPHI | PROJ | NUMC | 8 | 0 |
| `DOWN` | Number of the 1. subordinate WBS element | PS_PHIDO | PRPS | NUMC | 8 | 0 |
| `LEFT` | Number of the left adjacent position in WBS | PS_PHILE | PRPS | NUMC | 8 | 0 |
| `RIGHT` | Number of the right adjacent position in WBS | PS_PHIRI | PRPS | NUMC | 8 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `PRPS` | `POSNR`, `DOWN`, `LEFT`, `RIGHT` |
| `PROJ` | `PSPHI` |
| `T000` | `MANDT` |
