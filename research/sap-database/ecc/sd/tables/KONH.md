# KONH — SAP ECC 表结构

- **字段总数**: 17
- **所属模块**: ECC sd
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `KNUMH` | Condition record number | KNUMH | — | CHAR | 10 | 0 |
| `ERNAM` | Name of Person who Created the Object | ERNAM | — | CHAR | 12 | 0 |
| `ERDAT` | Date on Which Record Was Created | ERDAT | — | DATS | 8 | 0 |
| `KVEWE` | Usage of the condition table | KVEWE | T681V | CHAR | 1 | 0 |
| `KOTABNR` | Condition table | KOTABNR | T681 | NUMC | 3 | 0 |
| `KAPPL` | Application | KAPPL | T681A | CHAR | 2 | 0 |
| `KSCHL` | Condition type | KSCHA | T685 | CHAR | 4 | 0 |
| `VAKEY` | Variable key 100 bytes | VAKEY | — | CHAR | 100 | 0 |
| `DATAB` | Valid-From Date | DATAB | — | DATS | 8 | 0 |
| `DATBI` | Valid To Date | DATBI | — | DATS | 8 | 0 |
| `KOSRT` | Search term for conditions | KOSRT | — | CHAR | 10 | 0 |
| `KZUST` | Responsibility in SD for condition/material | KZUST | T686C | CHAR | 3 | 0 |
| `KNUMA_PI` | Promotion | KNUMA_PI | KONA | CHAR | 10 | 0 |
| `KNUMA_AG` | Sales deal | KNUMA_AG | KONA | CHAR | 10 | 0 |
| `KNUMA_SQ` | Sales quote | KNUMA_SQ | KONA | CHAR | 10 | 0 |
| `KNUMA_SD` | Standard agreement | KNUMA_SD | KONA | CHAR | 10 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `KONA` | `KNUMA_PI`, `KNUMA_AG`, `KNUMA_SQ`, `KNUMA_SD` |
| `T000` | `MANDT` |
| `T681` | `KOTABNR` |
| `T681A` | `KAPPL` |
| `T681V` | `KVEWE` |
| `T685` | `KSCHL` |
| `T686C` | `KZUST` |
