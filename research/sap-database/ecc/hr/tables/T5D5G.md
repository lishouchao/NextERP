# T5D5G — SAP ECC 表结构

- **字段总数**: 19
- **所属模块**: ECC hr
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | — | CLNT | 3 | 0 |
| `KOKEY` | Combination Key | VKOKY | — | NUMC | 2 | 0 |
| `VSART` | Insurance Type to Be Reported | VESAR | T5D5GT | NUMC | 2 | 0 |
| `LFDNR` | Number of Infotype Record with Same Key | SEQNR | — | NUMC | 3 | 0 |
| `ZUABS` | Indicator for Additional Period | ABSZS | — | CHAR | 1 | 0 |
| `ABWES` | Indicator: Is insurance type valid for absences? | VABWES | — | CHAR | 1 | 0 |
| `FLD12` | Field 12 in Period Table | FLD12 | — | CHAR | 1 | 0 |
| `FLD13` | Field 13 in Period Table | FL_13 | — | CHAR | 1 | 0 |
| `LAF13` | Wage Type for Periods (Field 13) | LAF13 | — | CHAR | 4 | 0 |
| `DIF13` | Field for Difference Amount in Difference Table | DIF13 | — | NUMC | 2 | 0 |
| `FLD14` | Field 14 in Period Table | FLD14 | — | CHAR | 1 | 0 |
| `LAF14` | Wage Type for Periods (Field 14) | LAF14 | — | CHAR | 4 | 0 |
| `DIF14` | Field for Difference Amount in Difference Table | DIF14 | — | NUMC | 2 | 0 |
| `FLD15` | Field 15 in Period Table | FL_15 | — | CHAR | 1 | 0 |
| `FLD16` | Field 16 in Period Table | FL_16 | — | CHAR | 1 | 0 |
| `FLD18` | Field 18 in Period Table | FL_18 | — | CHAR | 1 | 0 |
| `LAF18` | Wage Type for Periods (Field 18) | LAF18 | — | CHAR | 4 | 0 |
| `DIF18` | Field for Difference Amount in Difference Table | DIF18 | — | NUMC | 2 | 0 |
| `STATU` | Status Field String (Supplementary Pension - Public Sector) | STATU | — | CHAR | 10 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T5D5GT` | `VSART` |
