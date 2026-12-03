# T5KE2 — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T5KE2.

- **字段总数**: 4
- **主键字段**: 4
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `MOLGA` | HCM Localization | CHAR | 2 |
| 3 | `EEAGT` | Group Types Used for EEA | CHAR | 2 |
| 4 | `DESGR` | Designated groups for Group types | CHAR | 2 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `MOLGA` | HCM Localization | CHAR | 2 | 0 | T500L | MOLGA |
| 🔑 | `EEAGT` | Group Types Used for EEA | CHAR | 2 | 0 | T5KE1 | PCA_EEAGT |
| 🔑 | `DESGR` | Designated groups for Group types | CHAR | 2 | 0 | — | PCA_DESGR |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T500L` | `MOLGA` |
| `T5KE1` | `EEAGT` |
