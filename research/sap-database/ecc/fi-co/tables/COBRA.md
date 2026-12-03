# COBRA — SAP ECC 表结构

- **字段总数**: 25
- **所属模块**: ECC fi-co
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `OBJNR` | Object number | J_OBJNR | ONR00 | CHAR | 22 | 0 |
| `ERNAM` | Entered by | BRGERNAM | — | CHAR | 12 | 0 |
| `ERDAT` | Created on | BRGERDAT | — | DATS | 8 | 0 |
| `AENAM` | Last changed by | BRGAENAM | — | CHAR | 12 | 0 |
| `AEDAT` | Changed on | BRGAEDAT | — | DATS | 8 | 0 |
| `KTEXT` | Description of settlement rule | BRGKTEXT | — | CHAR | 40 | 0 |
| `ABSCH` | Allocation Structure for Settlement/Assessment | BRGABSCH | TKB5A | CHAR | 2 | 0 |
| `KSTAR` | Settlement cost element for receiver | ABRKSTAR | CSKA | CHAR | 10 | 0 |
| `URSCH` | Source structure | URSCH | TSC0A | CHAR | 2 | 0 |
| `GMENG` | Total quantity | BRGGMENG | — | QUAN | 15 | 3 |
| `GEINH` | Unit of measure of total quantity | GEINH | T006 | UNIT | 3 | 0 |
| `ANALG` | Identifier for "proportional settlement" | ANALG | — | CHAR | 1 | 0 |
| `ERSAV` | Identifier for "incorrect update" | ERSAV | — | CHAR | 1 | 0 |
| `APROF` | Settlement profile | APROF | TKB1A | CHAR | 6 | 0 |
| `ABRNR` | Sequential settlement number | ABRNR | — | INT2 | 5 | 0 |
| `BZDAT` | Asset value date | BZDAT | — | DATS | 8 | 0 |
| `ERSCH` | PA transfer structure | ERSCH | TKB9A | CHAR | 2 | 0 |
| `LETJA` | Year last used | LETJA | — | NUMC | 4 | 0 |
| `LETPE` | Period of last use | LETPE | — | NUMC | 3 | 0 |
| `HIENR` | Hierarchy number for settlement | BRGHIENR | — | NUMC | 3 | 0 |
| `SORT` | Settlement rule sort field | SETTLESORT | — | CHAR | 22 | 0 |
| `TIMESTMP` | Time created (Greenwich Meantime) | RKE_HZSTMP | — | DEC | 16 | 0 |
| `LYOPR` | Final Year with Old Plan Settlement Method | LYOPR | — | NUMC | 4 | 0 |
| `SRSLIST` | Strategy sequences for automatic generation of SETC | SR_SLIST | TKB10SLA | CHAR | 6 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `CSKA` | `KSTAR` |
| `ONR00` | `OBJNR` |
| `T000` | `MANDT` |
| `T006` | `GEINH` |
| `TKB10SLA` | `SRSLIST` |
| `TKB1A` | `APROF` |
| `TKB5A` | `ABSCH` |
| `TKB9A` | `ERSCH` |
| `TSC0A` | `URSCH` |
