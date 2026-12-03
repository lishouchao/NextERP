# TVTR — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table TVTR.

- **字段总数**: 8
- **主键字段**: 2
- **所属模块**: SD 销售与分销
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `VKTRA` | Mode of Transport | CHAR | 2 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `VKTRA` | Mode of Transport | CHAR | 2 | 0 | — | VKTRA |
|  | `VKTRT` | Dangerous Goods - Mode-of-Transport Category | NUMC | 2 | 0 | THM151 | THME_MOT |
|  | `TRMODCAT` | Transportation Mode Category (TM specific) | CHAR | 1 | 0 | — | /SAPAPO/TRMODCAT |
|  | `MAIN_CARRIAGE` | Main Carriage | CHAR | 1 | 0 | — | /SAPAPO/TRMOD_MAIN_CARRIAGE |
|  | `DIST_EMISSION_FACTOR` | Sustainability Factor | CHAR | 10 | 0 | — | /SCMB/DE_DIST_EMISSION_FACTOR |
|  | `DEFAULT_MTR` | Means of Transport | CHAR | 10 | 0 | /SAPAPO/TRTYPE | /SAPAPO/TR_TRATY |
|  | `OIJMTI` | OIL-TSW: TSW mode of transport indicator | CHAR | 1 | 0 | — | OIJ_TSWMTI |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `/SAPAPO/TRTYPE` | `DEFAULT_MTR` |
| `T000` | `MANDT` |
| `THM151` | `VKTRT` |
