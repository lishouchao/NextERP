# T5CA0 — SAP S/4HANA 表结构

> SAP table T5CA0 has 6 primary key fields: MANDT,MOLGA,APPLI,ACLAS,ATTRI,ENDDA.

- **字段总数**: 7
- **主键字段**: 6
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `MOLGA` | HCM Localization | CHAR | 2 |
| 3 | `APPLI` | Subapplication code | CHAR | 2 |
| 4 | `ACLAS` | HR-CH: EE Attributes Class | CHAR | 2 |
| 5 | `ATTRI` | HR-CH: EE Attribute | NUMC | 2 |
| 6 | `ENDDA` | End Date | DATS | 8 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `MOLGA` | HCM Localization | CHAR | 2 | 0 | T500L | MOLGA |
| 🔑 | `APPLI` | Subapplication code | CHAR | 2 | 0 | T5CBY | P02_APPLI |
| 🔑 | `ACLAS` | HR-CH: EE Attributes Class | CHAR | 2 | 0 | T5CAP | P02_ACLAS |
| 🔑 | `ATTRI` | HR-CH: EE Attribute | NUMC | 2 | 0 | — | P02_ATTRI |
| 🔑 | `ENDDA` | End Date | DATS | 8 | 0 | — | ENDDA |
|  | `BEGDA` | Start Date | DATS | 8 | 0 | — | BEGDA |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T500L` | `MOLGA` |
| `T5CAP` | `ACLAS` |
| `T5CBY` | `APPLI` |
