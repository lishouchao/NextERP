# TVDSS — SAP ECC 表结构

- **字段总数**: 12
- **所属模块**: ECC sd
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `PMODE` | Business Admin. Transaction in which Split is to Take Place | LEDSPD_PMODE | — | CHAR | 4 | 0 |
| `SMART_RES` | Group Type for Delivery Groups: Split Result | LEDSPD_SMART_RES | TVSA | CHAR | 1 | 0 |
| `SMART_CMP` | Group Type for Delivery Groups: Split Remainder | LEDSPD_SMART_CMP | TVSA | CHAR | 1 | 0 |
| `WM_RESULT` | Include Deliveries in Split Result in WM Groups | LEDSPD_WM_RESULT | — | CHAR | 1 | 0 |
| `WM_COMPLT` | Include Delivery in Split Remainder in WM Groups | LEDSPD_WM_COMPLT | — | CHAR | 1 | 0 |
| `TR_RESULT` | Include/Leave Deliveries in Split Result in Shipment | LEDSPD_TR_RESULT | — | CHAR | 1 | 0 |
| `TR_COMPLT` | Include/Leave Split Remainder in Shipment | LEDSPD_TR_COMPLT | — | CHAR | 1 | 0 |
| `NO_EMPTY_COMPLT` | If Split Results Same as Original Delivery, Then No Split | LEDSPD_NO_EMPTY_COMPLT | — | CHAR | 1 | 0 |
| `NO_SHIPM_CHAINS` | Multiple Packing Not Activated in a Transportation Chain | LEDSPD_NO_SHIPM_CHAINS | — | CHAR | 1 | 0 |
| `PLAN_PACK` | HUs That Are Not Packed In Other HUs Have Planning Attribute | LEDSPD_PLAN_PACK | — | CHAR | 2 | 0 |
| `VSTEL` | Shipping Point for Outputs and Delivery Split Log | LEDSPD_VSTEL | TVST | CHAR | 4 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `TVSA` | `SMART_RES`, `SMART_CMP` |
| `T000` | `MANDT` |
| `TVST` | `VSTEL` |
