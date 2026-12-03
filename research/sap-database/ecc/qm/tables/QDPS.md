# QDPS — SAP ECC 表结构

- **字段总数**: 14
- **所属模块**: ECC qm
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `DYNREGEL` | Dynamic Modification Rule | QDYNREGEL | QDDR | CHAR | 3 | 0 |
| `PRSTUFE` | Inspection Stage | QPRSTUFE | — | NUMC | 4 | 0 |
| `PRSCHAERFE` | Inspection Severity | QPRSCHAERF | QDEP | NUMC | 3 | 0 |
| `KZSKIP` | Inspection Stage Corresponds to a Skip (Skip Stage) | QKZSKIP | — | CHAR | 1 | 0 |
| `ANZPRRED` | Number of Inspections Required for a Reduced Inspection | QANZPRRED | — | INT2 | 5 | 0 |
| `ANZPRVER` | Number of Inspections Considered for a Tightened Inspection | QANZPRVER | — | INT2 | 5 | 0 |
| `ANZRWRED` | Number of Rejections Allowed for a Reduced Inspection | QANZRWRED | — | INT2 | 5 | 0 |
| `ANZRWVER` | Number of Rejections Sufficient for a Tightened Inspection | QANZRWVER | — | INT2 | 5 | 0 |
| `REDSTUFE` | New Inspection Stage if OK | QREDSTUFE | QDPS | NUMC | 4 | 0 |
| `VERSTUFE` | New Inspection Stage if Not OK | QVERSTUFE | QDPS | NUMC | 4 | 0 |
| `STEUVER` | Control Key for Tightening an Inspection | QSTEUVER | — | CHAR | 1 | 0 |
| `KZREDGEN` | Approval Required for Reduced Inspection | QKZREDGEN | — | CHAR | 1 | 0 |
| `MAXSKIPDR` | Maximum Skip Duration | QMAXSKIPDR | — | INT2 | 5 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `QDPS` | `REDSTUFE`, `VERSTUFE` |
| `QDDR` | `DYNREGEL` |
| `QDEP` | `PRSCHAERFE` |
| `T000` | `MANDT` |
