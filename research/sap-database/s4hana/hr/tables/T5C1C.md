# T5C1C — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T5C1C.

- **字段总数**: 10
- **主键字段**: 2
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `KASSE` | Pension fund | CHAR | 2 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `KASSE` | Pension fund | CHAR | 2 | 0 | — | BVSCH |
|  | `PKART` | Fund Cat. | CHAR | 1 | 0 | — | P02_BVAR |
|  | `RALTM` | No longer used | NUMC | 2 | 0 | — | RALTM |
|  | `RALTF` | No longer used | NUMC | 2 | 0 | — | RALTF |
|  | `FORMA` | Age calculation formula | CHAR | 1 | 0 | — | P02_BVFA |
|  | `REVAR` | Calculation Variant | CHAR | 2 | 0 | — | P02_REVA |
|  | `FIMOD` | Financing model | CHAR | 1 | 0 | — | P02_FIMO |
|  | `KONTF` | Account management | CHAR | 1 | 0 | — | KONTF |
|  | `APPLI` | Subapplication | CHAR | 4 | 0 | T5CR0 | P_APPL |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T5CR0` | `APPLI` |
