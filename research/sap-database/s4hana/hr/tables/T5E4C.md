# T5E4C — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T5E4C.

- **字段总数**: 6
- **主键字段**: 3
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `OCUPA` | Employment (IA and ID contribution) | CHAR | 2 |
| 3 | `ENDDA` | End Date | DATS | 8 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `OCUPA` | Employment (IA and ID contribution) | CHAR | 2 | 0 | — | PES_OCUPA |
| 🔑 | `ENDDA` | End Date | DATS | 8 | 0 | — | ENDDA |
|  | `BEGDA` | Start Date | DATS | 8 | 0 | — | BEGDA |
|  | `ILTPC` | Sick leave contribution type | DEC | 5 | 3 | — | ILTPC |
|  | `IMSPC` | Contribution type for IMS | DEC | 5 | 3 | — | IMSPC |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
