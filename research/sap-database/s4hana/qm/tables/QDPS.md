# QDPS — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table QDPS.

- **字段总数**: 14
- **主键字段**: 3
- **所属模块**: QM 质量管理
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `DYNREGEL` | Dynamic Modification Rule | CHAR | 3 |
| 3 | `PRSTUFE` | Inspection Stage | NUMC | 4 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `DYNREGEL` | Dynamic Modification Rule | CHAR | 3 | 0 | QDDR | QDYNREGEL |
| 🔑 | `PRSTUFE` | Inspection Stage | NUMC | 4 | 0 | — | QPRSTUFE |
|  | `PRSCHAERFE` | Inspection Severity | NUMC | 3 | 0 | QDEP | QPRSCHAERF |
|  | `KZSKIP` | Inspection Stage Corresponds to a Skip (Skip Stage) | CHAR | 1 | 0 | — | QKZSKIP |
|  | `ANZPRRED` | Number of Inspections Required for a Reduced Inspection | INT2 | 5 | 0 | — | QANZPRRED |
|  | `ANZPRVER` | Number of Inspections Considered for a Tightened Inspection | INT2 | 5 | 0 | — | QANZPRVER |
|  | `ANZRWRED` | Number of Rejections Allowed for a Reduced Inspection | INT2 | 5 | 0 | — | QANZRWRED |
|  | `ANZRWVER` | Number of Rejections Sufficient for a Tightened Inspection | INT2 | 5 | 0 | — | QANZRWVER |
|  | `REDSTUFE` | New Inspection Stage if OK | NUMC | 4 | 0 | QDPS | QREDSTUFE |
|  | `VERSTUFE` | New Inspection Stage if Not OK | NUMC | 4 | 0 | QDPS | QVERSTUFE |
|  | `STEUVER` | Control Key for Tightening an Inspection | CHAR | 1 | 0 | — | QSTEUVER |
|  | `KZREDGEN` | Approval Required for Reduced Inspection | CHAR | 1 | 0 | — | QKZREDGEN |
|  | `MAXSKIPDR` | Maximum Skip Duration | INT2 | 5 | 0 | — | QMAXSKIPDR |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `QDPS` | `REDSTUFE`, `VERSTUFE` |
| `QDDR` | `DYNREGEL` |
| `QDEP` | `PRSCHAERFE` |
| `T000` | `MANDT` |
