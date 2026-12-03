# T8JW — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T8JW.

- **字段总数**: 6
- **主键字段**: 2
- **所属模块**: FI/CO 财务会计与管理会计
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `RECID` | Internal Recovery Indicator | CHAR | 2 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `RECID` | Internal Recovery Indicator | CHAR | 2 | 0 | — | JV_RECINDI |
|  | `XRECR` | Indicator: recovery indicator is billable | CHAR | 1 | 0 | — | JV_RECOVER |
|  | `XINTN` | Not Used at this Time. | CHAR | 1 | 0 | — | JV_INTERN |
|  | `SUPBILLDTL` | JV Supplemental Billing detail | CHAR | 1 | 0 | — | JV_SUBBDTL |
|  | `MAPRECID` | Internal Recovery Indicator | CHAR | 2 | 0 | T8JW | JV_RECINDI |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T8JW` | `MAPRECID` |
