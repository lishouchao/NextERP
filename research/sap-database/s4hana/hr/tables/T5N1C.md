# T5N1C — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T5N1C.

- **字段总数**: 14
- **主键字段**: 3
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `NVERZ` | Name of Private Health Insurance Company | CHAR | 5 |
| 3 | `ENDDA` | End Date | DATS | 8 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `NVERZ` | Name of Private Health Insurance Company | CHAR | 5 | 0 | — | NVERZ |
| 🔑 | `ENDDA` | End Date | DATS | 8 | 0 | — | ENDDA |
|  | `BEGDA` | Start Date | DATS | 8 | 0 | — | BEGDA |
|  | `REFNR` | Reference Number | CHAR | 10 | 0 | — | REFNO |
|  | `TEKST` | Text: Health Insurance Company | CHAR | 20 | 0 | — | TEKST |
|  | `NAAM1` | Name of Insurance Company | CHAR | 20 | 0 | — | NAAM1 |
|  | `NAAM2` | Name of Insurance Company | CHAR | 20 | 0 | — | NAAM2 |
|  | `ADRES` | Street and House Number | CHAR | 30 | 0 | — | STRAS |
|  | `HSNMR` | House Number | NUMC | 6 | 0 | — | HSNMR |
|  | `POSTK` | Postal Code | CHAR | 10 | 0 | — | PSTLZ |
|  | `WPLTS` | City | CHAR | 25 | 0 | — | ORT01 |
|  | `TELNR` | Telephone Number | CHAR | 14 | 0 | — | TELNR |
|  | `KPERS` | Contact Person | CHAR | 25 | 0 | — | KPERS |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
