# T5D5Z — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T5D5Z.

- **字段总数**: 34
- **主键字段**: 2
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `ZVEID` | SPI ID (Obsolete with ZVMP) | CHAR | 2 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | * | MANDT |
| 🔑 | `ZVEID` | SPI ID (Obsolete with ZVMP) | CHAR | 2 | 0 | — | VZVID |
|  | `KTEXT` | Designation of Supplementary Pension Institute | CHAR | 25 | 0 | — | TXZVK |
|  | `MEKEY` | Notification Key | NUMC | 2 | 0 | T5D5D | VMEKY |
|  | `MGKEY` | Notification Reason Key | NUMC | 2 | 0 | T5D5E | VMGKY |
|  | `KOKEY` | Combination Key | NUMC | 2 | 0 | T5D5G | VKOKY |
|  | `CAKEY` | Payroll Key | NUMC | 2 | 0 | T5D5C | VCAKY |
|  | `STIDA` | Day and Month of Key Date for Notification of Differences | NUMC | 4 | 0 | — | STIDA |
|  | `TAGGE` | Indicator: Absences must be reported for exact days | CHAR | 1 | 0 | — | TAGGE |
|  | `ANZUB` | Indicator: Correction of Group Registrations Summarized | CHAR | 1 | 0 | — | ANZUB |
|  | `ANMEL` | Indicator: Registrations on Data Medium | CHAR | 1 | 0 | — | ANMEL |
|  | `ANBER` | Indicator: Correction of Registrations on Data Medium | CHAR | 1 | 0 | — | ANBER |
|  | `ANSTO` | Indicator: Reversal of Registrations on Data Medium | CHAR | 1 | 0 | — | ANSTO |
|  | `ABMEL` | Indicator: Deregistrations on Data Medium | CHAR | 1 | 0 | — | ABMEL |
|  | `ABBER` | Indicator: Correction of Deregistration on Data Medium | CHAR | 1 | 0 | — | ABBER |
|  | `ABSTO` | Indicator: Reversal of Deregistrations on Data Medium | CHAR | 1 | 0 | — | ABSTO |
|  | `JAMEL` | Indicator: Whether Annual Reports are on Data Medium | CHAR | 1 | 0 | — | JAMEL |
|  | `JABER` | Indic.: Correction of Annual Reports on Data Medium | CHAR | 1 | 0 | — | JABER |
|  | `JASTO` | Indicator: Reversal of Annual Reports on Data Medium | CHAR | 1 | 0 | — | JASTO |
|  | `ADRDV` | Layout rule for address type | CHAR | 8 | 0 | T536A | VARGA |
|  | `ZULNR` | Registration Number for VBL | CHAR | 4 | 0 | — | NRZLG |
|  | `DABNA` | File Name | CHAR | 4 | 0 | — | DABNA |
|  | `DASNA` | Name of File on the Data Carrier | CHAR | 6 | 0 | — | DASNA |
|  | `LFDNR` | Sequential File Number for Data Carrier Notifications | CHAR | 4 | 0 | — | DNRLF |
|  | `ADRZV` | Layout rule for address type | CHAR | 8 | 0 | T536A | VARGA |
|  | `PFZUW` | Supplementary Pension Liability for Special Payment | CHAR | 1 | 0 | — | HR_PFZUW |
|  | `PZVER` | Type of Check Digit Procedure | CHAR | 2 | 0 | — | PZVER |
|  | `VBLID` | Indicator: Supplementary Pension Institute | NUMC | 2 | 0 | — | VBLID |
|  | `FOPOS` | Output Format of Positive Amounts on Data Medium | CHAR | 9 | 0 | — | FOPOS |
|  | `FONEG` | Output Format of Negative Amounts on Data Medium | CHAR | 9 | 0 | — | FONEG |
|  | `SVVER` | Supplementary SI | CHAR | 8 | 0 | T5D1H | SVVER |
|  | `WOKNZ` | West/East Indicator | CHAR | 1 | 0 | — | WOKNZ |
|  | `UELID` | AKA Number of SPI (Forwarding Number) | CHAR | 3 | 0 | — | P01P_ZV_UELID |
|  | `AINSL` | Key for Investment Institution | CHAR | 8 | 0 | T5DRB | P01_AINSL |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T536A` | `ADRDV`, `ADRZV` |
| `T5D1H` | `SVVER` |
| `T5D5C` | `CAKEY` |
| `T5D5D` | `MEKEY` |
| `T5D5E` | `MGKEY` |
| `T5D5G` | `KOKEY` |
| `T5DRB` | `AINSL` |
