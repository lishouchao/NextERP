# MCH1 — SAP ECC 表结构

- **字段总数**: 25
- **所属模块**: ECC mm
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `MATNR` | Material Number | MATNR | MARA | CHAR | 18 | 0 |
| `CHARG` | Batch Number | CHARG_D | — | CHAR | 10 | 0 |
| `LVORM` | Deletion Flag for All Data in a Batch | LVOC1 | — | CHAR | 1 | 0 |
| `ERSDA` | Created On | ERSDA | — | DATS | 8 | 0 |
| `ERNAM` | Name of Person who Created the Object | ERNAM | — | CHAR | 12 | 0 |
| `AENAM` | Name of Person Who Changed Object | AENAM | — | CHAR | 12 | 0 |
| `LAEDA` | Date of Last Change | LAEDA | — | DATS | 8 | 0 |
| `VERAB` | Availability date | VERAB | — | DATS | 8 | 0 |
| `VFDAT` | Shelf Life Expiration or Best-Before Date | VFDAT | — | DATS | 8 | 0 |
| `ZUSCH` | Batch status key | DZUSCH | — | CHAR | 1 | 0 |
| `ZUSTD` | Batch in Restricted-Use Stock | DZUSTD | — | CHAR | 1 | 0 |
| `ZAEDT` | Date of last status change | DZAEDT | — | DATS | 8 | 0 |
| `LIFNR` | Vendor Account Number | ELIFN | LFA1 | CHAR | 10 | 0 |
| `LICHA` | Vendor Batch Number | LICHN | — | CHAR | 15 | 0 |
| `VLCHA` | Original batch number (deactivated) | VLCHN | — | CHAR | 10 | 0 |
| `VLWRK` | Original plant (deactivated) | VLWRK | MARC | CHAR | 4 | 0 |
| `VLMAT` | Original material (deactivated) | VLMAT | MARA | CHAR | 18 | 0 |
| `CHAME` | Unit of issue for batch (deactivated) | CHAME | — | UNIT | 3 | 0 |
| `LWEDT` | Date of last goods receipt | LWEDT | — | DATS | 8 | 0 |
| `FVDT1` | Date for unrestricted use | FVDAT | — | DATS | 8 | 0 |
| `FVDT2` | Date for unrestricted use | FVDAT | — | DATS | 8 | 0 |
| `FVDT3` | Date for unrestricted use | FVDAT | — | DATS | 8 | 0 |
| `FVDT4` | Date for unrestricted use | FVDAT | — | DATS | 8 | 0 |
| `FVDT5` | Date for unrestricted use | FVDAT | — | DATS | 8 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `MARA` | `MATNR`, `VLMAT` |
| `LFA1` | `LIFNR` |
| `MARC` | `VLWRK` |
| `T000` | `MANDT` |
