# COMC_ALTID_PRFL — SAP S/4HANA 表结构

> SAP table COMC_ALTID_PRFL has 3 primary key fields: CLIENT,OBJECT_TYPE,PROFILE.

- **字段总数**: 4
- **主键字段**: 3
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `CLIENT` | Client | CLNT | 3 |
| 2 | `OBJECT_TYPE` | Object Type for Alternative IDs | CHAR | 10 |
| 3 | `PROFILE` | Profile for Alternative IDs | CHAR | 30 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `CLIENT` | Client | CLNT | 3 | 0 | * | MANDT |
| 🔑 | `OBJECT_TYPE` | Object Type for Alternative IDs | CHAR | 10 | 0 | * | COMT_ALTID_OBJECT_TYPE |
| 🔑 | `PROFILE` | Profile for Alternative IDs | CHAR | 30 | 0 | — | COMT_ALTID_PROFILE |
|  | `FIRST_HIT` | Indicator: Stop Search After First Hit | CHAR | 1 | 0 | — | COMT_ALTID_FIRST_HIT |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
