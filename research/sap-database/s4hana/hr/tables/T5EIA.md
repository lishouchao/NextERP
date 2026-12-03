# T5EIA — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T5EIA.

- **字段总数**: 7
- **主键字段**: 4
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `REGFI` | Tax modifier (employment tax) | NUMC | 2 |
| 3 | `CPER1` | Payment key | CHAR | 1 |
| 4 | `ENDDA` | End Date | DATS | 8 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `REGFI` | Tax modifier (employment tax) | NUMC | 2 | 0 | — | CODAU |
| 🔑 | `CPER1` | Payment key | CHAR | 1 | 0 | — | CPERX |
| 🔑 | `ENDDA` | End Date | DATS | 8 | 0 | — | ENDDA |
|  | `BEGDA` | Start Date | DATS | 8 | 0 | — | BEGDA |
|  | `INF62` | Employment tax (IRPF): Entry allowed in infotype 62 | CHAR | 1 | 0 | — | PES_INF62 |
|  | `CTEXT` | Text Field of Length 60 | CHAR | 60 | 0 | — | TEXT60 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
