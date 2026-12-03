# T52GI — SAP S/4HANA 表结构

> SAP table T52GI has 5 primary key fields: MANDT,MOLGA,JURIS,GCATE,GFCOD.

- **字段总数**: 5
- **主键字段**: 5
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `MOLGA` | HCM Localization | CHAR | 2 |
| 3 | `JURIS` | Code for jurisdiction | CHAR | 4 |
| 4 | `GCATE` | Code for category | CHAR | 1 |
| 5 | `GFCOD` | Garnishee fee rule | CHAR | 1 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `MOLGA` | HCM Localization | CHAR | 2 | 0 | T500L | MOLGA |
| 🔑 | `JURIS` | Code for jurisdiction | CHAR | 4 | 0 | T52G0 | P_JURIS |
| 🔑 | `GCATE` | Code for category | CHAR | 1 | 0 | T52G2 | P_GCATE |
| 🔑 | `GFCOD` | Garnishee fee rule | CHAR | 1 | 0 | — | P_GFCOD |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T500L` | `MOLGA` |
| `T52G0` | `JURIS` |
| `T52G2` | `GCATE` |
