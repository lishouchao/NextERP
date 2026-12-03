# QASH — SAP ECC 表结构

- **字段总数**: 60
- **所属模块**: ECC qm
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `QRKNR` | Control Chart Number | QQRKNR | — | NUMC | 12 | 0 |
| `QRKART` | Control Chart Type | QQRKART | QPSH | CHAR | 3 | 0 |
| `SPCKRIT` | SPC Criterion | QSPCKRIT | QPSP | CHAR | 3 | 0 |
| `WERK` | Plant | WERKS_D | T001W | CHAR | 4 | 0 |
| `PLNTY` | Task List Type | PLNTY | TCA01 | CHAR | 1 | 0 |
| `PLNNR` | Key for Task List Group | PLNNR | — | CHAR | 8 | 0 |
| `PLNAL` | Group Counter | PLNAL | — | CHAR | 2 | 0 |
| `PLNFL` | Sequence | PLNFOLGE | — | CHAR | 6 | 0 |
| `PLNKN` | Number of the task list node | PLNKN | — | NUMC | 8 | 0 |
| `PLMKNR` | Inspection Characteristic Number | QMERKNRP | — | NUMC | 4 | 0 |
| `QPMK_WERKS` | Plant for the Master Inspection Characteristic | QZAEHLER | — | CHAR | 4 | 0 |
| `VERWMERKM` | Master Inspection Characteristics | QMERKNR | QPMK | CHAR | 8 | 0 |
| `LSART` | Inspection Type | QPART | TQ30 | CHAR | 8 | 0 |
| `LSHERKUNFT` | Inspection Lot Origin | QHERK | — | CHAR | 2 | 0 |
| `LSPRUEFLOS` | Inspection Lot Number | QPLOS | QALS | NUMC | 12 | 0 |
| `LSAUFNR` | Order Number | AUFNR | AUFK | CHAR | 12 | 0 |
| `POPLATZ` | Work Center | QPRPLATZ | — | CHAR | 8 | 0 |
| `POPLATZWRK` | Plant | WERKS_D | T001W | CHAR | 4 | 0 |
| `PPEQUNR` | Equipment Number | EQUNR | EQUI | CHAR | 18 | 0 |
| `PPTPLNR` | Functional Location | TPLNR | IFLOT | CHAR | 30 | 0 |
| `LSMATNR` | Material Number | MATNR | MARA | CHAR | 18 | 0 |
| `LSCHARG` | Batch Number | CHARG_D | MCH1 | CHAR | 10 | 0 |
| `LSLIFCH` | Vendor Batch Number | LICHN | — | CHAR | 15 | 0 |
| `LSLIFNR` | Account Number of Vendor or Creditor | LIFNR | LFA1 | CHAR | 10 | 0 |
| `LSHERST` | Number of Manufacturer | QLIFNR | LFA1 | CHAR | 10 | 0 |
| `LSKUNNR` | Customer (Ship-To Party) | QKUNWE | KNA1 | CHAR | 10 | 0 |
| `LSEBELN` | Purchasing Document Number | EBELN | EKKO | CHAR | 10 | 0 |
| `LSEBELP` | Item Number of Purchasing Document | EBELP | EKPO | NUMC | 5 | 0 |
| `LSKDAUF` | Sales Order Number | KDAUF | VBUK | CHAR | 10 | 0 |
| `LSKDPOS` | Item Number in Sales Order | KDPOS | — | NUMC | 6 | 0 |
| `LSLLAND` | Country of Destination | LLAND | T005 | CHAR | 3 | 0 |
| `LSKUNAG` | Sold-to party | KUNAG | KNA1 | CHAR | 10 | 0 |
| `VORNR` | Operation/Activity Number | VORNR | — | CHAR | 4 | 0 |
| `KURZTEXT` | Short Text | QKURZTEXT | — | CHAR | 40 | 0 |
| `STATUS` | Control Chart Status | QQRKSTATUS | — | NUMC | 1 | 0 |
| `ENAME` | Name of Person who Created the Object | ERNAM | — | CHAR | 12 | 0 |
| `EDATUM` | Date on Which Record Was Created | ERDAT | — | DATS | 8 | 0 |
| `EZEIT` | Time at which data record was created | QZEITERSTL | — | TIMS | 6 | 0 |
| `ANAME` | Name of Person Who Changed Object | AENAM | — | CHAR | 12 | 0 |
| `ADATUM` | Changed On | AEDAT | — | DATS | 8 | 0 |
| `AZEIT` | Time at which data record was last changed | QZEITAEND | — | TIMS | 6 | 0 |
| `SOLLWERT` | Target Value for a Quantitative Characteristic | QSOLLWERTE | — | FLTP | 16 | 16 |
| `TOLERANZOB` | Upper Specification Limit | QTOLOB | — | FLTP | 16 | 16 |
| `TOLERANZUN` | Lower Tolerance Limit | QTOLUN | — | FLTP | 16 | 16 |
| `GRENZEOB1` | First Upper Specification Limit | QGRENZOB1 | — | FLTP | 16 | 16 |
| `GRENZEUN1` | First Lower Specification Limit | QGRENZUN1 | — | FLTP | 16 | 16 |
| `GRENZEOB2` | Second Upper Specification Limit | QGRENZOB2 | — | FLTP | 16 | 16 |
| `GRENZEUN2` | Second Lower Specification Limit | QGRENZUN2 | — | FLTP | 16 | 16 |
| `STELLEN` | Number of Places to the Right of a Decimal Point (Accuracy) | QSTELLEN | — | INT1 | 3 | 0 |
| `SOLLWNI` | Value Not Initial if Set | QNINITIAL | — | CHAR | 1 | 0 |
| `TOLOBNI` | Value Not Initial if Set | QNINITIAL | — | CHAR | 1 | 0 |
| `TOLUNNI` | Value Not Initial if Set | QNINITIAL | — | CHAR | 1 | 0 |
| `GRENZOB1NI` | Value Not Initial if Set | QNINITIAL | — | CHAR | 1 | 0 |
| `GRENZUN1NI` | Value Not Initial if Set | QNINITIAL | — | CHAR | 1 | 0 |
| `GRENZOB2NI` | Value Not Initial if Set | QNINITIAL | — | CHAR | 1 | 0 |
| `GRENZUN2NI` | Value Not Initial if Set | QNINITIAL | — | CHAR | 1 | 0 |
| `DUMMY10` | Text Line for Additional Information | QTXT10 | — | CHAR | 10 | 0 |
| `DUMMY20` | Text Line for Additional Information | QTXT20 | — | CHAR | 20 | 0 |
| `DUMMY40` | Text Line for Additional Information | QTXT40 | — | CHAR | 40 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `KNA1` | `LSKUNNR`, `LSKUNAG` |
| `LFA1` | `LSLIFNR`, `LSHERST` |
| `T001W` | `WERK`, `POPLATZWRK` |
| `AUFK` | `LSAUFNR` |
| `EKKO` | `LSEBELN` |
| `EKPO` | `LSEBELP` |
| `EQUI` | `PPEQUNR` |
| `IFLOT` | `PPTPLNR` |
| `MARA` | `LSMATNR` |
| `MCH1` | `LSCHARG` |
| `QALS` | `LSPRUEFLOS` |
| `QPMK` | `VERWMERKM` |
| `QPSH` | `QRKART` |
| `QPSP` | `SPCKRIT` |
| `T000` | `MANDT` |
| `T005` | `LSLLAND` |
| `TCA01` | `PLNTY` |
| `TQ30` | `LSART` |
| `VBUK` | `LSKDAUF` |
