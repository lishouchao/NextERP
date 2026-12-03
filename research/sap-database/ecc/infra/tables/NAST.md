# NAST — SAP ECC 表结构

- **字段总数**: 56
- **所属模块**: ECC infra
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `KAPPL` | Application for message conditions | SNA_KAPPL | — | CHAR | 2 | 0 |
| `OBJKY` | Object key | NA_OBJKEY | — | CHAR | 30 | 0 |
| `KSCHL` | Message type | SNA_KSCHL | — | CHAR | 4 | 0 |
| `SPRAS` | Message language | NA_SPRAS | T002 | LANG | 1 | 0 |
| `PARNR` | Message partner | NA_PARNR | — | CHAR | 10 | 0 |
| `PARVW` | Partner function (for example SH for ship-to party) | SNA_PARVW | — | CHAR | 2 | 0 |
| `ERDAT` | Date on which status record was created | NA_ERDAT | — | DATS | 8 | 0 |
| `ERUHR` | Time at which status record was created | NA_ERUHR | — | TIMS | 6 | 0 |
| `ADRNR` | Address number | AD_ADDRNUM | — | CHAR | 10 | 0 |
| `NACHA` | Message transmission medium | NA_NACHA | — | CHAR | 1 | 0 |
| `ANZAL` | Number of messages (original + copies) | NA_ANZAL | — | DEC | 2 | 0 |
| `VSZTP` | Dispatch time | NA_VSZTP | — | CHAR | 1 | 0 |
| `VSDAT` | Requested date for sending message | NA_VSDAT | — | DATS | 8 | 0 |
| `VSURA` | Requested time for sending message (from) | NA_VSURA | — | TIMS | 6 | 0 |
| `VSURB` | Requested time for sending message (to) | NA_VSURB | — | TIMS | 6 | 0 |
| `MANUE` | Message processed manually | NA_MANUE | — | CHAR | 1 | 0 |
| `DATVR` | Processing date | NA_DATVR | — | DATS | 8 | 0 |
| `UHRVR` | Processing time | NA_UHRVR | — | TIMS | 6 | 0 |
| `DATRE` | Date of the expected response to a message | NA_DATRE | — | DATS | 8 | 0 |
| `USNAM` | User name | USNAM | — | CHAR | 12 | 0 |
| `VSTAT` | Processing status of message | NA_VSTAT | — | CHAR | 1 | 0 |
| `AKTIV` | Active | NA_AKTIV | — | CHAR | 1 | 0 |
| `TCODE` | Communication strategy | CSTRATEGY | TCSTR | CHAR | 4 | 0 |
| `LDEST` | Spool: Output device | RSPOPNAME | TSP03 | CHAR | 4 | 0 |
| `DSNAM` | Spool request: Name | RSPO0NAME | — | CHAR | 6 | 0 |
| `DSUF1` | Spool request: Suffix 1 | RSPO1NAME | — | CHAR | 4 | 0 |
| `DSUF2` | Spool request: Suffix 2 | RSPO2NAME | — | CHAR | 12 | 0 |
| `DIMME` | Print immediately | TDIMMED | — | CHAR | 1 | 0 |
| `DELET` | Release after output | TDDELETE | — | CHAR | 1 | 0 |
| `TELFX` | Fax number | NA_TELFX | — | CHAR | 31 | 0 |
| `TELX1` | Telex number | TELX1 | — | CHAR | 30 | 0 |
| `TELTX` | Teletex number | TELTX | — | CHAR | 30 | 0 |
| `AENDE` | Change message flag | NA_AENDE | — | CHAR | 1 | 0 |
| `REPET` | Repeatability of message | NA_REPET | — | CHAR | 1 | 0 |
| `REPID` | Unused field | NA_OBS008 | — | CHAR | 8 | 0 |
| `PFLD1` | Unused field | NA_OBS030 | — | CHAR | 30 | 0 |
| `PFLD2` | Unused field | NA_OBS030 | — | CHAR | 30 | 0 |
| `PFLD3` | Unused field | NA_OBS030 | — | CHAR | 30 | 0 |
| `PFLD4` | WFMC: SAPscript form in 30-character field | NA_TDFORM | — | CHAR | 30 | 0 |
| `PFLD5` | WFMC: Function module for print formatting | NA_LABEL | TFDIR | CHAR | 30 | 0 |
| `PMID1` | Unused field | NA_OBS003 | — | CHAR | 3 | 0 |
| `PMID2` | Unused field | NA_OBS003 | — | CHAR | 3 | 0 |
| `PMID3` | Unused field | NA_OBS003 | — | CHAR | 3 | 0 |
| `PMID4` | Unused field | NA_OBS003 | — | CHAR | 3 | 0 |
| `PMID5` | Unused field | NA_OBS003 | — | CHAR | 3 | 0 |
| `TDNAME` | Object key (long) | NA_OBJKY_L | — | CHAR | 70 | 0 |
| `TDID` | Text ID | TDID | TTXID | CHAR | 4 | 0 |
| `TDSPRAS` | Language Key | SPRAS | T002 | LANG | 1 | 0 |
| `EDIKEY` | Dunning Date (Used in Retail) | NA_DUNNING_DATE | — | CHAR | 8 | 0 |
| `EDITRANS` | Dunning Time (Used in Retail) | NA_DUNNING_TIME | — | CHAR | 6 | 0 |
| `SNDDR` | Send: As disregard | SO_SND_DR | — | CHAR | 1 | 0 |
| `SNDEX` | Unused field | NA_OBS001 | — | CHAR | 1 | 0 |
| `SNDCP` | Unused field | NA_OBS001 | — | CHAR | 1 | 0 |
| `SNDBC` | Address type (1=Organization, 2=Person, 3=Contact person) | AD_ADRTYPE | — | CHAR | 1 | 0 |
| `FORFB` | Requested Status | BCS_RQST | — | CHAR | 1 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T002` | `SPRAS`, `TDSPRAS` |
| `T000` | `MANDT` |
| `TCSTR` | `TCODE` |
| `TFDIR` | `PFLD5` |
| `TSP03` | `LDEST` |
| `TTXID` | `TDID` |
