# KAKO — SAP ECC 表结构

- **字段总数**: 76
- **所属模块**: ECC pp
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `KAPID` | Capacity ID | KAPID | — | NUMC | 8 | 0 |
| `AZMAX` | Number of individual capacities | KAPANZAHL | — | INT2 | 5 | 0 |
| `AZNOR` | Number of individual capacities | KAPANZAHL | — | INT2 | 5 | 0 |
| `BASNE` | Denominator of the base capacity | KAPBASNEN | — | DEC | 5 | 0 |
| `BASZL` | Numerator for base capacity | KAPBASZHL | — | DEC | 5 | 0 |
| `BEGZT` | Start time in seconds (internal) | KAPBEGZT | — | INT4 | 10 | 0 |
| `BRGRU` | Authorization Group | BRGRU | — | CHAR | 4 | 0 |
| `ENDZT` | Finish time in seconds (internal) | KAPENDZT | — | INT4 | 10 | 0 |
| `KALID` | Factory calendar ID | CR_WFCID | TFACD | CHAR | 2 | 0 |
| `KAPAR` | Capacity category | KAPART | TC26 | CHAR | 3 | 0 |
| `MEINS` | Base Unit of Measurement for Capacity | KAPBASIS | T006 | UNIT | 3 | 0 |
| `MOSID` | Grouping for Shift Definitions and Shift Sequences | SCHGRUP | TC39A | CHAR | 2 | 0 |
| `NAME` | Capacity name | KAPNAME | — | CHAR | 8 | 0 |
| `NGRAD` | Capacity utilization rate (percent) | NUTZGRAD | — | NUMC | 3 | 0 |
| `PAUSE` | Cumulative break time in seconds (internal) | KAPPAUSE | — | INT4 | 10 | 0 |
| `PLANR` | Capacity planner group | KAPPLANER | TC27 | CHAR | 3 | 0 |
| `POOLK` | Indicator for pooled capacity | KAP_KZPOOL | — | CHAR | 1 | 0 |
| `REFAN` | Denominator relationship: No. of indiv. capacities reference | KAPREFANZN | — | INT1 | 3 | 0 |
| `REFAZ` | Numerator relationships: No. of indiv. capacities reference | KAPREFANZZ | — | INT1 | 3 | 0 |
| `REFID` | Capacity ID | KAPID | KAKO | NUMC | 8 | 0 |
| `SUPPK` | Available capacity limits | KAP_SUPPLY | — | CHAR | 1 | 0 |
| `VERSA` | Active version of available capacity | KAPVERSAKT | TC36 | NUMC | 2 | 0 |
| `WERKS` | Plant | WERKS_D | T001W | CHAR | 4 | 0 |
| `KAPIE` | Capacity ID | KAPID | KAKO | NUMC | 8 | 0 |
| `KAPTER` | Indicator: Capacity relevant to finite scheduling | KAP_KZTER | — | CHAR | 1 | 0 |
| `KAPAVO` | Indicator: Several operations can use capacity | KAP_KZAVO | — | CHAR | 1 | 0 |
| `UEBERLAST` | Overload | UEBERLAST | — | NUMC | 3 | 0 |
| `KAPLPL` | Indicator: Capacity excluded from long-term planning | KAP_KZLPL | — | CHAR | 1 | 0 |
| `KAPEH` | Unit of measure of capacity | CR_KAPEH | T006 | UNIT | 3 | 0 |
| `MEHR` | Has individual capacities | KAP_MEHR | — | CHAR | 1 | 0 |
| `ANG_UNIT` | Unit for available capacity | KAPAZIT_VM_UNIT | — | UNIT | 3 | 0 |
| `ANG_MIN` | Minimum capacity in volume unit or unit of measure | KAPAZIT_VM_MIN | — | QUAN | 13 | 3 |
| `ANG_MAX` | Maximum capacity in volume unit or unit of measure | KAPAZIT_VM_MAX | — | QUAN | 13 | 3 |
| `TYPE` | Resource Type | CRES_RESOURCETYPE | — | NUMC | 2 | 0 |
| `RESTYPE` | Resource Category | CRES_RESOURCE_CATEGORY | — | CHAR | 1 | 0 |
| `CAPACITY_A` | Capacity of Bucket Resource | CRES_CAPACITYV1_DISP | — | QUAN | 13 | 3 |
| `CAPACITY_A_UNIT` | Unit of Measurement for the Capacity of a Bucket Resource | CRES_CAPACITYV_UNIT | — | UNIT | 3 | 0 |
| `NUM_OF_PERIODS` | Number of Periods to Which the Capacity Refers | CRES_NUM_OF_PERIODS | — | NUMC | 3 | 0 |
| `PERIOD` | Period Type | CRES_PERIOD | — | NUMC | 2 | 0 |
| `BUFFERTIME` | Resource-Dependent Time Buffer | CRES_BUFFERTIME | — | INT4 | 10 | 0 |
| `BUFFERTIME_UNIT` | Unit of Measurement for Time Buffer | CRES_BUFFERTIME_UNIT | — | UNIT | 3 | 0 |
| `IS_BOTTLENECK` | This Resource is a Bottleneck Resource | CRES_BOTTLENECK | — | CHAR | 1 | 0 |
| `UNDERLOAD` | Minimum Capacity Load for the Resource | CRES_UNDERLOAD | — | NUMC | 3 | 0 |
| `OVERLAP_BUCKETS` | Activities can Overlap into Another Period | CRES_OVERLAP_BUCKETS | — | CHAR | 1 | 0 |
| `START_ON_GRID` | Activities can Only Begin at the Start of the Bucket | CRES_START_ON_GRID | — | CHAR | 1 | 0 |
| `MIN_OVERLAP` | Maximum Overlap of Activities | CRES_MIN_OVERLAP | — | INT4 | 10 | 0 |
| `MIN_OVERLAP_UNIT` | Unit of Measurement for Maximum Overlap of Two Activities | CRES_MIN_OVERLAP_UNIT | — | UNIT | 3 | 0 |
| `LOSS_FACTOR` | Loss Factor in Percent when Deriving Bucket Capacity | CRES_LOSS_FACTOR | — | NUMC | 3 | 0 |
| `SORT` | Freely Selectable Character Sequence for Sorting Resources | CRES_SORT | — | CHAR | 30 | 0 |
| `SYNC_START` | Synchronization of Activities when Overlapping Occurs | CRES_SYNC_START | — | NUMC | 1 | 0 |
| `DEFINE_BUCKETS` | Definition of the Bucket Capacity of a Mixed Resource | CRES_DEFINE_BUCKETS | — | CHAR | 1 | 0 |
| `LC_DAYS_MINUS` | Validity of Available Capacity (In Past) | CRES_GEN_LC_BACKWARDS | — | NUMC | 4 | 0 |
| `LC_DAYS_PLUS` | Validity of Available Resource Capacity (In the Future) | CRES_GEN_LC_FORWARD | — | NUMC | 4 | 0 |
| `STORAGE_CAPABLE` | Resource has Storage Characteristics | CRES_STORAGE_CAPABLE | — | CHAR | 1 | 0 |
| `MIN_STORAGE` | Minimum Production Quantity | CRES_MIN_STORAGE | — | QUAN | 15 | 3 |
| `MAX_STORAGE` | Maximum Stock Level | CRES_MAX_STORAGE | — | QUAN | 15 | 3 |
| `STORAGE_UNIT` | Stock Unit | CRES_STORAGE_UNIT | — | UNIT | 3 | 0 |
| `DIM_STORAGE` | Dimension of Storage Characteristic of a Resource | CRES_DIMENSION_STORAGE | T006D | CHAR | 6 | 0 |
| `STORAGE_TO_ZERO` | Handling of Remaining Fill Level | CRES_STORAGE_TO_ZERO | — | CHAR | 1 | 0 |
| `SNPLC` | Resource is not Relevant to SNP | CRES_SNPLC | — | CHAR | 1 | 0 |
| `UTIL_BUCKET` | Utilization Rate for Bucket-Oriented Capacity [%] | CRES_UTIL_BUCKET | — | DEC | 6 | 3 |
| `CAMPAIGN_PPDS` | Resource is Campaign-Relevant | CRES_CAMPAIGN_PPDS | — | CHAR | 1 | 0 |
| `CAMPAIGN_SNP` | Cross-Period Lot Sizes | CRES_CAMPAIGN_SNP | — | CHAR | 1 | 0 |
| `TSTREAM_EXTERNAL` | Capacity Data for Time Stream Originates in External System | CRES_TSTREAM_EXTERNAL | — | CHAR | 1 | 0 |
| `FINITY_LEVEL` | Finiteness Level of Resource | CRES_FINITY_LEVEL | — | NUMC | 4 | 0 |
| `BR_QUANT` | Number of Units of Measure for Base Rate | CRES_BASE_RATE | — | QUAN | 13 | 3 |
| `BR_QUNIT` | Unit of Measure for Production Rate | CRES_RATE_QUNIT | — | UNIT | 3 | 0 |
| `BR_TIME` | Number of Time Units for Production Rate | CRES_RATE_TIME | — | QUAN | 5 | 2 |
| `BR_TUNIT` | Time Unit of Production Rate | CRES_RATE_TUNIT | — | UNIT | 3 | 0 |
| `RITT_FLG` | /SAPAPO/RITT_FLG | CRES_RITT_FLG | — | CHAR | 1 | 0 |
| `MDRMODEL` | Defintion Name for the Product-Dependent Rate | CRES_MDR_NAME | — | CHAR | 40 | 0 |
| `PP_DEF_BUCKETS` | Definition of PP/DS Bucket Capacity | CRES_PP_DEFINE_BUCKETS | — | CHAR | 1 | 0 |
| `PP_BUCKET_SCHEMA` | PP/DS Bucket Schema | CRES_PP_BUCKET_SCHEMA | — | NUMC | 2 | 0 |
| `PP_BUCKET_FACT` | Factor: Relation. of Avl. Bucket Cap. to Avl. Time-Cont Cap. | CRES_PP_BUCKET_FACTOR | — | NUMC | 3 | 0 |
| `MIX_PLAN_TYPE` | Finite Capacity of a Mixed Resource | CRES_MIX_PLAN_TYPE | — | NUMC | 1 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `KAKO` | `REFID`, `KAPIE` |
| `T006` | `MEINS`, `KAPEH` |
| `T000` | `MANDT` |
| `T001W` | `WERKS` |
| `T006D` | `DIM_STORAGE` |
| `TC26` | `KAPAR` |
| `TC27` | `PLANR` |
| `TC36` | `VERSA` |
| `TC39A` | `MOSID` |
| `TFACD` | `KALID` |
