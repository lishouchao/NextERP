# T5C3D — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T5C3D.

- **字段总数**: 23
- **主键字段**: 4
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `INTBT` | Internal plant selection code UVG/SUVA | CHAR | 1 |
| 3 | `MOUVG` | HR-CH: Grouping of payroll units for UVG | NUMC | 2 |
| 4 | `ENDDA` | End Date | DATS | 8 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `INTBT` | Internal plant selection code UVG/SUVA | CHAR | 1 | 0 | — | P02_INTBT |
| 🔑 | `MOUVG` | HR-CH: Grouping of payroll units for UVG | NUMC | 2 | 0 | — | P02_MOUVG |
| 🔑 | `ENDDA` | End Date | DATS | 8 | 0 | — | ENDDA |
|  | `BEGDA` | Start Date | DATS | 8 | 0 | — | BEGDA |
|  | `UVGBTRTL` | HR-CH: Personnel subarea UVG/SUVA | CHAR | 1 | 0 | — | P02_UVGBT |
|  | `N_A_AG_M` | HR-CH: NIA insurance charge ER per thousand | DEC | 6 | 3 | — | P02_UVGNBA |
|  | `N_A_AG_F` | HR-CH: NIA insurance charge ER per thousand | DEC | 6 | 3 | — | P02_UVGNBA |
|  | `N_A_AN_M` | HR-CH: NIA insurance charge employee per thousand | DEC | 6 | 3 | — | P02_UVGNBN |
|  | `N_A_AN_F` | HR-CH: NIA insurance charge employee per thousand | DEC | 6 | 3 | — | P02_UVGNBN |
|  | `N_O_AG_M` | HR-CH: NIA insurance charge ER per thousand | DEC | 6 | 3 | — | P02_UVGNBA |
|  | `N_O_AG_F` | HR-CH: NIA insurance charge ER per thousand | DEC | 6 | 3 | — | P02_UVGNBA |
|  | `B_M` | HR-CH: IA insurance charge per thousand | DEC | 6 | 3 | — | P02_UVGBU |
|  | `B_F` | HR-CH: IA insurance charge per thousand | DEC | 6 | 3 | — | P02_UVGBU |
|  | `Z_A_AG_M` | HR-CH: NIA additional charge ER per thousand | DEC | 6 | 3 | — | P02_UVGNZA |
|  | `Z_A_AG_F` | HR-CH: NIA additional charge ER per thousand | DEC | 6 | 3 | — | P02_UVGNZA |
|  | `Z_A_AN_M` | HR-CH: NIA additional employee amount per thousand | DEC | 6 | 3 | — | P02_UVGNZN |
|  | `Z_A_AN_F` | HR-CH: NIA additional employee amount per thousand | DEC | 6 | 3 | — | P02_UVGNZN |
|  | `Z_O_AG_M` | HR-CH: NIA additional charge ER per thousand | DEC | 6 | 3 | — | P02_UVGNZA |
|  | `Z_O_AG_F` | HR-CH: NIA additional charge ER per thousand | DEC | 6 | 3 | — | P02_UVGNZA |
|  | `Z_N_AN_M` | HR-CH: NIA additional employee amount per thousand | DEC | 6 | 3 | — | P02_UVGNZN |
|  | `Z_N_AN_F` | HR-CH: NIA additional employee amount per thousand | DEC | 6 | 3 | — | P02_UVGNZN |
|  | `INTBT_NUM` | Numeric Representation of Personnel Subarea in PY Account | NUMC | 1 | 0 | — | P02_INTBT_NUM |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
