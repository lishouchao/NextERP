# EIKP — SAP S/4HANA 表结构

> SAP table EIKP has 2 primary key fields: MANDT,EXNUM.

- **字段总数**: 70
- **主键字段**: 2
- **所属模块**: MM 物料管理
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `EXNUM` | Number of foreign trade data in MM and SD documents | CHAR | 10 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `EXNUM` | Number of foreign trade data in MM and SD documents | CHAR | 10 | 0 | — | EXNUM |
|  | `ALAND` | Delivering country | CHAR | 3 | 0 | T005 | HLAND |
|  | `EXPVZ` | Mode of Transport at the Border (Intrastat) | CHAR | 1 | 0 | T618 | EXPVZ |
|  | `ZOLLA` | Customs Office: Office of Exit/Entry for Foreign Trade | CHAR | 6 | 0 | T615 | DZOLLS |
|  | `ZOLLB` | Customs office: Office of destination for foreign trade | CHAR | 6 | 0 | T615 | DZOLLB |
|  | `ZOLL1` | Customs office: Customs office 1 for foreign trade | CHAR | 6 | 0 | T615 | DZOLL1 |
|  | `ZOLL2` | Customs office: Customs office 2 for foreign trade | CHAR | 6 | 0 | T615 | DZOLL2 |
|  | `ZOLL3` | Customs office: Customs office 3 for foreign trade | CHAR | 6 | 0 | T615 | DZOLL3 |
|  | `ZOLL4` | Customs office: Customs office 4 for foreign trade | CHAR | 6 | 0 | T615 | DZOLL4 |
|  | `ZOLL5` | Customs office: Customs office 5 for foreign trade | CHAR | 6 | 0 | T615 | DZOLL5 |
|  | `ZOLL6` | Customs office: Customs office 6 for foreign trade | CHAR | 6 | 0 | T615 | DZOLL6 |
|  | `KZGBE` | Identifier for Means of Transport crossing the Border | CHAR | 30 | 0 | — | KZGBE |
|  | `KZABE` | Identification for the Means of Transport Inland | CHAR | 30 | 0 | — | KZABE |
|  | `STGBE` | Origin of Means of Transport when Crossing the Border | CHAR | 3 | 0 | T005 | STGBE |
|  | `STABE` | Country of Origin of the Means of Transport at Departure | CHAR | 3 | 0 | T005 | STABE |
|  | `CONTA` | ID: Goods cross border in a container | CHAR | 1 | 0 | — | CONTA |
|  | `GRWCU` | Currency of statistical values for foreign trade | CUKY | 5 | 0 | TCURC | GRWCU |
|  | `IEVER` | Domestic Mode of Transport for Foreign Trade | CHAR | 1 | 0 | T618 | IEVER |
|  | `SEGAL` | Exclusion/Inclusion indicator for declara. to authorities | CHAR | 2 | 0 | T609A | SEGAL |
|  | `WZOCU` | Currency of customs values for import procg in foreign trade | CUKY | 5 | 0 | TCURC | WZOCU |
|  | `PRONU` | Invoice: Number of invoice document for import processing | CHAR | 25 | 0 | — | PRONU |
|  | `PRODA` | Invoice: Date of invoice document for import processing | DATS | 8 | 0 | — | PRODA |
|  | `VORPA` | Type of Previous Document | CHAR | 10 | 0 | T610VA | VORPA |
|  | `VORDA` | Preliminary document: Date of preliminary doc.f.import procg | DATS | 8 | 0 | — | VORDA |
|  | `VORNU` | Number of Previous Document | CHAR | 25 | 0 | — | VORNU |
|  | `BEHOE` | Preliminary doc.: Issuing authority of relevant prelim.doc. | CHAR | 10 | 0 | T610O | VOHOE |
|  | `KENNU` | Preliminary document: Customs office/ID number for import | CHAR | 6 | 0 | — | KENNU |
|  | `VOISO` | Prelim. doc.: ISO code of ctry issuing the preliminary doc. | CHAR | 2 | 0 | — | VOISO |
|  | `PREFPACOD` | Preference code for foreign trade (decl.to author., import) | CHAR | 3 | 0 | T604C | PREFPACOD |
|  | `PREFA` | Preference: Preference type for foreign trade | CHAR | 10 | 0 | T610PA | PREFA |
|  | `PREFN` | Preference: Official number of preference document - Import | CHAR | 25 | 0 | — | PREFN |
|  | `PREDU` | Preference: Date of preference document for import procg | DATS | 8 | 0 | — | PREDU |
|  | `PRISO` | Preference: ISO code of country issuing the preference doc. | CHAR | 2 | 0 | — | PRISO |
|  | `PRHOE` | Preference: Issuing authoritiy for relevant preference doc. | CHAR | 10 | 0 | T610O | PRHOE |
|  | `PRUEL` | Preference: Validity date of preference document for import | DATS | 8 | 0 | — | PRUEL |
|  | `NACAR` | Verification documents: Type of certificate for import | CHAR | 10 | 0 | T610NA | NACAR |
|  | `NACNU` | Verification docs: Official no. of verific. doc. - Import | CHAR | 25 | 0 | — | NACNU |
|  | `NACDA` | Verification documents: Date of verif.doc. for import procg | DATS | 8 | 0 | — | NACDA |
|  | `NAISO` | Verification doc: ISO code of ctry supplying verific.doc. | CHAR | 2 | 0 | — | NAISO |
|  | `NAHOE` | Verification documents: Issuing authority for relev. verif. | CHAR | 10 | 0 | T610O | NAHOE |
|  | `NAUEL` | Verification docs: Validity date of verific.doc. for import | DATS | 8 | 0 | — | NAUEL |
|  | `TEXT1` | Comments: Text for foreign trade processing | CHAR | 40 | 0 | — | TXTFT |
|  | `TEXT2` | Comments: Text for foreign trade processing | CHAR | 40 | 0 | — | TXTFT |
|  | `TEXT3` | Comments: Text for foreign trade processing | CHAR | 40 | 0 | — | TXTFT |
|  | `EXDAR` | Export document: Export document type for foreign trade | CHAR | 10 | 0 | T610VA | EXDAR |
|  | `EXDAA` | Export document: Official number of export document | CHAR | 25 | 0 | — | EXDAA |
|  | `EXDAB` | Export document: Valid-to number of export document | CHAR | 25 | 0 | — | EXDAB |
|  | `EXDTA` | T document: Type of T document for foreign trade | CHAR | 10 | 0 | T610VA | EXDTA |
|  | `EXDT2` | T document: Official number of T document for foreign trade | CHAR | 25 | 0 | — | EXDT2 |
|  | `EXDTB` | T doc.: Official no. for next page of T doc. f.foreign trade | CHAR | 25 | 0 | — | EXDTB |
|  | `EXDPA` | Preference: Preference type for foreign trade | CHAR | 10 | 0 | T610PA | EXDPA |
|  | `EXPRE` | Preference: Official number of preference document - Export | CHAR | 25 | 0 | — | EXPRE |
|  | `EXDT5` | CAP: Official number of T5 document for foreign trade | CHAR | 25 | 0 | — | EXDT5 |
|  | `LADEL` | Place of loading/unloading for foreign trade | CHAR | 40 | 0 | — | LADEL |
|  | `AUSFU` | Exporter for import processing in foreign trade | CHAR | 10 | 0 | LFA1 | AUSFU |
|  | `EIOKW` | Status: Complete document data in foreign trade (user) | CHAR | 1 | 0 | — | EIOKW |
|  | `AUSOK` | Status: Document data in foreign trade complete (system) | CHAR | 1 | 0 | — | AUSOK |
|  | `LAZL1` | Customs office: Country of customs office for foreign trade | CHAR | 3 | 0 | T005 | LAZLS |
|  | `LAZL2` | Customs office: Country of customs office for foreign trade | CHAR | 3 | 0 | T005 | LAZLS |
|  | `LAZL3` | Customs office: Country of customs office for foreign trade | CHAR | 3 | 0 | T005 | LAZLS |
|  | `LAZL4` | Customs office: Country of customs office for foreign trade | CHAR | 3 | 0 | T005 | LAZLS |
|  | `LAZL5` | Customs office: Country of customs office for foreign trade | CHAR | 3 | 0 | T005 | LAZLS |
|  | `LAZL6` | Customs office: Country of customs office for foreign trade | CHAR | 3 | 0 | T005 | LAZLS |
|  | `AZOLL` | Customs office: Export customs office for foreign trade | CHAR | 6 | 0 | T615 | AZOLL |
|  | `AHBAS` | Basis document category for foreign trade processing | CHAR | 3 | 0 | — | AHBAS |
|  | `REFNR` | Sales and Distribution Document Number | CHAR | 10 | 0 | * | VBELN |
|  | `MABSD` | Selection Date for Periodic Declarations | DATS | 8 | 0 | — | MABSD |
|  | `BFMAR` | Foreign Trade: Type of means of transport | CHAR | 6 | 0 | T612B | BFMAR |
|  | `CUDCL` | Customs declaration type for customs processing in FT | CHAR | 3 | 0 | — | CUDCL |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T005` | `ALAND`, `STGBE`, `STABE`, `LAZL1`, `LAZL2`, `LAZL3`, `LAZL4`, `LAZL5` 等 9 个 |
| `T615` | `ZOLLA`, `ZOLLB`, `ZOLL1`, `ZOLL2`, `ZOLL3`, `ZOLL4`, `ZOLL5`, `ZOLL6` 等 9 个 |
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
