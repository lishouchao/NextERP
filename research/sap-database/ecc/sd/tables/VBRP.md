# VBRP — SAP ECC 表结构

- **字段总数**: 53
- **所属模块**: ECC sd
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `VBELN` | Billing Document | VBELN_VF | VBUK | CHAR | 10 | 0 |
| `POSNR` | Billing item | POSNR_VF | VBUP | NUMC | 6 | 0 |
| `UEPOS` | Higher-level item in bill of material structures | UEPOS | VBUP | NUMC | 6 | 0 |
| `FKIMG` | Actual Invoiced Quantity | FKIMG | — | QUAN | 13 | 3 |
| `VRKME` | Sales unit | VRKME | T006 | UNIT | 3 | 0 |
| `UMVKZ` | Numerator (factor) for conversion of sales quantity into SKU | UMVKZ | — | DEC | 5 | 0 |
| `UMVKN` | Denominator (Divisor) for Conversion of Sales Qty into SKU | UMVKN | — | DEC | 5 | 0 |
| `MEINS` | Base Unit of Measure | MEINS | T006 | UNIT | 3 | 0 |
| `SMENG` | Scale quantity in base unit of measure | SMENG | — | QUAN | 13 | 3 |
| `FKLMG` | Billing quantity in stockkeeping unit | FKLMG | — | QUAN | 13 | 3 |
| `LMENG` | Required quantity for mat.management in stockkeeping units | LMENG | — | QUAN | 13 | 3 |
| `NTGEW` | Net weight | NTGEW_15 | — | QUAN | 15 | 3 |
| `BRGEW` | Gross weight | BRGEW_15 | — | QUAN | 15 | 3 |
| `GEWEI` | Weight Unit | GEWEI | T006 | UNIT | 3 | 0 |
| `VOLUM` | Volume | VOLUM_15 | — | QUAN | 15 | 3 |
| `VOLEH` | Volume unit | VOLEH | T006 | UNIT | 3 | 0 |
| `GSBER` | Business Area | GSBER | TGSB | CHAR | 4 | 0 |
| `PRSDT` | Date for pricing and exchange rate | PRSDT | — | DATS | 8 | 0 |
| `FBUDA` | Date on which services rendered | FBUDA | — | DATS | 8 | 0 |
| `KURSK` | Exchange Rate for Price Determination | KURSK | — | DEC | 9 | 5 |
| `NETWR` | Net value of the billing item in document currency | NETWR_FP | — | CURR | 15 | 2 |
| `VBELV` | Originating document | VBELV | VBUK | CHAR | 10 | 0 |
| `POSNV` | Originating item | POSNV | VBUP | NUMC | 6 | 0 |
| `VGBEL` | Document number of the reference document | VGBEL | VBUK | CHAR | 10 | 0 |
| `VGPOS` | Item number of the reference item | VGPOS | VBUP | NUMC | 6 | 0 |
| `VGTYP` | Document category of preceding SD document | VBTYP_V | — | CHAR | 1 | 0 |
| `AUBEL` | Sales Document | VBELN_VA | VBUK | CHAR | 10 | 0 |
| `AUPOS` | Sales Document Item | POSNR_VA | VBUP | NUMC | 6 | 0 |
| `AUREF` | Sales document was created from reference | AUREF | — | CHAR | 1 | 0 |
| `MATNR` | Material Number | MATNR | MARA | CHAR | 18 | 0 |
| `ARKTX` | Short text for sales order item | ARKTX | — | CHAR | 40 | 0 |
| `PMATN` | Pricing Reference Material | PMATN | MARA | CHAR | 18 | 0 |
| `CHARG` | Batch Number | CHARG_D | MCHA | CHAR | 10 | 0 |
| `MATKL` | Material Group | MATKL | T023 | CHAR | 9 | 0 |
| `PSTYV` | Sales document item category | PSTYV | — | CHAR | 4 | 0 |
| `POSAR` | Item type | POSAR | — | CHAR | 1 | 0 |
| `PRODH` | Product hierarchy | PRODH_D | T179 | CHAR | 18 | 0 |
| `VSTEL` | Shipping Point/Receiving Point | VSTEL | TVST | CHAR | 4 | 0 |
| `ATPKZ` | Replacement part | ATPKZ | — | CHAR | 1 | 0 |
| `SPART` | Division | SPART | TSPA | CHAR | 2 | 0 |
| `POSPA` | Item number in the partner segment | POSPA | VBUP | NUMC | 6 | 0 |
| `WERKS` | Plant | WERKS_D | T001W | CHAR | 4 | 0 |
| `ALAND` | Departure country (country from which the goods are sent) | ALAND | T005 | CHAR | 3 | 0 |
| `WKREG` | Region in which plant is located | WKREG | T005S | CHAR | 3 | 0 |
| `WKCOU` | County in which plant is located | WKCOU | — | CHAR | 3 | 0 |
| `WKCTY` | City in which plant is located | WKCTY | — | CHAR | 4 | 0 |
| `TAXM1` | Tax classification material | TAXM1 | — | CHAR | 1 | 0 |
| `TAXM2` | Tax classification 2 for material | TAXM2 | — | CHAR | 1 | 0 |
| `TAXM3` | Tax classification 3 for material | TAXM3 | — | CHAR | 1 | 0 |
| `TAXM4` | Tax Classification 4 Material | TAXM4 | — | CHAR | 1 | 0 |
| `TAXM5` | Tax classification 5 for material | TAXM5 | — | CHAR | 1 | 0 |
| `TAXM6` | Tax classification 6 for material | TAXM6 | — | CHAR | 1 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `VBUP` | `POSNR`, `UEPOS`, `POSNV`, `VGPOS`, `AUPOS`, `POSPA` |
| `T006` | `VRKME`, `MEINS`, `GEWEI`, `VOLEH` |
| `VBUK` | `VBELN`, `VBELV`, `VGBEL`, `AUBEL` |
| `MARA` | `MATNR`, `PMATN` |
| `MCHA` | `CHARG` |
| `T000` | `MANDT` |
| `T001W` | `WERKS` |
| `T005` | `ALAND` |
| `T005S` | `WKREG` |
| `T023` | `MATKL` |
| `T179` | `PRODH` |
| `TGSB` | `GSBER` |
| `TSPA` | `SPART` |
| `TVST` | `VSTEL` |
