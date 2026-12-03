# ANLH — SAP S/4HANA 表结构

> SAP table ANLH has 3 primary key fields: MANDT,BUKRS,ANLN1.

- **字段总数**: 8
- **主键字段**: 3
- **所属模块**: ECC fi-co
- **数据来源**: datapanda.eu（公开 DDIC 参考）
- **备注**: leanx 无此表字段页，字段结构回填自 datapanda（S/4 口径，跨版本大概率一致，需以 SE11 为准）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `BUKRS` | Company Code | CHAR | 4 |
| 3 | `ANLN1` | Main Asset Number | CHAR | 12 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | * | MANDT |
| 🔑 | `BUKRS` | Company Code | CHAR | 4 | 0 | T001 | BUKRS |
| 🔑 | `ANLN1` | Main Asset Number | CHAR | 12 | 0 | — | ANLN1 |
|  | `LUNTN` | Last Subnumber Assigned to this Main Number | CHAR | 4 | 0 | — | LUNTN |
|  | `LANEP` | Last Line Item Number Assigned | NUMC | 5 | 0 | * | LANEP |
|  | `ANUPD` | Indicator: Type of change to table | CHAR | 1 | 0 | — | ANUPD |
|  | `FUNTN` | First Subnumber Assigned | CHAR | 4 | 0 | ANLA | FUNTN |
|  | `ANLHTXT` | Asset Main Number Text | CHAR | 50 | 0 | — | ANLHTXT |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `ANLA` | `FUNTN` |
| `T001` | `BUKRS` |
