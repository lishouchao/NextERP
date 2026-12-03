# TVC_FOLLOW_UP — SAP S/4HANA 表结构

> SAP table TVC_FOLLOW_UP has 3 primary key fields: MANDT,ABPATTERN,ABFUNCTION.

- **字段总数**: 6
- **主键字段**: 3
- **所属模块**: SD 销售与分销
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `ABPATTERN` | Action box pattern | NUMC | 4 |
| 3 | `ABFUNCTION` | Key for follow-up action in action box | CHAR | 4 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `ABPATTERN` | Action box pattern | NUMC | 4 | 0 | — | CAS_ABPATTERN |
| 🔑 | `ABFUNCTION` | Key for follow-up action in action box | CHAR | 4 | 0 | — | CAS_ABFUNCTION |
|  | `SORTNR` | Action box sort sequence in action | NUMC | 4 | 0 | — | CAS_ABSORTNR |
|  | `WF_TASK` | Task ID | CHAR | 14 | 0 | — | SWW_TASK |
|  | `ICON` | Icon: Name | CHAR | 30 | 0 | — | CAS_ABICONNAME |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
