# T5CR0 — SAP S/4HANA 表结构

> SAP table T5CR0 has 5 primary key fields: MANDT,MOLGA,APPLI,GESCH,ENDGD.

- **字段总数**: 10
- **主键字段**: 5
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `MOLGA` | HCM Localization | CHAR | 2 |
| 3 | `APPLI` | Subapplication | CHAR | 4 |
| 4 | `GESCH` | Gender Key | CHAR | 1 |
| 5 | `ENDGD` | Latest Date of Birth | DATS | 8 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `MOLGA` | HCM Localization | CHAR | 2 | 0 | T500L | MOLGA |
| 🔑 | `APPLI` | Subapplication | CHAR | 4 | 0 | T596A | P_APPL |
| 🔑 | `GESCH` | Gender Key | CHAR | 1 | 0 | — | GESCH |
| 🔑 | `ENDGD` | Latest Date of Birth | DATS | 8 | 0 | — | P02_ENDGD |
|  | `BEGGD` | Earliest Date of Birth | DATS | 8 | 0 | — | P02_BEGGD |
|  | `RALTR` | Statutory Pension Age | NUMC | 3 | 0 | — | P02_RALTER |
|  | `REDAT` | Key Date for Start of Pension | DATS | 8 | 0 | — | P02_RDATUM |
|  | `REGEL` | Special Processing Rule for Determining the Pension Age | CHAR | 2 | 0 | — | P02_REGEL |
|  | `RPARM` | Rule Parameter for Special Processing | CHAR | 4 | 0 | — | P02_RPARM |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T500L` | `MOLGA` |
| `T596A` | `APPLI` |
