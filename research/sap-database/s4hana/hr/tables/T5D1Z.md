# T5D1Z — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T5D1Z.

- **字段总数**: 6
- **主键字段**: 4
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `KVSCH` | HI Fund Key for Compulsory Health Insurance Fund | CHAR | 8 |
| 3 | `BTRKL` | Care Insurance Contribution Scales for Voluntary Insurees | CHAR | 6 |
| 4 | `ENDDA` | End Date | DATS | 8 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `KVSCH` | HI Fund Key for Compulsory Health Insurance Fund | CHAR | 8 | 0 | T5D11 | KVSCH |
| 🔑 | `BTRKL` | Care Insurance Contribution Scales for Voluntary Insurees | CHAR | 6 | 0 | — | P011_PVBKL |
| 🔑 | `ENDDA` | End Date | DATS | 8 | 0 | — | ENDDA |
|  | `BEGDA` | Start Date | DATS | 8 | 0 | — | BEGDA |
|  | `BETRG` | Fixed Contribution for Care Insurance | DEC | 7 | 2 | — | P011_PVBTR |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T5D11` | `KVSCH` |
