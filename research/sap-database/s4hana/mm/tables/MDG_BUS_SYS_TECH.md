# MDG_BUS_SYS_TECH — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table MDG_BUS_SYS_TECH.

- **字段总数**: 10
- **主键字段**: 2
- **所属模块**: MM 物料管理
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `BUSINESS_SYSTEM` | Business System | CHAR | 60 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | — | MANDT |
| 🔑 | `BUSINESS_SYSTEM` | Business System | CHAR | 60 | 0 | — | MDG_BUSINESS_SYSTEM |
|  | `BUS_SYS_ID` | Internal ID of business system | CHAR | 22 | 0 | — | MDG_BUSINESS_SYSTEM_ID |
|  | `LOGSYS` | Logical system | CHAR | 10 | 0 | TBDLS | LOGSYS |
|  | `RFCDEST` | Logical destination (specified in function call) | CHAR | 32 | 0 | RFCDES | RFCDEST |
|  | `FILE_PATH` | Logical File Path | CHAR | 60 | 0 | — | MDG_PATH_NAME |
|  | `DEF_STORAGE_SERV` | Download to Presentation Server | CHAR | 1 | 0 | — | MDG_STORAGE_SERVER |
|  | `UNICODE_SYSTEM` | System Supports Unicode | CHAR | 1 | 0 | — | MDG_UNICODE_SYSTEM |
|  | `UNICODE_CODE_PAG` | Unicode Code Page | NUMC | 4 | 0 | TCP00 | MDG_TREX_CODEPAGE_CHAR |
|  | `DISABLED` | Business System Temporarily Disabled for Replication | CHAR | 1 | 0 | — | MDG_BUS_SYS_DISABLED |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `RFCDES` | `RFCDEST` |
| `TBDLS` | `LOGSYS` |
| `TCP00` | `UNICODE_CODE_PAG` |
