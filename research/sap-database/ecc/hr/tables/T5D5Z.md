# T5D5Z — SAP ECC 表结构

- **字段总数**: 34
- **所属模块**: ECC hr
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | — | CLNT | 3 | 0 |
| `ZVEID` | SPI ID (Obsolete with ZVMP) | VZVID | — | CHAR | 2 | 0 |
| `KTEXT` | Designation of Supplementary Pension Institute | TXZVK | — | CHAR | 25 | 0 |
| `MEKEY` | Notification Key | VMEKY | T5D5D | NUMC | 2 | 0 |
| `MGKEY` | Notification Reason Key | VMGKY | T5D5E | NUMC | 2 | 0 |
| `KOKEY` | Combination Key | VKOKY | T5D5G | NUMC | 2 | 0 |
| `CAKEY` | Payroll Key | VCAKY | T5D5C | NUMC | 2 | 0 |
| `STIDA` | Day and Month of Key Date for Notification of Differences | STIDA | — | NUMC | 4 | 0 |
| `TAGGE` | Indicator: Absences must be reported for exact days | TAGGE | — | CHAR | 1 | 0 |
| `ANZUB` | Indicator: Correction of Group Registrations Summarized | ANZUB | — | CHAR | 1 | 0 |
| `ANMEL` | Indicator: Registrations on Data Medium | ANMEL | — | CHAR | 1 | 0 |
| `ANBER` | Indicator: Correction of Registrations on Data Medium | ANBER | — | CHAR | 1 | 0 |
| `ANSTO` | Indicator: Reversal of Registrations on Data Medium | ANSTO | — | CHAR | 1 | 0 |
| `ABMEL` | Indicator: Deregistrations on Data Medium | ABMEL | — | CHAR | 1 | 0 |
| `ABBER` | Indicator: Correction of Deregistration on Data Medium | ABBER | — | CHAR | 1 | 0 |
| `ABSTO` | Indicator: Reversal of Deregistrations on Data Medium | ABSTO | — | CHAR | 1 | 0 |
| `JAMEL` | Indicator: Whether Annual Reports are on Data Medium | JAMEL | — | CHAR | 1 | 0 |
| `JABER` | Indic.: Correction of Annual Reports on Data Medium | JABER | — | CHAR | 1 | 0 |
| `JASTO` | Indicator: Reversal of Annual Reports on Data Medium | JASTO | — | CHAR | 1 | 0 |
| `ADRDV` | Layout rule for address type | VARGA | T536A | CHAR | 8 | 0 |
| `ZULNR` | Registration Number for VBL | NRZLG | — | CHAR | 4 | 0 |
| `DABNA` | File Name | DABNA | — | CHAR | 4 | 0 |
| `DASNA` | Name of File on the Data Carrier | DASNA | — | CHAR | 6 | 0 |
| `LFDNR` | Sequential File Number for Data Carrier Notifications | DNRLF | — | CHAR | 4 | 0 |
| `ADRZV` | Layout rule for address type | VARGA | T536A | CHAR | 8 | 0 |
| `PFZUW` | Supplementary Pension Liability for Special Payment | HR_PFZUW | — | CHAR | 1 | 0 |
| `PZVER` | Type of Check Digit Procedure | PZVER | — | CHAR | 2 | 0 |
| `VBLID` | Indicator: Supplementary Pension Institute | VBLID | — | NUMC | 2 | 0 |
| `FOPOS` | Output Format of Positive Amounts on Data Medium | FOPOS | — | CHAR | 9 | 0 |
| `FONEG` | Output Format of Negative Amounts on Data Medium | FONEG | — | CHAR | 9 | 0 |
| `SVVER` | Supplementary SI | SVVER | T5D1H | CHAR | 8 | 0 |
| `WOKNZ` | West/East Indicator | WOKNZ | — | CHAR | 1 | 0 |
| `UELID` | AKA Number of SPI (Forwarding Number) | P01P_ZV_UELID | — | CHAR | 3 | 0 |
| `AINSL` | Key for Investment Institution | P01_AINSL | T5DRB | CHAR | 8 | 0 |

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
