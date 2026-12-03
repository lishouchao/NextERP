# ANLB — SAP ECC 表结构

- **字段总数**: 49
- **所属模块**: ECC fi-co
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | — | CLNT | 3 | 0 |
| `BUKRS` | Company Code | BUKRS | T001 | CHAR | 4 | 0 |
| `ANLN1` | Main Asset Number | ANLN1 | ANLH | CHAR | 12 | 0 |
| `ANLN2` | Asset Subnumber | ANLN2 | ANLA | CHAR | 4 | 0 |
| `AFABE` | Real depreciation area | AFABE_D | T093 | NUMC | 2 | 0 |
| `BDATU` | Date validity ends | BDATU | — | DATS | 8 | 0 |
| `ADATU` | Date for beginning of validity | ADATU | — | DATS | 8 | 0 |
| `ERNAM` | Name of Person who Created the Object | ERNAM | — | CHAR | 12 | 0 |
| `ERDAT` | Date on Which Record Was Created | ERDAT | — | DATS | 8 | 0 |
| `AENAM` | Name of Person Who Changed Object | AENAM | — | CHAR | 12 | 0 |
| `AEDAT` | Changed on | AEDAT_ANLA | — | DATS | 8 | 0 |
| `XLOEV` | Indicator: Account marked for deletion? | XLOEV | — | CHAR | 1 | 0 |
| `XSPEB` | Indicator: Is Account Blocked for Posting? | XSPEB | — | CHAR | 1 | 0 |
| `FELEI` | Screen layout for Asset Accounting | FELEI | T082A | CHAR | 4 | 0 |
| `XNEGA` | Indicator: Negative values allowed | XNEGA | — | CHAR | 1 | 0 |
| `XGWGK` | Low-value asset amount and quantity check | XGWGK | — | NUMC | 1 | 0 |
| `XUNTA` | Indicator: Depreciate main asset number totally | XUNTA | — | CHAR | 1 | 0 |
| `AFABG` | Depreciation calculation start date | AFABG | — | DATS | 8 | 0 |
| `ZINBG` | Start date for interest calculation | DZINBG | — | DATS | 8 | 0 |
| `SAFBG` | Start date for special depreciation | SAFBG | — | DATS | 8 | 0 |
| `INVSL` | Investment support key | INVSL | T085 | CHAR | 2 | 0 |
| `AFASL` | Depreciation key | AFASL | T090NA | CHAR | 4 | 0 |
| `NDJAR` | Planned useful life in years | NDJAR | — | NUMC | 3 | 0 |
| `NDPER` | Planned useful life in periods | NDPER | — | NUMC | 3 | 0 |
| `NAPRZ` | Ordinary depreciation percentage rate | NAPRZ | — | DEC | 7 | 4 |
| `SAPRZ` | Special depreciation percentage rate | SAPRZ | — | DEC | 7 | 4 |
| `WBIND` | Index series for replacement values | WBIND | T094A | CHAR | 5 | 0 |
| `ALIND` | Index series for replacement values by age | ALIND | T094A | CHAR | 5 | 0 |
| `APROP` | Variable depreciation portion | APROP | — | DEC | 7 | 4 |
| `UMJAR` | Depreciation key for the changeover year | UMJAR | — | NUMC | 4 | 0 |
| `NDURJ` | Original useful life in years | NDURJ | — | NUMC | 3 | 0 |
| `NDURP` | Original useful life in periods | NDURP | — | NUMC | 3 | 0 |
| `SCHRW` | Asset scrap value | SCHRW | — | CURR | 13 | 2 |
| `LGJAN` | Last fiscal year for the annual values in Asset Acct. | LGJAN | — | NUMC | 4 | 0 |
| `PERFY` | Period scaling in depreciation start year | PERFY | — | NUMC | 3 | 0 |
| `ANUPD` | Indicator: Type of change to table | ANUPD | — | CHAR | 1 | 0 |
| `AUFWTG` | Revaluation | AUFWTG | — | NUMC | 2 | 0 |
| `XAFBE` | Indicator: Depreciation area is deactivated | XAFBE | — | CHAR | 1 | 0 |
| `ANLGR` | Group asset | ANLGR | ANLH | CHAR | 12 | 0 |
| `ANLGR2` | Subnumber of group asset | ANLGR2 | ANLA | CHAR | 4 | 0 |
| `VYEAR` | Acquisition year of the asset (manually changeable) | VYEAR | — | NUMC | 4 | 0 |
| `VMNTH` | Asset Accounting: Acquis. month (in depreciation area) | VMNTH | — | NUMC | 3 | 0 |
| `INBDA` | Asset Accounting: Date of operating readiness | INBDA | — | DATS | 8 | 0 |
| `ABGDAT_B` | Value date of last retirement for the depreciation area | ABGDAT_B | — | DATS | 8 | 0 |
| `J_1AARVKEY` | Revaluation Key | J_1AARVKEY | J_1AAA2 | CHAR | 4 | 0 |
| `J_1AALTDAT` | Last Revaluation Date | J_1AALTDAT | — | DATS | 8 | 0 |
| `J_1AALTIDX` | Last Index Used | J_1AALTIDX | — | CHAR | 5 | 0 |
| `SCHRW_PROZ` | Scrap Value as Percentage of APC | SCHRW_PROZ | — | DEC | 14 | 11 |
| `UMPER` | Changeover Period of Depreciation Key | UMPER | — | NUMC | 3 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `ANLA` | `ANLN2`, `ANLGR2` |
| `ANLH` | `ANLN1`, `ANLGR` |
| `T094A` | `WBIND`, `ALIND` |
| `J_1AAA2` | `J_1AARVKEY` |
| `T001` | `BUKRS` |
| `T082A` | `FELEI` |
| `T085` | `INVSL` |
| `T090NA` | `AFASL` |
| `T093` | `AFABE` |
