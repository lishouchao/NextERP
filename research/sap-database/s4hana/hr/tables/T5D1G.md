# T5D1G — SAP S/4HANA 表结构

> SAP table T5D1G has 5 primary key fields: MANDT,SVSPA,SVVER,BTRKL,ENDDA.

- **字段总数**: 7
- **主键字段**: 5
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `SVSPA` | Social Insurance Division | CHAR | 1 |
| 3 | `SVVER` | Supplementary SI | CHAR | 8 |
| 4 | `BTRKL` | Contribution Scale Supplementary Pensions | CHAR | 6 |
| 5 | `ENDDA` | End Date | DATS | 8 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `SVSPA` | Social Insurance Division | CHAR | 1 | 0 | — | SVZSP |
| 🔑 | `SVVER` | Supplementary SI | CHAR | 8 | 0 | T5D1H | SVVER |
| 🔑 | `BTRKL` | Contribution Scale Supplementary Pensions | CHAR | 6 | 0 | — | P011_ZUSKL |
| 🔑 | `ENDDA` | End Date | DATS | 8 | 0 | — | ENDDA |
|  | `BEGDA` | Start Date | DATS | 8 | 0 | — | BEGDA |
|  | `BETRG` | Social Insurance Contributions | CURR | 7 | 2 | — | SVBTR |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T5D1H` | `SVVER` |
