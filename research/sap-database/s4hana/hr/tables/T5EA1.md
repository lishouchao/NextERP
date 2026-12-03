# T5EA1 — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T5EA1.

- **字段总数**: 5
- **主键字段**: 2
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `MTDEV` | Seniority: Payment method | CHAR | 2 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `MTDEV` | Seniority: Payment method | CHAR | 2 | 0 | — | PES_AMTDV |
|  | `UDCAL` | Seniority calculation unit | CHAR | 1 | 0 | — | PES_AUDCA |
|  | `MOMEN` | Seniority: Time of payment | CHAR | 1 | 0 | — | PES_AMOME |
|  | `PERIO` | Seniority: Maintenance regularity | NUMC | 2 | 0 | — | PES_APERI |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
