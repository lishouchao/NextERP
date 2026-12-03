# CKPH — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table CKPH.

- **字段总数**: 37
- **主键字段**: 3
- **所属模块**: FI/CO 财务会计与管理会计
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `KSTRG` | Cost Object | CHAR | 12 |
| 3 | `DATBI` | Valid To Date | DATS | 8 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `KSTRG` | Cost Object | CHAR | 12 | 0 | — | KSTRG |
| 🔑 | `DATBI` | Valid To Date | DATS | 8 | 0 | — | DATBI |
|  | `DATAB` | Valid-From Date | DATS | 8 | 0 | — | DATAB |
|  | `KOKRS` | Controlling Area | CHAR | 4 | 0 | TKA01 | KOKRS |
|  | `BUKRS` | Company Code | CHAR | 4 | 0 | T001 | BUKRS |
|  | `WERKS` | Plant | CHAR | 4 | 0 | T001W | WERKS_D |
|  | `GSBER` | Business Area | CHAR | 4 | 0 | TGSB | GSBER |
|  | `FUNC_AREA` | Functional Area | CHAR | 16 | 0 | TFKB | FKBER |
|  | `OBJNR` | Object number | CHAR | 22 | 0 | ONR00 | J_OBJNR |
|  | `UEKTR` | CO-PC: Higher-level cost object | CHAR | 12 | 0 | * | CO_UKSTR |
|  | `KTRTY` | Cost object type | NUMC | 2 | 0 | — | KK_KTRTYP |
|  | `VAKTR` | Person Responsible for Cost Object | CHAR | 20 | 0 | — | KK_VAKTR |
|  | `LTEXT` | Indicator: Text exists | CHAR | 1 | 0 | — | KTR_LTEXT |
|  | `ERNAM` | Created by | CHAR | 12 | 0 | — | KTR_ERNAM |
|  | `ERDAT` | Created on | DATS | 8 | 0 | — | KTR_ERDAT |
|  | `AENAM` | Last changed by | CHAR | 12 | 0 | — | KTR_AENAM |
|  | `AEDAT` | Changed on | DATS | 8 | 0 | — | KTR_AEDAT |
|  | `KSTAT` | Cost Object Status | NUMC | 2 | 0 | — | KK_KSTAT |
|  | `STDAT` | Date of last status change | DATS | 8 | 0 | — | KK_STDAT |
|  | `LOEKZ` | Deletion Flag | CHAR | 1 | 0 | — | KTR_LOEKZ |
|  | `OBJWR` | Currency Key | CUKY | 5 | 0 | TCURC | OWAER |
|  | `KVEWE` | Usage of the condition table | CHAR | 1 | 0 | T681V | KVEWE |
|  | `KAPPL` | Application | CHAR | 2 | 0 | T681A | KAPPL |
|  | `KALSM` | Costing sheet | CHAR | 6 | 0 | T683 | KTR_KALSM |
|  | `ZSCHL` | Overhead key | CHAR | 6 | 0 | — | KTR_ZSCHL |
|  | `AWOBA` | Variances: Object Type | CHAR | 2 | 0 | * | AWOBA |
|  | `AWSLS` | Variance Key | CHAR | 6 | 0 | TKV01 | AWSLS |
|  | `FCPMG` | Distribution Key | CHAR | 4 | 0 | T821S | SPRED |
|  | `PRCTR` | Profit Center | CHAR | 10 | 0 | * | PRCTR |
|  | `SAPRL` | Release the document as it was last saved | CHAR | 4 | 0 | — | KK_SAPRL |
|  | `KTRAT` | Cost Object Category | CHAR | 4 | 0 | * | KK_KTRART |
|  | `KALNR` | Cost Estimate Number for Cost Est. w/o Qty Structure | NUMC | 12 | 0 | * | CK_KALNR |
|  | `KLVAR` | Costing Variant | CHAR | 4 | 0 | TCK03 | CK_KLVAR |
|  | `LOEKENNZ` | Deletion Indicator | CHAR | 1 | 0 | — | KTR_LOEKNZ |
|  | `KTRZB` | Indicator for Time Base of Cost Object | CHAR | 1 | 0 | — | KK_KTRZB |
|  | `FERC_IND` | Regulatory indicator | CHAR | 4 | 0 | FERC_C7 | FE_IND |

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
