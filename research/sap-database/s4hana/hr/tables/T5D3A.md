# T5D3A — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T5D3A.

- **字段总数**: 13
- **主键字段**: 3
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `BRFGN` | Workers' Compensation Association | CHAR | 2 |
| 3 | `ENDDA` | End Date | DATS | 8 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `BRFGN` | Workers' Compensation Association | CHAR | 2 | 0 | — | P015_BRFGN |
| 🔑 | `ENDDA` | End Date | DATS | 8 | 0 | — | ENDDA |
|  | `BEGDA` | Start Date | DATS | 8 | 0 | — | BEGDA |
|  | `BGGRE` | Max. Amount for Wage Statements from Workers' Comp. Assoc. | CURR | 9 | 2 | — | P015_BETRG |
|  | `KAPPU` | HR-DSV: Capping WCA Maximum for Mid-Year Entry | CHAR | 1 | 0 | — | PC01_KAPPU |
|  | `BGRGL` | Special Rule for Workers' Compensation Associations | CHAR | 2 | 0 | — | BGRGL |
|  | `BGAGS` | Clearing Record of a Workers' Comp. Assoc. (percen. rate 1) | DEC | 5 | 3 | — | P011_BGAGS |
|  | `BGAMD` | Percentage Rate - Works Medical Serv. (Percentage Rate 2) | DEC | 5 | 3 | — | P011_BGAMD |
|  | `BGHBS` | Deduction Rate of Workers' Compensation Association | DEC | 5 | 3 | — | P011_BGHBS |
|  | `BGKKA` | Bankruptcy Compensation Record - WCA (Percentage Rate 3) | DEC | 5 | 3 | — | P011_BGKKA |
|  | `BBNRUV` | Company Number of Main Workers' Compensation Association | CHAR | 8 | 0 | — | P01_BG_BTRNR |
|  | `BBNRHV` | Company Number of Workers' Compensation Assoc. Head Office | CHAR | 8 | 0 | — | P01_BG_BTRNR_HV |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
