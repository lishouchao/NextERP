# T5D3E — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T5D3E.

- **字段总数**: 7
- **主键字段**: 2
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `KURFN` | Reference Number for Reduced Hours/Seasonal Reduced Hours | CHAR | 4 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `KURFN` | Reference Number for Reduced Hours/Seasonal Reduced Hours | CHAR | 4 | 0 | — | KURFN |
|  | `BEGDA` | Start Date | DATS | 8 | 0 | — | BEGDA |
|  | `ENDDA` | End Date | DATS | 8 | 0 | — | ENDDA |
|  | `KUGNR` | Approval Number for Reduced Hours/Seasonal Reduced Hours | CHAR | 15 | 0 | — | KUGNR |
|  | `BTRNR` | Company Number for Reduced Hours/Seasonal Reduced Hours | CHAR | 8 | 0 | — | KUBNR |
|  | `TRKUG` | Reference Number for Transfer RHC | CHAR | 1 | 0 | — | P01_KUG_TRANSFER_KUG |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
