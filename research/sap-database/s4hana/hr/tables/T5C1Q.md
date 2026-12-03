# T5C1Q — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T5C1Q.

- **字段总数**: 6
- **主键字段**: 3
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `BTABT` | Company Department Reduced Working Hours | CHAR | 8 |
| 3 | `ENDDA` | End Date | DATS | 8 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `BTABT` | Company Department Reduced Working Hours | CHAR | 8 | 0 | — | BTABT |
| 🔑 | `ENDDA` | End Date | DATS | 8 | 0 | — | ENDDA |
|  | `BEGDA` | Start Date | DATS | 8 | 0 | — | BEGDA |
|  | `KARTG` | Grace period | CHAR | 1 | 0 | — | P02_KART |
|  | `PRZNT` | Percentage | DEC | 5 | 2 | — | KPRZT |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
