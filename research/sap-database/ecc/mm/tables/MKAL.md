# MKAL — SAP ECC 表结构

- **字段总数**: 42
- **所属模块**: ECC mm
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `MATNR` | Material Number | MATNR | MARA | CHAR | 18 | 0 |
| `WERKS` | Plant | WERKS_D | T001W | CHAR | 4 | 0 |
| `VERID` | Production Version | VERID | — | CHAR | 4 | 0 |
| `BDATU` | Run-time end: production version | BDATM | — | DATS | 8 | 0 |
| `ADATU` | Valid-from date of production version | ADATM | — | DATS | 8 | 0 |
| `STLAL` | Alternative BOM | STALT | — | CHAR | 2 | 0 |
| `STLAN` | BOM Usage | STLAN | T416 | CHAR | 1 | 0 |
| `PLNTY` | Task List Type | PLNTY | TCA01 | CHAR | 1 | 0 |
| `PLNNR` | Key for Task List Group | PLNNR | — | CHAR | 8 | 0 |
| `ALNAL` | Group Counter | PLNAL | — | CHAR | 2 | 0 |
| `BESKZ` | Procurement Type | BESKZ | — | CHAR | 1 | 0 |
| `SOBSL` | Special procurement type | SOBSL | T460A | CHAR | 2 | 0 |
| `LOSGR` | Lot Size for Product Costing | CK_LOSGR | — | QUAN | 13 | 3 |
| `MDV01` | Production line for repetitive manufacturing | SA_LINE1 | — | CHAR | 8 | 0 |
| `MDV02` | Planning identification | MDV | T437P | CHAR | 8 | 0 |
| `TEXT1` | Short text on the production version | VERS_TEXT | — | CHAR | 40 | 0 |
| `EWAHR` | Usage Probability with Version Control | CK_EWAHR | — | DEC | 3 | 0 |
| `VERTO` | Distribution key for quantity produced | SA_VERTO | T437V | CHAR | 4 | 0 |
| `SERKZ` | Repetitive manufacturing allowed for version | SA_VERSI | — | CHAR | 1 | 0 |
| `BSTMI` | Lower value of the lot-size interval | SA_LOSVN | — | QUAN | 13 | 3 |
| `BSTMA` | Upper value of the lot-size interval | SA_LOSBS | — | QUAN | 13 | 3 |
| `RGEKZ` | Indicator: backflush for RS header | SA_RGEKZ | — | CHAR | 1 | 0 |
| `ALORT` | Receiving storage location for repetitive manufacturing | ALORT | T001L | CHAR | 4 | 0 |
| `PLTYG` | Task List Type | PLNTY | TCA01 | CHAR | 1 | 0 |
| `PLNNG` | Key for Task List Group | PLNNR | — | CHAR | 8 | 0 |
| `ALNAG` | Group Counter | PLNAL | — | CHAR | 2 | 0 |
| `PLTYM` | Task List Type | PLNTY | TCA01 | CHAR | 1 | 0 |
| `PLNNM` | Key for Task List Group | PLNNR | — | CHAR | 8 | 0 |
| `ALNAM` | Group Counter | PLNAL | — | CHAR | 2 | 0 |
| `CSPLT` | Apportionment Structure | CSPLIT | MAKV | CHAR | 4 | 0 |
| `MATKO` | Other material for which BOM and task list are maintained | MKAL_MATKO | MARA | CHAR | 18 | 0 |
| `ELPRO` | Proposed issue storage location for components | SA_ELPRO | T001L | CHAR | 4 | 0 |
| `PRVBE` | Default supply area for components | SA_PRVBE | — | CHAR | 10 | 0 |
| `PRFG_F` | Check status of production version | PRFG_F | — | CHAR | 1 | 0 |
| `PRDAT` | Date of last check of production version | MKPRDAT | — | DATS | 8 | 0 |
| `MKSP` | Production version is locked | MKSP | — | CHAR | 1 | 0 |
| `PRFG_R` | Rate-based planning - Check status of production version | PRFG_R | — | CHAR | 1 | 0 |
| `PRFG_G` | Preliminary planning - Check status of production version | PRFG_G | — | CHAR | 1 | 0 |
| `PRFG_S` | BOM - check status of production version | PRFG_S | — | CHAR | 1 | 0 |
| `UCMAT` | Reference Material for Original Batches | VBOB_OB_RFMAT | — | CHAR | 18 | 0 |
| `PPEGUID` | Internal Identification for PVS Objects | PVS_GUID | — | RAW | 16 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `TCA01` | `PLNTY`, `PLTYG`, `PLTYM` |
| `MARA` | `MATNR`, `MATKO` |
| `T001L` | `ALORT`, `ELPRO` |
| `MAKV` | `CSPLT` |
| `T000` | `MANDT` |
| `T001W` | `WERKS` |
| `T416` | `STLAN` |
| `T437P` | `MDV02` |
| `T437V` | `VERTO` |
| `T460A` | `SOBSL` |
