# T5C3D — SAP ECC 表结构

- **字段总数**: 23
- **所属模块**: ECC hr
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `INTBT` | Internal plant selection code UVG/SUVA | P02_INTBT | — | CHAR | 1 | 0 |
| `MOUVG` | HR-CH: Grouping of payroll units for UVG | P02_MOUVG | — | NUMC | 2 | 0 |
| `ENDDA` | End Date | ENDDA | — | DATS | 8 | 0 |
| `BEGDA` | Start Date | BEGDA | — | DATS | 8 | 0 |
| `UVGBTRTL` | HR-CH: Personnel subarea UVG/SUVA | P02_UVGBT | — | CHAR | 1 | 0 |
| `N_A_AG_M` | HR-CH: NIA insurance charge ER per thousand | P02_UVGNBA | — | DEC | 6 | 3 |
| `N_A_AG_F` | HR-CH: NIA insurance charge ER per thousand | P02_UVGNBA | — | DEC | 6 | 3 |
| `N_A_AN_M` | HR-CH: NIA insurance charge employee per thousand | P02_UVGNBN | — | DEC | 6 | 3 |
| `N_A_AN_F` | HR-CH: NIA insurance charge employee per thousand | P02_UVGNBN | — | DEC | 6 | 3 |
| `N_O_AG_M` | HR-CH: NIA insurance charge ER per thousand | P02_UVGNBA | — | DEC | 6 | 3 |
| `N_O_AG_F` | HR-CH: NIA insurance charge ER per thousand | P02_UVGNBA | — | DEC | 6 | 3 |
| `B_M` | HR-CH: IA insurance charge per thousand | P02_UVGBU | — | DEC | 6 | 3 |
| `B_F` | HR-CH: IA insurance charge per thousand | P02_UVGBU | — | DEC | 6 | 3 |
| `Z_A_AG_M` | HR-CH: NIA additional charge ER per thousand | P02_UVGNZA | — | DEC | 6 | 3 |
| `Z_A_AG_F` | HR-CH: NIA additional charge ER per thousand | P02_UVGNZA | — | DEC | 6 | 3 |
| `Z_A_AN_M` | HR-CH: NIA additional employee amount per thousand | P02_UVGNZN | — | DEC | 6 | 3 |
| `Z_A_AN_F` | HR-CH: NIA additional employee amount per thousand | P02_UVGNZN | — | DEC | 6 | 3 |
| `Z_O_AG_M` | HR-CH: NIA additional charge ER per thousand | P02_UVGNZA | — | DEC | 6 | 3 |
| `Z_O_AG_F` | HR-CH: NIA additional charge ER per thousand | P02_UVGNZA | — | DEC | 6 | 3 |
| `Z_N_AN_M` | HR-CH: NIA additional employee amount per thousand | P02_UVGNZN | — | DEC | 6 | 3 |
| `Z_N_AN_F` | HR-CH: NIA additional employee amount per thousand | P02_UVGNZN | — | DEC | 6 | 3 |
| `INTBT_NUM` | Numeric Representation of Personnel Subarea in PY Account | P02_INTBT_NUM | — | NUMC | 1 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
