# T5F99R_PRFID — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T5F99R_PRFID.

- **字段总数**: 4
- **主键字段**: 3
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `MOLGA` | HCM Localization | CHAR | 2 |
| 3 | `PRFID` | Proof of Identity Type | CHAR | 3 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `MOLGA` | HCM Localization | CHAR | 2 | 0 | T500L | MOLGA |
| 🔑 | `PRFID` | Proof of Identity Type | CHAR | 3 | 0 | — | P_99S_PRFID |
|  | `PRTXT` | Proof of Identity Type Text | CHAR | 60 | 0 | — | P_99S_PRTXT |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T500L` | `MOLGA` |
