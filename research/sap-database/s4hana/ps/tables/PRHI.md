# PRHI — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table PRHI.

- **字段总数**: 7
- **主键字段**: 2
- **所属模块**: PS 项目系统
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `POSNR` | WBS Element | NUMC | 8 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `POSNR` | WBS Element | NUMC | 8 | 0 | PRPS | PS_POSNR |
|  | `PSPHI` | Current number of the appropriate project | NUMC | 8 | 0 | PROJ | PS_PSPHI |
|  | `UP` | Number of the superior WBS element | NUMC | 8 | 0 | PRPS | PS_PHIUP |
|  | `DOWN` | Number of the 1. subordinate WBS element | NUMC | 8 | 0 | PRPS | PS_PHIDO |
|  | `LEFT` | Number of the left adjacent position in WBS | NUMC | 8 | 0 | PRPS | PS_PHILE |
|  | `RIGHT` | Number of the right adjacent position in WBS | NUMC | 8 | 0 | PRPS | PS_PHIRI |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `PRPS` | `POSNR`, `UP`, `DOWN`, `LEFT`, `RIGHT` |
| `PROJ` | `PSPHI` |
| `T000` | `MANDT` |
