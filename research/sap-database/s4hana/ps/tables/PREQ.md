# PREQ — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table PREQ.

- **字段总数**: 4
- **主键字段**: 2
- **所属模块**: PS 项目系统
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `PRIO_REQ` | Requirement Priority | NUMC | 3 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `PRIO_REQ` | Requirement Priority | NUMC | 3 | 0 | — | PRIO_REQ |
|  | `PRIOGR_URG` | Requirement Urgency Group | CHAR | 2 | 0 | PGRURG | PRIOGR_URG |
|  | `PRIO_ORG` | Organizational Priority | CHAR | 1 | 0 | PORG | PRIO_ORG |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `PGRURG` | `PRIOGR_URG` |
| `PORG` | `PRIO_ORG` |
| `T000` | `MANDT` |
