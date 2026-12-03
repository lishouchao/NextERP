# T5N1C — SAP ECC 表结构

- **字段总数**: 14
- **所属模块**: ECC hr
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `NVERZ` | Name of Private Health Insurance Company | NVERZ | — | CHAR | 5 | 0 |
| `ENDDA` | End Date | ENDDA | — | DATS | 8 | 0 |
| `BEGDA` | Start Date | BEGDA | — | DATS | 8 | 0 |
| `REFNR` | Reference Number | REFNO | — | CHAR | 10 | 0 |
| `TEKST` | Text: Health Insurance Company | TEKST | — | CHAR | 20 | 0 |
| `NAAM1` | Name of Insurance Company | NAAM1 | — | CHAR | 20 | 0 |
| `NAAM2` | Name of Insurance Company | NAAM2 | — | CHAR | 20 | 0 |
| `ADRES` | House number and street | STRAS | — | CHAR | 30 | 0 |
| `HSNMR` | House Number | HSNMR | — | NUMC | 6 | 0 |
| `POSTK` | Postal Code | PSTLZ | — | CHAR | 10 | 0 |
| `WPLTS` | City | ORT01 | — | CHAR | 25 | 0 |
| `TELNR` | Telephone Number | TELNR | — | CHAR | 14 | 0 |
| `KPERS` | Contact Person | KPERS | — | CHAR | 25 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
