# T5C2K — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T5C2K.

- **字段总数**: 9
- **主键字段**: 3
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `KANTO` | Tax canton | CHAR | 2 |
| 3 | `QSTAB` | Withholding Tax Scale | CHAR | 6 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `KANTO` | Tax canton | CHAR | 2 | 0 | T5C2F | P02_CQKAN |
| 🔑 | `QSTAB` | Withholding Tax Scale | CHAR | 6 | 0 | — | P02_CQTAB |
|  | `LSVAR` | Processing variants | CHAR | 2 | 0 | — | P02_LSVAR |
|  | `DATEI` | File description | CHAR | 6 | 0 | — | P02_DATEI |
|  | `FOLGE` | Sequential number | NUMC | 1 | 0 | — | P02_FOLGE |
|  | `SPALT` | Column number | NUMC | 2 | 0 | — | P02_SPALT |
|  | `QSTBT` | WhT pay scale indicator BWA | CHAR | 10 | 0 | — | P02_QSTBT |
|  | `QSTBG` | WhT sex BWA | CHAR | 1 | 0 | — | P02_QSTBG |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T5C2F` | `KANTO` |
