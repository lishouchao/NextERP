# CKCMV — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table CKCMV.

- **字段总数**: 9
- **主键字段**: 2
- **所属模块**: FI/CO 财务会计与管理会计
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `MODEL_VAL` | Costing Model: Model Instance | NUMC | 15 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | * | MANDT |
| 🔑 | `MODEL_VAL` | Costing Model: Model Instance | NUMC | 15 | 0 | — | CKI_MODELINSTANCE |
|  | `MODEL` | Costing Model | CHAR | 10 | 0 | * | CK_COSTMODEL |
|  | `USER_CREATE` | User Name | CHAR | 12 | 0 | — | UNAME |
|  | `DATE_CREATE` | Date | DATS | 8 | 0 | — | DATUM |
|  | `TIME_CREATE` | Time | TIMS | 6 | 0 | — | UZEIT |
|  | `CONTAINER_ID` | Costing Model: ID for Characteristic Storage | CHAR | 70 | 0 | — | CK_CONTAINER_ID |
|  | `LOG_HANDLE` | Application Log: Log Handle | CHAR | 22 | 0 | — | BALLOGHNDL |
|  | `NO_BDS` | Checkbox | CHAR | 1 | 0 | — | XFELD |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
