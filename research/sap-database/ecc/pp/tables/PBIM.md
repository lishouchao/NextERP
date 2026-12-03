# PBIM — SAP ECC 表结构

- **字段总数**: 33
- **所属模块**: ECC pp
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `MATNR` | Material Number | MATNR | MARA | CHAR | 18 | 0 |
| `WERKS` | Plant | WERKS_D | T001W | CHAR | 4 | 0 |
| `BEDAE` | Requirements type | BEDAE | — | CHAR | 4 | 0 |
| `VERSB` | Version number for independent requirements | VERSB | — | CHAR | 2 | 0 |
| `PBDNR` | Requirements Plan Number | PBDNR | — | CHAR | 10 | 0 |
| `BDZEI` | Independent requirements pointer | BDZEI | PBED | NUMC | 12 | 0 |
| `ZUVKZ` | Consumption indicator | DZUVKZ | — | CHAR | 1 | 0 |
| `VERVS` | Indicator: Version Active | VERVS | — | CHAR | 1 | 0 |
| `VERKZ` | Consumption indicator for planning requirements | VERVP | — | CHAR | 1 | 0 |
| `ZUOKR` | Criterion for allocation | DZUOKR | — | CHAR | 16 | 0 |
| `PLNKZ` | Planning Indicator | PLNKZ | — | CHAR | 1 | 0 |
| `TXTKZ` | Indicator: long text exists | TXTKZ | — | CHAR | 1 | 0 |
| `LOEVR` | Deletion indicator | LOEVR | — | CHAR | 1 | 0 |
| `UEBKZ` | Indicator: data copied | UEBKZ | — | CHAR | 1 | 0 |
| `DATLP` | Date | DATUM | — | DATS | 8 | 0 |
| `UHRLP` | Time | UZEIT | — | TIMS | 6 | 0 |
| `AGGPB` | Aggregation indicator for planned independent requirements | AGGPB | — | CHAR | 1 | 0 |
| `PLSCN` | Planning Scenario of Long-Term Planning | PLSCN | — | NUMC | 3 | 0 |
| `VRSIO` | Version number in the information structure | VRSIO | — | CHAR | 3 | 0 |
| `MCINF` | Name of information structure | MCINF | — | CHAR | 8 | 0 |
| `STFNA` | Field name in the generated DDIC structure | STFNA | — | CHAR | 30 | 0 |
| `OPLKZ` | With no MRP | OPLKZ | — | CHAR | 1 | 0 |
| `MCINC` | Name of info structure - characteristic values | MCINC | — | CHAR | 8 | 0 |
| `VRSIC` | Version number in the information structure | VRSIO | — | CHAR | 3 | 0 |
| `KNTTP` | Account Assignment Category | KNTTP | — | CHAR | 1 | 0 |
| `SOBKZ` | Special Stock Indicator | SOBKZ | — | CHAR | 1 | 0 |
| `KZVBR` | Consumption Posting | KZVBR | — | CHAR | 1 | 0 |
| `PSPEL` | Work Breakdown Structure Element (WBS Element) | PS_PSP_PNR | — | NUMC | 8 | 0 |
| `KDPOS` | Item Number in Sales Order | KDPOS | — | NUMC | 6 | 0 |
| `KDAUF` | Sales Order Number | KDAUF | — | CHAR | 10 | 0 |
| `PROFILID` | Name of planning profile | PROFILID | — | NUMC | 12 | 0 |
| `KZBWS` | Valuation of Special Stock | KZBWS | — | CHAR | 1 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `MARA` | `MATNR` |
| `PBED` | `BDZEI` |
| `T000` | `MANDT` |
| `T001W` | `WERKS` |
