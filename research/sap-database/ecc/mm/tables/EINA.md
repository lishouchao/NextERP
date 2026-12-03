# EINA — SAP ECC 表结构

- **字段总数**: 38
- **所属模块**: ECC mm
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `INFNR` | Number of Purchasing Info Record | INFNR | — | CHAR | 10 | 0 |
| `MATNR` | Material Number | MATNR | MARA | CHAR | 18 | 0 |
| `MATKL` | Material Group | MATKL | T023 | CHAR | 9 | 0 |
| `LIFNR` | Vendor Account Number | ELIFN | LFA1 | CHAR | 10 | 0 |
| `LOEKZ` | Purchasing info: General data flagged for deletion | ILOEA | — | CHAR | 1 | 0 |
| `ERDAT` | Date on Which Record Was Created | ERDAT | — | DATS | 8 | 0 |
| `ERNAM` | Name of Person who Created the Object | ERNAM | — | CHAR | 12 | 0 |
| `TXZ01` | Short Text for Purchasing Info Record | EINATX | — | CHAR | 40 | 0 |
| `SORTL` | Sort Term for Non-Stock Info Records | SORTI | — | CHAR | 10 | 0 |
| `MEINS` | Purchase Order Unit of Measure | BSTME | T006 | UNIT | 3 | 0 |
| `UMREZ` | Numerator for Conversion of Order Unit to Base Unit | UMBSZ | — | DEC | 5 | 0 |
| `UMREN` | Denominator for Conversion of Order Unit to Base Unit | UMBSN | — | DEC | 5 | 0 |
| `IDNLF` | Material Number Used by Vendor | IDNLF | — | CHAR | 35 | 0 |
| `VERKF` | Salesperson Responsible in the Event of Queries | VERKF | — | CHAR | 30 | 0 |
| `TELF1` | Vendor's Telephone Number | TELF0 | — | CHAR | 16 | 0 |
| `MAHN1` | Number of Days for First Reminder/Expediter | MAHN1 | — | DEC | 3 | 0 |
| `MAHN2` | Number of Days for Second Reminder/Expediter | MAHN2 | — | DEC | 3 | 0 |
| `MAHN3` | Number of Days for Third Reminder/Expediter | MAHN3 | — | DEC | 3 | 0 |
| `URZNR` | Certificate Number | URZNR | — | CHAR | 10 | 0 |
| `URZDT` | Certificate of Origin Valid Until | URZDT | — | DATS | 8 | 0 |
| `URZLA` | Country of Issue of Certificate of Origin | ULAND | T005 | CHAR | 3 | 0 |
| `URZTP` | Certificate Category | URZTP | T069 | CHAR | 1 | 0 |
| `URZZT` | Number | URZZT | — | CHAR | 16 | 0 |
| `LMEIN` | Base Unit of Measure | MEINS | T006 | UNIT | 3 | 0 |
| `REGIO` | Region (State, Province, County) | REGIO | T005S | CHAR | 3 | 0 |
| `VABME` | Variable Purchase Order Unit Active | VABME | — | CHAR | 1 | 0 |
| `LTSNR` | Vendor Subrange | LTSNR | WYT1 | CHAR | 6 | 0 |
| `LTSSF` | Sort Sequence Number | LTSSF | — | NUMC | 5 | 0 |
| `WGLIF` | Vendor Material Group | WGLIF | — | CHAR | 18 | 0 |
| `RUECK` | Return Agreement | W_RUECKNV | TWRV | CHAR | 2 | 0 |
| `LIFAB` | Available (Deliverable) From | LIFAB | — | DATS | 8 | 0 |
| `LIFBI` | Available (Deliverable) Until | LIFBI | — | DATS | 8 | 0 |
| `KOLIF` | Prior Vendor | KOLIF | LFA1 | CHAR | 10 | 0 |
| `ANZPU` | Number of Points | ANZPU | — | QUAN | 13 | 3 |
| `PUNEI` | Points unit | PUNEI | T006 | UNIT | 3 | 0 |
| `RELIF` | Regular Vendor | RELIF | — | CHAR | 1 | 0 |
| `MFRNR` | Manufacturer | MFRNR1 | — | CHAR | 10 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T006` | `MEINS`, `LMEIN`, `PUNEI` |
| `LFA1` | `LIFNR`, `KOLIF` |
| `MARA` | `MATNR` |
| `T000` | `MANDT` |
| `T005` | `URZLA` |
| `T005S` | `REGIO` |
| `T023` | `MATKL` |
| `T069` | `URZTP` |
| `TWRV` | `RUECK` |
| `WYT1` | `LTSNR` |
