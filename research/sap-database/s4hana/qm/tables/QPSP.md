# QPSP — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table QPSP.

- **字段总数**: 7
- **主键字段**: 2
- **所属模块**: QM L2
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `SPCKRIT` | SPC Criterion | CHAR | 3 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `SPCKRIT` | SPC Criterion | CHAR | 3 | 0 | — | QSPCKRIT |
|  | `FUNCTION` | Name of Function Module | CHAR | 30 | 0 | TFDIR | QFBNAME |
|  | `AP_PLANV` | Key for task list usage | CHAR | 3 | 0 | TC23 | AP_PLANV |
|  | `KZRASTER` | Control Chart Assignment for Each Inspection Point | CHAR | 1 | 0 | — | QQRKKZRAST |
|  | `ANAME` | Name of Person Who Changed Object | CHAR | 12 | 0 | — | AENAM |
|  | `ADATUM` | Last Changed On | DATS | 8 | 0 | — | AEDAT |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `TC23` | `AP_PLANV` |
| `TFDIR` | `FUNCTION` |
