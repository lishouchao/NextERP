# TVDSS — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table TVDSS.

- **字段总数**: 12
- **主键字段**: 2
- **所属模块**: SD 销售与分销
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `PMODE` | Business Admin. Transaction in which Split is to Take Place | CHAR | 4 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `PMODE` | Business Admin. Transaction in which Split is to Take Place | CHAR | 4 | 0 | — | LEDSPD_PMODE |
|  | `SMART_RES` | Group Type for Delivery Groups: Split Result | CHAR | 1 | 0 | TVSA | LEDSPD_SMART_RES |
|  | `SMART_CMP` | Group Type for Delivery Groups: Split Remainder | CHAR | 1 | 0 | TVSA | LEDSPD_SMART_CMP |
|  | `WM_RESULT` | Include Deliveries in Split Result in WM Groups | CHAR | 1 | 0 | — | LEDSPD_WM_RESULT |
|  | `WM_COMPLT` | Include Delivery in Split Remainder in WM Groups | CHAR | 1 | 0 | — | LEDSPD_WM_COMPLT |
|  | `TR_RESULT` | Include/Leave Deliveries in Split Result in Shipment | CHAR | 1 | 0 | — | LEDSPD_TR_RESULT |
|  | `TR_COMPLT` | Include/Leave Split Remainder in Shipment | CHAR | 1 | 0 | — | LEDSPD_TR_COMPLT |
|  | `NO_EMPTY_COMPLT` | If Split Results Same as Original Delivery, Then No Split | CHAR | 1 | 0 | — | LEDSPD_NO_EMPTY_COMPLT |
|  | `NO_SHIPM_CHAINS` | Multiple Packing Not Activated in a Transportation Chain | CHAR | 1 | 0 | — | LEDSPD_NO_SHIPM_CHAINS |
|  | `PLAN_PACK` | HUs That Are Not Packed In Other HUs Have Planning Attribute | CHAR | 2 | 0 | — | LEDSPD_PLAN_PACK |
|  | `VSTEL` | Shipping Point for Outputs and Delivery Split Log | CHAR | 4 | 0 | TVST | LEDSPD_VSTEL |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `TVSA` | `SMART_RES`, `SMART_CMP` |
| `T000` | `MANDT` |
| `TVST` | `VSTEL` |
