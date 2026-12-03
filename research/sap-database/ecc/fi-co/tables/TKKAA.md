# TKKAA — SAP ECC 表结构

- **字段总数**: 11
- **所属模块**: ECC fi-co
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `ABGSL` | Results Analysis Key | ABGR_SCHL | — | CHAR | 6 | 0 |
| `SLERG` | Results Analysis Key for Results Analysis | SL_ERG_KZ | — | CHAR | 1 | 0 |
| `SLAIB` | Results Analysis Key for Asset Under Construction | SL_AIB_KZ | — | CHAR | 1 | 0 |
| `SLWIPI` | Results Analysis Key for WIP at Actual Costs | SL_WIPI_KZ | — | CHAR | 1 | 0 |
| `SLWIPP` | Results Analysis Key for WIP at Plan Costs/Reporting Points | SL_WIPP_KZ | — | CHAR | 1 | 0 |
| `RFLG1` | Reserved for SAP Development | RESERV_FLG | — | CHAR | 1 | 0 |
| `RFLG2` | Reserved for SAP Development | RESERV_FLG | — | CHAR | 1 | 0 |
| `RFLG3` | Reserved for SAP Development | RESERV_FLG | — | CHAR | 1 | 0 |
| `RFLG4` | Reserved for SAP Development | RESERV_FLG | — | CHAR | 1 | 0 |
| `RFLG5` | Reserved for SAP Development | RESERV_FLG | — | CHAR | 1 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
