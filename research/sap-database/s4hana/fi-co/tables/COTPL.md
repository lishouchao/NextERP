# COTPL — SAP S/4HANA 表结构

> SAP table COTPL has 4 primary key fields: MANDT,KOKRS,CLASS,TEMPLATE.

- **字段总数**: 5
- **主键字段**: 4
- **所属模块**: FI/CO 财务会计与管理会计
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `KOKRS` | Controlling Area | CHAR | 4 |
| 3 | `CLASS` | Valid Environments | CHAR | 3 |
| 4 | `TEMPLATE` | Template | CHAR | 10 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | * | MANDT |
| 🔑 | `KOKRS` | Controlling Area | CHAR | 4 | 0 | * | KOKRS |
| 🔑 | `CLASS` | Valid Environments | CHAR | 3 | 0 | COTPLCLASS | ABC_CLASS |
| 🔑 | `TEMPLATE` | Template | CHAR | 10 | 0 | — | ABC_TEMPL |
|  | `RELEASE` | Release of SAP System | CHAR | 4 | 0 | — | SYSAPRL |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `COTPLCLASS` | `CLASS` |
