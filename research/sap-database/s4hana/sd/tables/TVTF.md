# TVTF — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table TVTF.

- **字段总数**: 7
- **主键字段**: 2
- **所属模块**: SD 销售与分销
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `FKART` | Shipment cost type | CHAR | 4 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `FKART` | Shipment cost type | CHAR | 4 | 0 | — | FKART_T |
|  | `VBTYP` | SD Document Category | CHAR | 4 | 0 | — | VBTYPL |
|  | `NUMKI` | Number Range of Internal Number Assignment | CHAR | 2 | 0 | — | NUMKI |
|  | `NUMKE` | Number Range of External Number Assignment | CHAR | 2 | 0 | — | NUMKE |
|  | `KOPGR` | Screen sequence group in doc. header | CHAR | 4 | 0 | — | KOPGR |
|  | `STTRG` | Necessary overall status of shipment for shipment costs | CHAR | 1 | 0 | — | VF_STTRG |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
