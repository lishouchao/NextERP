# VBWF01 — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table VBWF01.

- **字段总数**: 12
- **主键字段**: 2
- **所属模块**: SD 销售与分销
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `WFVAR` | Workflow Variant | CHAR | 4 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `WFVAR` | Workflow Variant | CHAR | 4 | 0 | — | WFVAR |
|  | `XWFBU` | Release via Workflow When Posting | CHAR | 1 | 0 | — | XWFBU |
|  | `HWBWF` | Amnt from Which a Release Approval Procedure Is to Run | CURR | 23 | 2 | — | HWBWF |
|  | `WAERS` | Currency Key | CUKY | 5 | 0 | TCURC | WAERS |
|  | `SUBNR` | Account Assignment Approval Subworkflow | CHAR | 14 | 0 | — | SUBN2 |
|  | `VARBT` | Amount Release Variant | CHAR | 3 | 0 | — | VARBT |
|  | `VARGS` | Full Release Variant | CHAR | 3 | 0 | — | VARGS |
|  | `XWFZG` | Release Items for Payment | CHAR | 1 | 0 | — | XWFZG |
|  | `HWZWF` | Amount from Which a Release for Payment Is to Be Carried Out | CURR | 23 | 2 | — | HWZWF |
|  | `VARZF` | Payment Release Variant | CHAR | 3 | 0 | — | VARZF |
|  | `XERRL` | Release by Creator Permitted? | CHAR | 1 | 0 | — | XERRL |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `TCURC` | `WAERS` |
