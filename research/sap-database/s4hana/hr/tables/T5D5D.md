# T5D5D — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T5D5D.

- **字段总数**: 52
- **主键字段**: 4
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `MEKEY` | Notification Key | NUMC | 2 |
| 3 | `MELAR` | Type of Notification Table | NUMC | 2 |
| 4 | `TABFD` | Table Field Name | CHAR | 5 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | * | MANDT |
| 🔑 | `MEKEY` | Notification Key | NUMC | 2 | 0 | — | VMEKY |
| 🔑 | `MELAR` | Type of Notification Table | NUMC | 2 | 0 | — | MELAR |
| 🔑 | `TABFD` | Table Field Name | CHAR | 5 | 0 | — | TABFD |
|  | `FEVON` | First Field Character | NUMC | 3 | 0 | — | FEVON |
|  | `FEBIS` | Last Field Character | NUMC | 3 | 0 | — | FEBIS |
|  | `MTEXT` | Description of Notification Field | CHAR | 38 | 0 | — | MFTXT |
|  | `MEL01` | Reason for Notifications | CHAR | 3 | 0 | — | MELDG |
|  | `MEL02` | Reason for Notifications | CHAR | 3 | 0 | — | MELDG |
|  | `MEL03` | Reason for Notifications | CHAR | 3 | 0 | — | MELDG |
|  | `MEL04` | Reason for Notifications | CHAR | 3 | 0 | — | MELDG |
|  | `MEL05` | Reason for Notifications | CHAR | 3 | 0 | — | MELDG |
|  | `MEL06` | Reason for Notifications | CHAR | 3 | 0 | — | MELDG |
|  | `MEL07` | Reason for Notifications | CHAR | 3 | 0 | — | MELDG |
|  | `MEL08` | Reason for Notifications | CHAR | 3 | 0 | — | MELDG |
|  | `MEL09` | Reason for Notifications | CHAR | 3 | 0 | — | MELDG |
|  | `MEL10` | Reason for Notifications | CHAR | 3 | 0 | — | MELDG |
|  | `MEL11` | Reason for Notifications | CHAR | 3 | 0 | — | MELDG |
|  | `MEL12` | Reason for Notifications | CHAR | 3 | 0 | — | MELDG |
|  | `MEL13` | Reason for Notifications | CHAR | 3 | 0 | — | MELDG |
|  | `MEL14` | Reason for Notifications | CHAR | 3 | 0 | — | MELDG |
|  | `MEL15` | Reason for Notifications | CHAR | 3 | 0 | — | MELDG |
|  | `BER01` | Notification Reason for Corrections | CHAR | 3 | 0 | — | BERIG |
|  | `BER02` | Notification Reason for Corrections | CHAR | 3 | 0 | — | BERIG |
|  | `BER03` | Notification Reason for Corrections | CHAR | 3 | 0 | — | BERIG |
|  | `BER04` | Notification Reason for Corrections | CHAR | 3 | 0 | — | BERIG |
|  | `BER05` | Notification Reason for Corrections | CHAR | 3 | 0 | — | BERIG |
|  | `BER06` | Notification Reason for Corrections | CHAR | 3 | 0 | — | BERIG |
|  | `BER07` | Notification Reason for Corrections | CHAR | 3 | 0 | — | BERIG |
|  | `BER08` | Notification Reason for Corrections | CHAR | 3 | 0 | — | BERIG |
|  | `BER09` | Notification Reason for Corrections | CHAR | 3 | 0 | — | BERIG |
|  | `BER10` | Notification Reason for Corrections | CHAR | 3 | 0 | — | BERIG |
|  | `BER11` | Notification Reason for Corrections | CHAR | 3 | 0 | — | BERIG |
|  | `BER12` | Notification Reason for Corrections | CHAR | 3 | 0 | — | BERIG |
|  | `BER13` | Notification Reason for Corrections | CHAR | 3 | 0 | — | BERIG |
|  | `BER14` | Notification Reason for Corrections | CHAR | 3 | 0 | — | BERIG |
|  | `BER15` | Notification Reason for Corrections | CHAR | 3 | 0 | — | BERIG |
|  | `STO01` | Notification Reason for Reversals | CHAR | 3 | 0 | — | STORNG |
|  | `STO02` | Notification Reason for Reversals | CHAR | 3 | 0 | — | STORNG |
|  | `STO03` | Notification Reason for Reversals | CHAR | 3 | 0 | — | STORNG |
|  | `STO04` | Notification Reason for Reversals | CHAR | 3 | 0 | — | STORNG |
|  | `STO05` | Notification Reason for Reversals | CHAR | 3 | 0 | — | STORNG |
|  | `STO06` | Notification Reason for Reversals | CHAR | 3 | 0 | — | STORNG |
|  | `STO07` | Notification Reason for Reversals | CHAR | 3 | 0 | — | STORNG |
|  | `STO08` | Notification Reason for Reversals | CHAR | 3 | 0 | — | STORNG |
|  | `STO09` | Notification Reason for Reversals | CHAR | 3 | 0 | — | STORNG |
|  | `STO10` | Notification Reason for Reversals | CHAR | 3 | 0 | — | STORNG |
|  | `STO11` | Notification Reason for Reversals | CHAR | 3 | 0 | — | STORNG |
|  | `STO12` | Notification Reason for Reversals | CHAR | 3 | 0 | — | STORNG |
|  | `STO13` | Notification Reason for Reversals | CHAR | 3 | 0 | — | STORNG |
|  | `STO14` | Notification Reason for Reversals | CHAR | 3 | 0 | — | STORNG |
|  | `STO15` | Notification Reason for Reversals | CHAR | 3 | 0 | — | STORNG |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
