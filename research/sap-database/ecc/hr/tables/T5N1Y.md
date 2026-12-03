# T5N1Y — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T5N1Y.

- **字段总数**: 4
- **主键字段**: 3
- **所属模块**: ECC hr
- **数据来源**: datapanda.eu（公开 DDIC 参考）
- **备注**: leanx 无此表字段页，字段结构回填自 datapanda（S/4 口径，跨版本大概率一致，需以 SE11 为准）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `ENDDA` | End Date | DATS | 8 |
| 3 | `REASON` | Revision Reason | NUMC | 2 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `ENDDA` | End Date | DATS | 8 | 0 | — | ENDDA |
| 🔑 | `REASON` | Revision Reason | NUMC | 2 | 0 | — | P05_CTRRS |
|  | `BEGDA` | Start Date | DATS | 8 | 0 | — | BEGDA |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
