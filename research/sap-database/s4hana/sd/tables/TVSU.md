# TVSU — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table TVSU.

- **字段总数**: 8
- **主键字段**: 2
- **所属模块**: SD 销售与分销
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `SUGRD` | Reason for material substitution | CHAR | 4 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `SUGRD` | Reason for material substitution | CHAR | 4 | 0 | — | SUGRD |
|  | `SUDRU` | Original entry will be printed | CHAR | 1 | 0 | — | SUDRU |
|  | `SUDIA` | Display a warning before material is substituted | CHAR | 1 | 0 | — | SUDIA |
|  | `SUVFP` | Substitution dependent on the availability check | CHAR | 1 | 0 | — | SUVFP |
|  | `SUBAR` | Substitution strategy | CHAR | 1 | 0 | — | SUBAR |
|  | `SUERG` | Outcome of substitution | CHAR | 1 | 0 | — | SUERG |
|  | `SUTYP` | Substitution category | CHAR | 1 | 0 | — | SUTYP |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
