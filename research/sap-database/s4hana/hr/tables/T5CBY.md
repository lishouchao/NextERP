# T5CBY — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T5CBY.

- **字段总数**: 6
- **主键字段**: 2
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MOLGA` | HCM Localization | CHAR | 2 |
| 2 | `APPLI` | Subapplication code | CHAR | 2 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MOLGA` | HCM Localization | CHAR | 2 | 0 | T500L | MOLGA |
| 🔑 | `APPLI` | Subapplication code | CHAR | 2 | 0 | — | P02_APPLI |
|  | `DEBUG` | HR-CH: Debugger transaction for processing context | CHAR | 20 | 0 | TSTC | P02_DEBUG |
|  | `PLCHK` | HR-CH: PC schedule - check function module | CHAR | 30 | 0 | TFDIR | P02_PLCHK |
|  | `DFABG` | HR-CH: Default application area for processing context | CHAR | 20 | 0 | T100A | P02_DFABG |
|  | `VSPAR` | HR-CH: Transaction for PC parameter maint. in PC context | CHAR | 20 | 0 | TSTC | P02_VSPTA |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `TSTC` | `DEBUG`, `VSPAR` |
| `T100A` | `DFABG` |
| `T500L` | `MOLGA` |
| `TFDIR` | `PLCHK` |
