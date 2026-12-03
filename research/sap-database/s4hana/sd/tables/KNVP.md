# KNVP — SAP S/4HANA 表结构

> SAP table KNVP has 7 primary key fields: MANDT,KUNNR,VKORG,VTWEG,SPART,PARVW,PARZA.

- **字段总数**: 14
- **主键字段**: 7
- **所属模块**: SD 销售与分销
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `KUNNR` | Customer Number | CHAR | 10 |
| 3 | `VKORG` | Sales Organization | CHAR | 4 |
| 4 | `VTWEG` | Distribution Channel | CHAR | 2 |
| 5 | `SPART` | Division | CHAR | 2 |
| 6 | `PARVW` | Partner Function | CHAR | 2 |
| 7 | `PARZA` | Partner counter | NUMC | 3 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `KUNNR` | Customer Number | CHAR | 10 | 0 | KNA1 | KUNNR |
| 🔑 | `VKORG` | Sales Organization | CHAR | 4 | 0 | TVKO | VKORG |
| 🔑 | `VTWEG` | Distribution Channel | CHAR | 2 | 0 | TVTW | VTWEG |
| 🔑 | `SPART` | Division | CHAR | 2 | 0 | TSPA | SPART |
| 🔑 | `PARVW` | Partner Function | CHAR | 2 | 0 | TPAR | PARVW |
| 🔑 | `PARZA` | Partner counter | NUMC | 3 | 0 | — | PARZA |
|  | `KUNN2` | Customer number of business partner | CHAR | 10 | 0 | KNA1 | KUNN2 |
|  | `LIFNR` | Account Number of Supplier | CHAR | 10 | 0 | LFA1 | LIFNR |
|  | `PERNR` | Personnel Number | NUMC | 8 | 0 | — | PERNR_D |
|  | `PARNR` | Number of Contact Person | NUMC | 10 | 0 | — | PARNR |
|  | `KNREF` | Customer description of partner (plant, storage location) | CHAR | 30 | 0 | — | KNREF |
|  | `DEFPA` | Default Partner | CHAR | 1 | 0 | — | DEFPA |
|  | `ADRNR` | Business Partner Address Number (from BUT020) | CHAR | 10 | 0 | BUT020 | BU_ADDRNUM |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `KNA1` | `KUNNR`, `KUNN2` |
| `BUT020` | `ADRNR` |
| `LFA1` | `LIFNR` |
| `T000` | `MANDT` |
| `TPAR` | `PARVW` |
| `TSPA` | `SPART` |
| `TVKO` | `VKORG` |
| `TVTW` | `VTWEG` |
