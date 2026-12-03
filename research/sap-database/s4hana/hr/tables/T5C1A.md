# T5C1A — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T5C1A.

- **字段总数**: 14
- **主键字段**: 2
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `AHVPF` | AHV/UI obligation | CHAR | 1 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `AHVPF` | AHV/UI obligation | CHAR | 1 | 0 | — | AHVPF |
|  | `AHPFJ` | AHV/EO/ALV/IV liability | NUMC | 1 | 0 | — | P02_AHPF |
|  | `AHPFE` | AHV/EO/ALV/IV liability | NUMC | 1 | 0 | — | P02_AHPF |
|  | `AHPFR` | AHV/EO/IV liability - pensioner | NUMC | 1 | 0 | — | P02_AHPR |
|  | `IVPFJ` | AHV/EO/ALV/IV liability | NUMC | 1 | 0 | — | P02_AHPF |
|  | `IVPFE` | AHV/EO/ALV/IV liability | NUMC | 1 | 0 | — | P02_AHPF |
|  | `IVPFR` | AHV/EO/IV liability - pensioner | NUMC | 1 | 0 | — | P02_AHPR |
|  | `EOPFJ` | AHV/EO/ALV/IV liability | NUMC | 1 | 0 | — | P02_AHPF |
|  | `EOPFE` | AHV/EO/ALV/IV liability | NUMC | 1 | 0 | — | P02_AHPF |
|  | `EOPFR` | AHV/EO/IV liability - pensioner | NUMC | 1 | 0 | — | P02_AHPR |
|  | `ALPFJ` | AHV/EO/ALV/IV liability | NUMC | 1 | 0 | — | P02_AHPF |
|  | `ALPFE` | AHV/EO/ALV/IV liability | NUMC | 1 | 0 | — | P02_AHPF |
|  | `ALPFR` | AHV/EO/ALV/IV liability | NUMC | 1 | 0 | — | P02_AHPF |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
