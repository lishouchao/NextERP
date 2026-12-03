# EIKP — SAP ECC 表结构

- **字段总数**: 70
- **所属模块**: ECC mm
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `EXNUM` | Number of foreign trade data in MM and SD documents | EXNUM | — | CHAR | 10 | 0 |
| `ALAND` | Delivering country | HLAND | T005 | CHAR | 3 | 0 |
| `EXPVZ` | Mode of Transport for Foreign Trade | EXPVZ | T618 | CHAR | 1 | 0 |
| `ZOLLA` | Customs Office: Office of Exit/Entry for Foreign Trade | DZOLLS | T615 | CHAR | 6 | 0 |
| `ZOLLB` | Customs office: Office of destination for foreign trade | DZOLLB | T615 | CHAR | 6 | 0 |
| `ZOLL1` | Customs office: Customs office 1 for foreign trade | DZOLL1 | T615 | CHAR | 6 | 0 |
| `ZOLL2` | Customs office: Customs office 2 for foreign trade | DZOLL2 | T615 | CHAR | 6 | 0 |
| `ZOLL3` | Customs office: Customs office 3 for foreign trade | DZOLL3 | T615 | CHAR | 6 | 0 |
| `ZOLL4` | Customs office: Customs office 4 for foreign trade | DZOLL4 | T615 | CHAR | 6 | 0 |
| `ZOLL5` | Customs office: Customs office 5 for foreign trade | DZOLL5 | T615 | CHAR | 6 | 0 |
| `ZOLL6` | Customs office: Customs office 6 for foreign trade | DZOLL6 | T615 | CHAR | 6 | 0 |
| `KZGBE` | Indicator for means of transport crossing the border | KZGBE | — | CHAR | 30 | 0 |
| `KZABE` | Indicator for the means of transport at departure | KZABE | — | CHAR | 30 | 0 |
| `STGBE` | Origin of Means of Transport when Crossing the Border | STGBE | T005 | CHAR | 3 | 0 |
| `STABE` | Country of Origin of the Means of Transport at Departure | STABE | T005 | CHAR | 3 | 0 |
| `CONTA` | ID: Goods cross border in a container | CONTA | — | CHAR | 1 | 0 |
| `GRWCU` | Currency of statistical values for foreign trade | GRWCU | TCURC | CUKY | 5 | 0 |
| `IEVER` | Domestic Mode of Transport for Foreign Trade | IEVER | T618 | CHAR | 1 | 0 |
| `SEGAL` | Exclusion/Inclusion indicator for declara. to authorities | SEGAL | T609A | CHAR | 2 | 0 |
| `WZOCU` | Currency of customs values for import procg in foreign trade | WZOCU | TCURC | CUKY | 5 | 0 |
| `PRONU` | Invoice: Number of invoice document for import processing | PRONU | — | CHAR | 25 | 0 |
| `PRODA` | Invoice: Date of invoice document for import processing | PRODA | — | DATS | 8 | 0 |
| `VORPA` | Preliminary document: Document type for foreign trade procg | VORPA | T610VA | CHAR | 10 | 0 |
| `VORDA` | Preliminary document: Date of preliminary doc.f.import procg | VORDA | — | DATS | 8 | 0 |
| `VORNU` | Preliminary document: No. of preliminary doc.f.import procg | VORNU | — | CHAR | 25 | 0 |
| `BEHOE` | Preliminary doc.: Issuing authority of relevant prelim.doc. | VOHOE | T610O | CHAR | 10 | 0 |
| `KENNU` | Preliminary document: Customs office/ID number for import | KENNU | — | CHAR | 6 | 0 |
| `VOISO` | Prelim. doc.: ISO code of ctry issuing the preliminary doc. | VOISO | — | CHAR | 2 | 0 |
| `PREFPACOD` | Preference code for foreign trade (decl.to author., import) | PREFPACOD | T604C | CHAR | 3 | 0 |
| `PREFA` | Preference: Preference type for foreign trade | PREFA | T610PA | CHAR | 10 | 0 |
| `PREFN` | Preference: Official number of preference document - Import | PREFN | — | CHAR | 25 | 0 |
| `PREDU` | Preference: Date of preference document for import procg | PREDU | — | DATS | 8 | 0 |
| `PRISO` | Preference: ISO code of country issuing the preference doc. | PRISO | — | CHAR | 2 | 0 |
| `PRHOE` | Preference: Issuing authoritiy for relevant preference doc. | PRHOE | T610O | CHAR | 10 | 0 |
| `PRUEL` | Preference: Validity date of preference document for import | PRUEL | — | DATS | 8 | 0 |
| `NACAR` | Verification documents: Type of certificate for import | NACAR | T610NA | CHAR | 10 | 0 |
| `NACNU` | Verification docs: Official no. of verific. doc. - Import | NACNU | — | CHAR | 25 | 0 |
| `NACDA` | Verification documents: Date of verif.doc. for import procg | NACDA | — | DATS | 8 | 0 |
| `NAISO` | Verification doc: ISO code of ctry supplying verific.doc. | NAISO | — | CHAR | 2 | 0 |
| `NAHOE` | Verification documents: Issuing authority for relev. verif. | NAHOE | T610O | CHAR | 10 | 0 |
| `NAUEL` | Verification docs: Validity date of verific.doc. for import | NAUEL | — | DATS | 8 | 0 |
| `TEXT1` | Comments: Text for foreign trade processing | TXTFT | — | CHAR | 40 | 0 |
| `TEXT2` | Comments: Text for foreign trade processing | TXTFT | — | CHAR | 40 | 0 |
| `TEXT3` | Comments: Text for foreign trade processing | TXTFT | — | CHAR | 40 | 0 |
| `EXDAR` | Export document: Export document type for foreign trade | EXDAR | T610VA | CHAR | 10 | 0 |
| `EXDAA` | Export document: Official number of export document | EXDAA | — | CHAR | 25 | 0 |
| `EXDAB` | Export document: Valid-to number of export document | EXDAB | — | CHAR | 25 | 0 |
| `EXDTA` | T document: Type of T document for foreign trade | EXDTA | T610VA | CHAR | 10 | 0 |
| `EXDT2` | T document: Official number of T document for foreign trade | EXDT2 | — | CHAR | 25 | 0 |
| `EXDTB` | T doc.: Official no. for next page of T doc. f.foreign trade | EXDTB | — | CHAR | 25 | 0 |
| `EXDPA` | Preference: Preference type for foreign trade | EXDPA | T610PA | CHAR | 10 | 0 |
| `EXPRE` | Preference: Official number of preference document - Export | EXPRE | — | CHAR | 25 | 0 |
| `EXDT5` | CAP: Official number of T5 document for foreign trade | EXDT5 | — | CHAR | 25 | 0 |
| `LADEL` | Place of loading/unloading for foreign trade | LADEL | — | CHAR | 40 | 0 |
| `AUSFU` | Exporter for import processing in foreign trade | AUSFU | LFA1 | CHAR | 10 | 0 |
| `EIOKW` | Status: Complete document data in foreign trade (user) | EIOKW | — | CHAR | 1 | 0 |
| `AUSOK` | Status: Document data in foreign trade complete (system) | AUSOK | — | CHAR | 1 | 0 |
| `LAZL1` | Customs office: Country of customs office for foreign trade | LAZLS | T005 | CHAR | 3 | 0 |
| `LAZL2` | Customs office: Country of customs office for foreign trade | LAZLS | T005 | CHAR | 3 | 0 |
| `LAZL3` | Customs office: Country of customs office for foreign trade | LAZLS | T005 | CHAR | 3 | 0 |
| `LAZL4` | Customs office: Country of customs office for foreign trade | LAZLS | T005 | CHAR | 3 | 0 |
| `LAZL5` | Customs office: Country of customs office for foreign trade | LAZLS | T005 | CHAR | 3 | 0 |
| `LAZL6` | Customs office: Country of customs office for foreign trade | LAZLS | T005 | CHAR | 3 | 0 |
| `AZOLL` | Customs office: Export customs office for foreign trade | AZOLL | T615 | CHAR | 6 | 0 |
| `AHBAS` | Basis document category for foreign trade processing | AHBAS | — | CHAR | 3 | 0 |
| `REFNR` | Sales and Distribution Document Number | VBELN | — | CHAR | 10 | 0 |
| `MABSD` | Selection date for periodic declarations | MABSD | — | DATS | 8 | 0 |
| `BFMAR` | Foreign Trade: Type of means of transport | BFMAR | T612B | CHAR | 6 | 0 |
| `CUDCL` | Customs declaration type for customs processing in FT | CUDCL | — | CHAR | 3 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T005` | `ALAND`, `STGBE`, `STABE`, `LAZL1`, `LAZL2`, `LAZL3` 等 9 个 |
| `T615` | `ZOLLA`, `ZOLLB`, `ZOLL1`, `ZOLL2`, `ZOLL3`, `ZOLL4` 等 9 个 |
| `T610O` | `BEHOE`, `PRHOE`, `NAHOE` |
| `T610VA` | `VORPA`, `EXDAR`, `EXDTA` |
| `T610PA` | `PREFA`, `EXDPA` |
| `T618` | `EXPVZ`, `IEVER` |
| `TCURC` | `GRWCU`, `WZOCU` |
| `LFA1` | `AUSFU` |
| `T000` | `MANDT` |
| `T604C` | `PREFPACOD` |
| `T609A` | `SEGAL` |
| `T610NA` | `NACAR` |
| `T612B` | `BFMAR` |
