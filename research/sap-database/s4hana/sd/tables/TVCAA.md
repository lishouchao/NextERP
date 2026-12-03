# TVCAA — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table TVCAA.

- **字段总数**: 7
- **主键字段**: 3
- **所属模块**: SD 销售与分销
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `CCVOR` | Payment cards: Transaction | CHAR | 2 |
| 3 | `CCPGA` | Payment cards: Checking group - Sales document | CHAR | 2 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `CCVOR` | Payment cards: Transaction | CHAR | 2 | 0 | — | CCVOR |
| 🔑 | `CCPGA` | Payment cards: Checking group - Sales document | CHAR | 2 | 0 | — | CCPGA |
|  | `AUTBE` | Payment cards: Requirement for authorization | NUMC | 3 | 0 | TFRM | AUTBE |
|  | `PREAU` | Payment cards: Carry out preauthorization | CHAR | 1 | 0 | — | PREAU |
|  | `TGAUT` | Payment cards: Authorization horizon | NUMC | 3 | 0 | — | TGAUT |
|  | `TGDAT` | Payment cards: Checking period for valid-to date | NUMC | 3 | 0 | — | TGDAT |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `TFRM` | `AUTBE` |
