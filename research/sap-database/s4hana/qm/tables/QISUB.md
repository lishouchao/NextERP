# QISUB — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table QISUB.

- **字段总数**: 10
- **主键字段**: 2
- **所属模块**: QM 质量管理
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDANT` | Client | CLNT | 3 |
| 2 | `SUBSYS` | Subsystem Identifier for QM Subsystem Interface | CHAR | 6 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDANT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `SUBSYS` | Subsystem Identifier for QM Subsystem Interface | CHAR | 6 | 0 | — | QEIFSUBSYS |
|  | `RECNAM` | Recipient Name | CHAR | 12 | 0 | — | SO_REC_NAM |
|  | `RECESC` | Specification of recipient type | CHAR | 1 | 0 | — | SO_ESCAPE |
|  | `SNDEX` | Send express | CHAR | 1 | 0 | — | SO_SND_EX |
|  | `ACALL` | Selection/check field | CHAR | 1 | 0 | — | SO_SELECT |
|  | `DEST` | Logical destination (specified in function call) | CHAR | 32 | 0 | RFCDES | RFCDEST |
|  | `PATH` | Name of Access Path for the Interface Files | CHAR | 64 | 0 | — | QEIFPATH |
|  | `NOTIFYFUNCTION` | Changes to the Worklist for Subsystems | CHAR | 30 | 0 | * | QIDINOTIFY |
|  | `TRACE` | Tracking Level for Application Log | CHAR | 1 | 0 | — | QTRACELEVEL |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `RFCDES` | `DEST` |
| `T000` | `MANDANT` |
