# VBUP — SAP ECC 表结构

- **字段总数**: 53
- **所属模块**: ECC sd
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `VBELN` | Sales and Distribution Document Number | VBELN | VBUK | CHAR | 10 | 0 |
| `POSNR` | Item number of the SD document | POSNR | — | NUMC | 6 | 0 |
| `RFSTA` | Reference status | RFSTA | — | CHAR | 1 | 0 |
| `RFGSA` | Overall status of reference | RFGSA | — | CHAR | 1 | 0 |
| `BESTA` | Confirmation Status of Document Item | BESTA | — | CHAR | 1 | 0 |
| `LFSTA` | Delivery status | LFSTA | — | CHAR | 1 | 0 |
| `LFGSA` | Overall delivery status of the item | LFGSA | — | CHAR | 1 | 0 |
| `WBSTA` | Goods movement status | WBSTA | — | CHAR | 1 | 0 |
| `FKSTA` | Billing status of delivery-related billing documents | FKSTA | — | CHAR | 1 | 0 |
| `FKSAA` | Billing Status for Order-Related Billing Documents | FKSAA | — | CHAR | 1 | 0 |
| `ABSTA` | Rejection status for SD item | ABSTA_VB | — | CHAR | 1 | 0 |
| `GBSTA` | Overall processing status of the SD document item | GBSTA | — | CHAR | 1 | 0 |
| `KOSTA` | Picking status/Putaway status | KOSTA | — | CHAR | 1 | 0 |
| `LVSTA` | Status of warehouse management activities | LVSTA | — | CHAR | 1 | 0 |
| `UVALL` | General Incompletion Status of Item | UVALL_UP | — | CHAR | 1 | 0 |
| `UVVLK` | Incompletion status of the item with regard to delivery | UVVLK_UP | — | CHAR | 1 | 0 |
| `UVFAK` | Item Incompletion Status with Respect to Billing | UVFAK_UP | — | CHAR | 1 | 0 |
| `UVPRS` | Pricing for item is incomplete | UVPRS_UP | — | CHAR | 1 | 0 |
| `FKIVP` | Intercompany Billing Status | FKIVP | — | CHAR | 1 | 0 |
| `UVP01` | Customer reserves 1: Item status | UVP01 | — | CHAR | 1 | 0 |
| `UVP02` | Customer reserves 2: Item status | UVP02 | — | CHAR | 1 | 0 |
| `UVP03` | Item reserves 3: Item status | UVP03 | — | CHAR | 1 | 0 |
| `UVP04` | Item reserves 4: Item status | UVP04 | — | CHAR | 1 | 0 |
| `UVP05` | Customer reserves 5: Item status | UVP05 | — | CHAR | 1 | 0 |
| `PKSTA` | Packing status of item | PKSTA | — | CHAR | 1 | 0 |
| `KOQUA` | Confirmation status of picking/putaway | KOQUA | — | CHAR | 1 | 0 |
| `COSTA` | Confirmation status for ALE | COSTA_D | — | CHAR | 1 | 0 |
| `CMPPI` | Status of credit check against financial document | CMPSI | — | CHAR | 1 | 0 |
| `CMPPJ` | Status of credit check against export credit insurance | CMPSJ | — | CHAR | 1 | 0 |
| `UVPIK` | Incomplete status of item for picking/putaway | UVPIP_UP | — | CHAR | 1 | 0 |
| `UVPAK` | Incomplete status of item for packaging | UVPAP_UP | — | CHAR | 1 | 0 |
| `UVWAK` | Incomplete status of item regarding goods issue | UVWAP_UP | — | CHAR | 1 | 0 |
| `DCSTA` | Delay status | DCSTA | — | CHAR | 1 | 0 |
| `RRSTA` | Revenue determination status | RR_STATUS | — | CHAR | 1 | 0 |
| `VLSTP` | Decentralized whse processing | VLSTP | — | CHAR | 1 | 0 |
| `FSSTA` | Billing block status for items | FSSTA | — | CHAR | 1 | 0 |
| `LSSTA` | Delivery block status for item | LSSTA | — | CHAR | 1 | 0 |
| `PDSTA` | POD status on item level | PDSTA | — | CHAR | 1 | 0 |
| `MANEK` | Manual Completion of Contract | MANEK | — | CHAR | 1 | 0 |
| `HDALL` | Inbound Delivery Item Not Yet Complete (on Hold) | /SPE/INB_HDALL_ITM | — | CHAR | 1 | 0 |
| `LTSPS` | Indicator : stockable type switched into standard product | /SAPHT/SW_LTSPS | — | CHAR | 1 | 0 |
| `MILL_VS_VSSTA` | Status of sales order item | MILL_VS_VSSTA | — | CHAR | 1 | 0 |
| `OIFINAL` | Final Delivery Indicator | OID_FINAL | — | CHAR | 1 | 0 |
| `OIINVCST1` | Status of invoice cycle 1 | OIA_INVCS1 | — | CHAR | 1 | 0 |
| `OIINVCST2` | Status of invoice cycle 2 | OIA_INVCS2 | — | CHAR | 1 | 0 |
| `OIINVCST3` | Status of invoice cycle 3 | OIA_INVCS3 | — | CHAR | 1 | 0 |
| `OIINVCST4` | Status of invoice cycle 4 | OIA_INVCS4 | — | CHAR | 1 | 0 |
| `OIINVCST5` | Status of invoice cycle 5 | OIA_INVCS5 | — | CHAR | 1 | 0 |
| `OIINVCST6` | Status of invoice cycle 6 | OIA_INVCS6 | — | CHAR | 1 | 0 |
| `OIINVCST7` | Status of invoice cycle 7 | OIA_INVCS7 | — | CHAR | 1 | 0 |
| `OIINVCST8` | Status of invoice cycle 8 | OIA_INVCS8 | — | CHAR | 1 | 0 |
| `OIINVCST9` | Status of invoice cycle 9 | OIA_INVCS9 | — | CHAR | 1 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `VBUK` | `VBELN` |
