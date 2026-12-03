# STKO — SAP ECC 表结构

- **字段总数**: 34
- **所属模块**: ECC pp
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `STLTY` | BOM category | STLTY | — | CHAR | 1 | 0 |
| `STLNR` | Bill of material | STNUM | — | CHAR | 8 | 0 |
| `STLAL` | Alternative BOM | STALT | — | CHAR | 2 | 0 |
| `STKOZ` | Internal counter | CIM_COUNT | — | NUMC | 8 | 0 |
| `DATUV` | Valid-From Date | DATUV | — | DATS | 8 | 0 |
| `TECHV` | Technical status from | TECHV | — | CHAR | 12 | 0 |
| `AENNR` | Change Number | AENNR | AENR | CHAR | 12 | 0 |
| `LKENZ` | Deletion Indicator | LKENZ | — | CHAR | 1 | 0 |
| `LOEKZ` | Deletion flag for BOMs | LOKNZ | — | CHAR | 1 | 0 |
| `VGKZL` | Previous header counter | VGKZL | — | NUMC | 8 | 0 |
| `ANDAT` | Date record created on | ANDAT | — | DATS | 8 | 0 |
| `ANNAM` | User who created record | ANNAM | — | CHAR | 12 | 0 |
| `AEDAT` | Changed On | AEDAT | — | DATS | 8 | 0 |
| `AENAM` | Name of Person Who Changed Object | AENAM | — | CHAR | 12 | 0 |
| `BMEIN` | Base unit of measure for BOM | BASME | T006 | UNIT | 3 | 0 |
| `BMENG` | Base quantity | BASMN | — | QUAN | 13 | 3 |
| `CADKZ` | CAD Indicator | CADKZ | — | CHAR | 1 | 0 |
| `LABOR` | Laboratory/design office | LABOR | T024L | CHAR | 3 | 0 |
| `LTXSP` | Long Text Language, for Creation of a Change Document | LTXSP_CP | T002 | LANG | 1 | 0 |
| `STKTX` | Alternative BOM Text | STKTX | — | CHAR | 40 | 0 |
| `STLST` | BOM status | STLST | T415S | NUMC | 2 | 0 |
| `WRKAN` | Plant where BOM or alternative/variant created | WRKAN | T001W | CHAR | 4 | 0 |
| `DVDAT` | Date of last date shift | DVDAT | — | DATS | 8 | 0 |
| `DVNAM` | Name of the user who carried out the date shift | DVNAM | — | CHAR | 12 | 0 |
| `AEHLP` | Date Shift Hierarchy Indicator | CC_AEHLP | — | NUMC | 2 | 0 |
| `ALEKZ` | ALE indicator | CS_ALEKZ | — | CHAR | 1 | 0 |
| `GUIDX` | Global identification of a BOM header change status | CS_GUIDB | — | RAW | 16 | 0 |
| `YY_OWNING_SYSTEM` | Owning System | Y_OWNING_SYSTEM | — | NUMC | 2 | 0 |
| `YY_MAINTAINED_BY` | Maintained By | Y_MAINTAINED_BY | — | CHAR | 12 | 0 |
| `YY_MBOMBYTECH` | Technology R&D Approver | Y_MBOMBYTECH | — | CHAR | 12 | 0 |
| `YY_MBOMBYPE` | Production Engineering | Y_MBOMBYPE | — | CHAR | 12 | 0 |
| `YY_PDMLINKID_H` | PDMLink Header ID | Y_PDMLINKID_H | — | CHAR | 36 | 0 |
| `YY_COMMONID` | BOMCommonID | Y_COMMONID | — | CHAR | 36 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `AENR` | `AENNR` |
| `T000` | `MANDT` |
| `T001W` | `WRKAN` |
| `T002` | `LTXSP` |
| `T006` | `BMEIN` |
| `T024L` | `LABOR` |
| `T415S` | `STLST` |
