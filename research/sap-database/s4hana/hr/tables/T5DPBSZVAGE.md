# T5DPBSZVAGE — SAP S/4HANA 表结构

> SAP table T5DPBSZVAGE has 4 primary key fields: MANDT,WERKS_SUM,BTRTL_SUM,VAKEY.

- **字段总数**: 4
- **主键字段**: 4
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `WERKS_SUM` | Personnel Area Reporting | CHAR | 4 |
| 3 | `BTRTL_SUM` | Personnel Subarea Reporting | CHAR | 4 |
| 4 | `VAKEY` | Variable Key for Employer Table | CHAR | 8 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `WERKS_SUM` | Personnel Area Reporting | CHAR | 4 | 0 | T500P | PERSA_SUM |
| 🔑 | `BTRTL_SUM` | Personnel Subarea Reporting | CHAR | 4 | 0 | T001P | BTRTL_SUM |
| 🔑 | `VAKEY` | Variable Key for Employer Table | CHAR | 8 | 0 | — | P01P_VARKEY |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T001P` | `BTRTL_SUM` |
| `T500P` | `WERKS_SUM` |
