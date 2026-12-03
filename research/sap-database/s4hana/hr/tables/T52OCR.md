# T52OCR — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T52OCR.

- **字段总数**: 4
- **主键字段**: 2
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MOLGA` | HCM Localization | CHAR | 2 |
| 2 | `OCRSN` | Reason for Off-Cycle Payroll | CHAR | 4 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MOLGA` | HCM Localization | CHAR | 2 | 0 | T500L | MOLGA |
| 🔑 | `OCRSN` | Reason for Off-Cycle Payroll | CHAR | 4 | 0 | — | PAY_OCRSN |
|  | `OCCAT` | Category for off-cycle reason | CHAR | 2 | 0 | T52OCC | PAY_OCCAT |
|  | `OCBTC` | Off-cycle run only permitted in batch? | CHAR | 1 | 0 | — | PAY_OCBTC |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T500L` | `MOLGA` |
| `T52OCC` | `OCCAT` |
