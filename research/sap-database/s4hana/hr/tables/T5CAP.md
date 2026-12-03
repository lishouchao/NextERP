# T5CAP — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T5CAP.

- **字段总数**: 6
- **主键字段**: 4
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `MOLGA` | HCM Localization | CHAR | 2 |
| 3 | `APPLI` | Subapplication code | CHAR | 2 |
| 4 | `ACLAS` | HR-CH: EE Attributes Class | CHAR | 2 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `MOLGA` | HCM Localization | CHAR | 2 | 0 | T500L | MOLGA |
| 🔑 | `APPLI` | Subapplication code | CHAR | 2 | 0 | T5CBY | P02_APPLI |
| 🔑 | `ACLAS` | HR-CH: EE Attributes Class | CHAR | 2 | 0 | — | P02_ACLAS |
|  | `ACCRD` | HR-CH: EE attribute class cardinality | CHAR | 2 | 0 | — | P02_ACCRD |
|  | `DOKNA` | HR-CH: Document name | CHAR | 60 | 0 | — | P02_DOKNA |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T500L` | `MOLGA` |
| `T5CBY` | `APPLI` |
