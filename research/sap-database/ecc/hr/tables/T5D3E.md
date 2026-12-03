# T5D3E — SAP ECC 表结构

- **字段总数**: 7
- **所属模块**: ECC hr
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `KURFN` | Reference Number for Reduced Hours/Seasonal Reduced Hours | KURFN | — | CHAR | 4 | 0 |
| `BEGDA` | Start Date | BEGDA | — | DATS | 8 | 0 |
| `ENDDA` | End Date | ENDDA | — | DATS | 8 | 0 |
| `KUGNR` | Approval Number for Reduced Hours/Seasonal Reduced Hours | KUGNR | — | CHAR | 15 | 0 |
| `BTRNR` | Company Number for Reduced Hours/Seasonal Reduced Hours | KUBNR | — | CHAR | 8 | 0 |
| `TRKUG` | Reference Number for Transfer RHC | P01_KUG_TRANSFER_KUG | — | CHAR | 1 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
