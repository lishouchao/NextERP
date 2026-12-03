# T5D5G — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T5D5G.

- **字段总数**: 19
- **主键字段**: 4
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `KOKEY` | Combination Key | NUMC | 2 |
| 3 | `VSART` | Insurance Type to Be Reported | NUMC | 2 |
| 4 | `LFDNR` | Number of Infotype Record With Same Key | NUMC | 3 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | * | MANDT |
| 🔑 | `KOKEY` | Combination Key | NUMC | 2 | 0 | — | VKOKY |
| 🔑 | `VSART` | Insurance Type to Be Reported | NUMC | 2 | 0 | T5D5GT | VESAR |
| 🔑 | `LFDNR` | Number of Infotype Record With Same Key | NUMC | 3 | 0 | — | SEQNR |
|  | `ZUABS` | Indicator for Additional Period | CHAR | 1 | 0 | — | ABSZS |
|  | `ABWES` | Indicator: Is insurance type valid for absences? | CHAR | 1 | 0 | — | VABWES |
|  | `FLD12` | Field 12 in Period Table | CHAR | 1 | 0 | — | FLD12 |
|  | `FLD13` | Field 13 in Period Table | CHAR | 1 | 0 | — | FL_13 |
|  | `LAF13` | Wage Type for Periods (Field 13) | CHAR | 4 | 0 | * | LAF13 |
|  | `DIF13` | Field for Difference Amount in Difference Table | NUMC | 2 | 0 | — | DIF13 |
|  | `FLD14` | Field 14 in Period Table | CHAR | 1 | 0 | — | FLD14 |
|  | `LAF14` | Wage Type for Periods (Field 14) | CHAR | 4 | 0 | * | LAF14 |
|  | `DIF14` | Field for Difference Amount in Difference Table | NUMC | 2 | 0 | — | DIF14 |
|  | `FLD15` | Field 15 in Period Table | CHAR | 1 | 0 | — | FL_15 |
|  | `FLD16` | Field 16 in Period Table | CHAR | 1 | 0 | — | FL_16 |
|  | `FLD18` | Field 18 in Period Table | CHAR | 1 | 0 | — | FL_18 |
|  | `LAF18` | Wage Type for Periods (Field 18) | CHAR | 4 | 0 | * | LAF18 |
|  | `DIF18` | Field for Difference Amount in Difference Table | NUMC | 2 | 0 | — | DIF18 |
|  | `STATU` | Status Field String (Supplementary Pension - Public Sector) | CHAR | 10 | 0 | — | STATU |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T5D5GT` | `VSART` |
