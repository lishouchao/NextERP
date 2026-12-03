# QISUB — SAP ECC 表结构

- **字段总数**: 10
- **所属模块**: ECC qm
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDANT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `SUBSYS` | Subsystem Identifier for QM Subsystem Interface | QEIFSUBSYS | — | CHAR | 6 | 0 |
| `RECNAM` | Recipient Name | SO_REC_NAM | — | CHAR | 12 | 0 |
| `RECESC` | Specification of recipient type | SO_ESCAPE | — | CHAR | 1 | 0 |
| `SNDEX` | Send express | SO_SND_EX | — | CHAR | 1 | 0 |
| `ACALL` | Selection/check field | SO_SELECT | — | CHAR | 1 | 0 |
| `DEST` | Logical Destination (Specified in Function Call) | RFCDEST | RFCDES | CHAR | 32 | 0 |
| `PATH` | Name of Access Path for the Interface Files | QEIFPATH | — | CHAR | 64 | 0 |
| `NOTIFYFUNCTION` | Changes to the Worklist for Subsystems | QIDINOTIFY | — | CHAR | 30 | 0 |
| `TRACE` | Tracking Level for Application Log | QTRACELEVEL | — | CHAR | 1 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `RFCDES` | `DEST` |
| `T000` | `MANDANT` |
