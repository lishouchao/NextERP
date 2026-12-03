# STXFADM — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table STXFADM.

- **字段总数**: 11
- **主键字段**: 1
- **所属模块**: PP L2
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `FORMNAME` | Smart Forms: Form Name | CHAR | 30 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `FORMNAME` | Smart Forms: Form Name | CHAR | 30 | 0 | — | TDSFNAME |
|  | `MASTERLANG` | Language Key | LANG | 1 | 0 | * | SPRAS |
|  | `DEVCLASS` | Package | CHAR | 30 | 0 | * | DEVCLASS |
|  | `VERSION` | Version | NUMC | 5 | 0 | — | TDVERSION |
|  | `FIRSTUSER` | Created by | CHAR | 12 | 0 | — | TDFUSER |
|  | `FIRSTDATE` | Date created | DATS | 8 | 0 | — | TDFDATE |
|  | `FIRSTTIME` | Time Created | TIMS | 6 | 0 | — | TDFTIME |
|  | `LASTUSER` | Last changed by | CHAR | 12 | 0 | — | TDLUSER |
|  | `LASTDATE` | Changed On | DATS | 8 | 0 | — | TDLDATE |
|  | `LASTTIME` | Last Changed At | TIMS | 6 | 0 | — | TDLTIME |
|  | `FORMTYPE` | SAP Smart Forms: Smart Form type | CHAR | 1 | 0 | — | TDSFTYPE |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
