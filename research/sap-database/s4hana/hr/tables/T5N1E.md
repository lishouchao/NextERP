# T5N1E — SAP S/4HANA 表结构

> SAP table T5N1E has 5 primary key fields: MANDT,ZKVGP,PKLAS,ZKLFT,ENDDA.

- **字段总数**: 7
- **主键字段**: 5
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `ZKVGP` | Private Health Insurance Group | CHAR | 2 |
| 3 | `PKLAS` | Contribution Scale for Health Insurance | CHAR | 2 |
| 4 | `ZKLFT` | Minimum Age (Health Insurance Group) | CHAR | 2 |
| 5 | `ENDDA` | End Date | DATS | 8 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `ZKVGP` | Private Health Insurance Group | CHAR | 2 | 0 | — | P05_ZKVGP |
| 🔑 | `PKLAS` | Contribution Scale for Health Insurance | CHAR | 2 | 0 | — | P05_PKLAS |
| 🔑 | `ZKLFT` | Minimum Age (Health Insurance Group) | CHAR | 2 | 0 | — | P05_ZKLFT |
| 🔑 | `ENDDA` | End Date | DATS | 8 | 0 | — | ENDDA |
|  | `BEGDA` | Start Date | DATS | 8 | 0 | — | BEGDA |
|  | `ZKBDR` | Private Health Insurance Premium | CURR | 6 | 2 | — | P05_ZKBDR |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
