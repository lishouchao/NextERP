# PRPS — SAP ECC 表结构

- **字段总数**: 29
- **所属模块**: ECC ps
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `PSPNR` | WBS Element | PS_POSNR | — | NUMC | 8 | 0 |
| `POSID` | Work Breakdown Structure Element (WBS Element) | PS_POSID | — | CHAR | 24 | 0 |
| `POST1` | PS: Short description (1st text line) | PS_POST1 | — | CHAR | 40 | 0 |
| `OBJNR` | Object number | J_OBJNR | ONR00 | CHAR | 22 | 0 |
| `PSPHI` | Current number of the appropriate project | PS_PSPHI | PROJ | NUMC | 8 | 0 |
| `POSKI` | WBS element short identification | PS_POSKI | — | CHAR | 16 | 0 |
| `ERNAM` | Name of Person who Created the Object | ERNAM | — | CHAR | 12 | 0 |
| `ERDAT` | Date on Which Record Was Created | ERDAT | — | DATS | 8 | 0 |
| `AENAM` | Name of Person Who Changed Object | AENAM | — | CHAR | 12 | 0 |
| `AEDAT` | Date on which object was last changed | UPDAT | — | DATS | 8 | 0 |
| `VERNR` | Number of the responsible person (project manager) | PS_VERNR | TCJ04 | NUMC | 8 | 0 |
| `VERNA` | Name of responsible person (Project manager) | PS_VERNA | — | CHAR | 25 | 0 |
| `ASTNR` | Applicant number | PS_ASTNR | TCJ05 | NUMC | 8 | 0 |
| `ASTNA` | Applicant | PS_ASTNA | — | CHAR | 25 | 0 |
| `PBUKR` | Company code for WBS element | PS_PBUKR | T001 | CHAR | 4 | 0 |
| `PGSBR` | Business area for WBS element | PS_PGSBR | TGSB | CHAR | 4 | 0 |
| `PKOKR` | Controlling area for WBS element | PS_PKOKR | TKA01 | CHAR | 4 | 0 |
| `PRCTR` | Profit Center | PRCTR | CEPC | CHAR | 10 | 0 |
| `PRART` | Project type | PS_PRART | TCJ1 | CHAR | 2 | 0 |
| `STUFE` | Level in Project Hierarchy | PS_STUFE | — | INT1 | 3 | 0 |
| `PLAKZ` | Indicator: Planning element | PS_PLAKZ | — | CHAR | 1 | 0 |
| `BELKZ` | Indicator: Account assignment element | PS_BELKZ | — | CHAR | 1 | 0 |
| `FAKKZ` | Indicator: Billing element | PS_FAKKZ | — | CHAR | 1 | 0 |
| `NPFAZ` | Relationship of network activity to production order | PS_NPFAR | — | CHAR | 1 | 0 |
| `ZUORD` | Network assignment | PS_ZUORD | — | NUMC | 1 | 0 |
| `TRMEQ` | Indicator: WBS dates detailed by activity dates | PS_TRMEQ | — | CHAR | 1 | 0 |
| `KVEWE` | Usage of the condition table | KVEWE | T681V | CHAR | 1 | 0 |
| `KAPPL` | Application | KAPPL | T681A | CHAR | 2 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `CEPC` | `PRCTR` |
| `ONR00` | `OBJNR` |
| `PROJ` | `PSPHI` |
| `T000` | `MANDT` |
| `T001` | `PBUKR` |
| `T681A` | `KAPPL` |
| `T681V` | `KVEWE` |
| `TCJ04` | `VERNR` |
| `TCJ05` | `ASTNR` |
| `TCJ1` | `PRART` |
| `TGSB` | `PGSBR` |
| `TKA01` | `PKOKR` |
