# CKPH — SAP ECC 表结构

- **字段总数**: 37
- **所属模块**: ECC fi-co
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `KSTRG` | Cost Object | KSTRG | — | CHAR | 12 | 0 |
| `DATBI` | Valid To Date | DATBI | — | DATS | 8 | 0 |
| `DATAB` | Valid-From Date | DATAB | — | DATS | 8 | 0 |
| `KOKRS` | Controlling Area | KOKRS | TKA01 | CHAR | 4 | 0 |
| `BUKRS` | Company Code | BUKRS | T001 | CHAR | 4 | 0 |
| `WERKS` | Plant | WERKS_D | T001W | CHAR | 4 | 0 |
| `GSBER` | Business Area | GSBER | TGSB | CHAR | 4 | 0 |
| `FUNC_AREA` | Functional Area | FKBER | TFKB | CHAR | 16 | 0 |
| `OBJNR` | Object number | J_OBJNR | ONR00 | CHAR | 22 | 0 |
| `UEKTR` | CO-PC: Higher-level cost object | CO_UKSTR | — | CHAR | 12 | 0 |
| `KTRTY` | Cost object type | KK_KTRTYP | — | NUMC | 2 | 0 |
| `VAKTR` | Person Responsible for Cost Object | KK_VAKTR | — | CHAR | 20 | 0 |
| `LTEXT` | Indicator: Text exists | KTR_LTEXT | — | CHAR | 1 | 0 |
| `ERNAM` | Created by | KTR_ERNAM | — | CHAR | 12 | 0 |
| `ERDAT` | Created on | KTR_ERDAT | — | DATS | 8 | 0 |
| `AENAM` | Last changed by | KTR_AENAM | — | CHAR | 12 | 0 |
| `AEDAT` | Changed on | KTR_AEDAT | — | DATS | 8 | 0 |
| `KSTAT` | Cost Object Status | KK_KSTAT | — | NUMC | 2 | 0 |
| `STDAT` | Date of last status change | KK_STDAT | — | DATS | 8 | 0 |
| `LOEKZ` | Deletion Flag | KTR_LOEKZ | — | CHAR | 1 | 0 |
| `OBJWR` | Currency Key | OWAER | TCURC | CUKY | 5 | 0 |
| `KVEWE` | Usage of the condition table | KVEWE | T681V | CHAR | 1 | 0 |
| `KAPPL` | Application | KAPPL | T681A | CHAR | 2 | 0 |
| `KALSM` | Costing sheet | KTR_KALSM | T683 | CHAR | 6 | 0 |
| `ZSCHL` | Overhead key | KTR_ZSCHL | — | CHAR | 6 | 0 |
| `AWOBA` | Variances: Object Type | AWOBA | — | CHAR | 2 | 0 |
| `AWSLS` | Variance Key | AWSLS | TKV01 | CHAR | 6 | 0 |
| `FCPMG` | Distribution Key | SPRED | T821S | CHAR | 4 | 0 |
| `PRCTR` | Profit Center | PRCTR | — | CHAR | 10 | 0 |
| `SAPRL` | Release the document as it was last saved | KK_SAPRL | — | CHAR | 4 | 0 |
| `KTRAT` | Cost Object Category | KK_KTRART | — | CHAR | 4 | 0 |
| `KALNR` | Cost Estimate Number for Cost Est. w/o Qty Structure | CK_KALNR | — | NUMC | 12 | 0 |
| `KLVAR` | Costing Variant | CK_KLVAR | TCK03 | CHAR | 4 | 0 |
| `LOEKENNZ` | Deletion Indicator | KTR_LOEKNZ | — | CHAR | 1 | 0 |
| `KTRZB` | Indicator for Time Base of Cost Object | KK_KTRZB | — | CHAR | 1 | 0 |
| `FERC_IND` | Regulatory indicator | FE_IND | FERC_C7 | CHAR | 4 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `FERC_C7` | `FERC_IND` |
| `ONR00` | `OBJNR` |
| `T000` | `MANDT` |
| `T001` | `BUKRS` |
| `T001W` | `WERKS` |
| `T681A` | `KAPPL` |
| `T681V` | `KVEWE` |
| `T683` | `KALSM` |
| `T821S` | `FCPMG` |
| `TCK03` | `KLVAR` |
| `TCURC` | `OBJWR` |
| `TFKB` | `FUNC_AREA` |
| `TGSB` | `GSBER` |
| `TKA01` | `KOKRS` |
| `TKV01` | `AWSLS` |
