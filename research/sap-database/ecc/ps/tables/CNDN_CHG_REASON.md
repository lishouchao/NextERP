# CNDN_CHG_REASON — SAP S/4HANA 表结构

> SAP table CNDN_CHG_REASON has 4 primary key fields: MANDT,KVEWE,KAPPL,CNDN_CHGREASON.

- **字段总数**: 4
- **主键字段**: 4
- **所属模块**: ECC ps
- **数据来源**: datapanda.eu（公开 DDIC 参考）
- **备注**: leanx 无此表字段页，字段结构回填自 datapanda（S/4 口径，跨版本大概率一致，需以 SE11 为准）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `KVEWE` | Usage of the condition table | CHAR | 1 |
| 3 | `KAPPL` | Application | CHAR | 2 |
| 4 | `CNDN_CHGREASON` | Reason for Changing Condition Record | CHAR | 3 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `KVEWE` | Usage of the condition table | CHAR | 1 | 0 | T681V | KVEWE |
| 🔑 | `KAPPL` | Application | CHAR | 2 | 0 | T681A | KAPPL |
| 🔑 | `CNDN_CHGREASON` | Reason for Changing Condition Record | CHAR | 3 | 0 | — | CNDN_CHGREASON |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T681A` | `KAPPL` |
| `T681V` | `KVEWE` |
