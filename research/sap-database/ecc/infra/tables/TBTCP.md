# TBTCP — SAP ECC 表结构

- **字段总数**: 71
- **所属模块**: ECC infra
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `JOBNAME` | Background job name | BTCJOB | — | CHAR | 32 | 0 |
| `JOBCOUNT` | Job ID | BTCJOBCNT | — | CHAR | 8 | 0 |
| `STEPCOUNT` | Job step ID number. | BTCSTEPCNT | — | INT4 | 10 | 0 |
| `PROGNAME` | Program name within a step (e.g. report) | BTCPROG | — | CHAR | 40 | 0 |
| `PROGFROMLN` | Line number in an internal report. | BTCSRCLINE | — | INT4 | 10 | 0 |
| `PROGTOLN` | Line number in an internal report. | BTCSRCLINE | — | INT4 | 10 | 0 |
| `SDLDATE` | Date of job/step scheduling | BTCSDLDATE | — | DATS | 8 | 0 |
| `SDLTIME` | Time of a scheduled job/step | BTCSDLTIME | — | TIMS | 6 | 0 |
| `SDLUNAME` | Initiator of job/step scheduling | BTCSDLNM | — | CHAR | 12 | 0 |
| `VARIANT` | Name of variant within a step | BTCVARIANT | — | CHAR | 14 | 0 |
| `AUTHCKNAM` | Background User Name for Authorization Check | BTCAUTHNAM | — | CHAR | 12 | 0 |
| `LISTIDENT` | ID of batch job output list in the spool | BTCLISTID | — | NUMC | 10 | 0 |
| `XPGPID` | ID of external program | BTCXPGPID | — | CHAR | 10 | 0 |
| `XPGTGTSYS` | Target System to Run Background Job | BTCTGTSYS | — | CHAR | 32 | 0 |
| `XPGRFCDEST` | Logical Destination (Specified in Function Call) | RFCDEST | — | CHAR | 32 | 0 |
| `XPGPROG` | Name of external program (possibly with access path) | BTCXPGPGM | — | CHAR | 128 | 0 |
| `XPGPARAMS` | Parameters of external program (string) | BTCXPGPAR | — | CHAR | 255 | 0 |
| `XPGFLAG` | Identification of step as ABAP, ext. command or program | BTCSTEPTYP | — | CHAR | 1 | 0 |
| `CONNCNTL` | Control flag for external program (e.g. trace level) | BTCXPGCNTL | — | CHAR | 1 | 0 |
| `STDINCNTL` | Control flag for external program (e.g. trace level) | BTCXPGCNTL | — | CHAR | 1 | 0 |
| `STDOUTCNTL` | Control flag for external program (e.g. trace level) | BTCXPGCNTL | — | CHAR | 1 | 0 |
| `STDERRCNTL` | Control flag for external program (e.g. trace level) | BTCXPGCNTL | — | CHAR | 1 | 0 |
| `TRACECNTL` | Control flag for external program (e.g. trace level) | BTCXPGCNTL | — | CHAR | 1 | 0 |
| `TERMCNTL` | Control flag for external program (e.g. trace level) | BTCXPGCNTL | — | CHAR | 1 | 0 |
| `STATUS` | Status of step in background processing | BTCPSTATUS | — | CHAR | 1 | 0 |
| `EXITCODE` | Exit code of an external program | BTCXPGEXIT | — | INT4 | 10 | 0 |
| `LANGUAGE` | Language Key | SPRAS | — | LANG | 1 | 0 |
| `EXTCMD` | Logical command name | SXPGLOGCMD | — | CHAR | 18 | 0 |
| `OPSYSTEM` | Operating System of Application Server | SYOPSYS | — | CHAR | 10 | 0 |
| `PDEST` | Spool Output Device | SYPDEST | — | CHAR | 4 | 0 |
| `PRCOP` | Number of Spool Copies | SYPRCOP | — | NUMC | 3 | 0 |
| `PLIST` | Spool Request | SYPLIST | — | CHAR | 12 | 0 |
| `PRTXT` | Spool Description | SYPRTXT | — | CHAR | 68 | 0 |
| `PRIMM` | Immediate Spool Print | SYPRIMM | — | CHAR | 1 | 0 |
| `PRREL` | Immediate Spool Deletion | SYPRREL | — | CHAR | 1 | 0 |
| `PRNEW` | New Spool Request | SYPRNEW | — | CHAR | 1 | 0 |
| `PEXPI` | Spool Retention Period | SYPEXPI | — | NUMC | 1 | 0 |
| `LINCT` | Page Length of List | SYLINCT | — | INT4 | 10 | 0 |
| `LINSZ` | Line width of list | SYLINSZ | — | INT4 | 10 | 0 |
| `PAART` | Spool Format | SYPAART | — | CHAR | 16 | 0 |
| `PRBIG` | Spool Cover Sheet | SYPRBIG | — | CHAR | 1 | 0 |
| `PRSAP` | Print: SAP cover page | SYPRSAP | — | CHAR | 1 | 0 |
| `PRREC` | Spool Recipient Name | SYPRREC | — | CHAR | 12 | 0 |
| `PRABT` | Spool Department Name | SYPRABT | — | CHAR | 12 | 0 |
| `PRBER` | Print: Authorization | SYPRBER | — | CHAR | 12 | 0 |
| `PRDSN` | Spool File | SYPRDSN | — | CHAR | 6 | 0 |
| `PTYPE` | Print: Type of spool request | SYPTYPE | — | CHAR | 12 | 0 |
| `ARMOD` | Print: Archiving mode | SYARMOD | — | CHAR | 1 | 0 |
| `FOOTL` | Print: Output footer | SYFOOTL | — | CHAR | 1 | 0 |
| `PRCHK` | Print: Check sum for print and archiving parameters | SYCHECK | — | INT4 | 10 | 0 |
| `SAP_OBJECT` | Archiving Parameter: Object Type of SAP Object | SYARC_SAP_OBJECT | — | CHAR | 10 | 0 |
| `AR_OBJECT` | Archiving Parameter: Document Type | SYARC_AR_OBJECT | — | CHAR | 10 | 0 |
| `ARCHIV_ID` | Archiving Parameter: Target Storage System | SYARC_ARCHIV_ID | — | CHAR | 2 | 0 |
| `DOC_TYPE` | Archiving Parameter: Document Type | SYARC_DOC_TYPE | — | CHAR | 20 | 0 |
| `RPC_HOST` | Archiving Parameter: RPC Host | SYARC_RPC_HOST | — | CHAR | 32 | 0 |
| `RPC_SERVIC` | Archiving Parameter: RPC Service/RFC Destination | SYARC_RPC_SERVIC | — | CHAR | 32 | 0 |
| `INTERFACE` | Archiving Parameter: Communication Connection Component | SYARC_INTERFACE | — | CHAR | 14 | 0 |
| `MANDANT` | Archiving Parameter: Client | SYARC_MANDANT | — | CLNT | 3 | 0 |
| `REPORT` | Archiving Parameter: Program Name | SYARC_REPORT | — | CHAR | 40 | 0 |
| `INFO` | Archiving Parameter: Info Field | SYARC_INFO | — | CHAR | 3 | 0 |
| `ARCTEXT` | Archiving Parameter: Text Information Field | SYARC_ARCTEXT | — | CHAR | 40 | 0 |
| `DATUM` | Archiving Parameter: Archiving Date | SYARC_DATUM | — | CHAR | 8 | 0 |
| `ARCUSER` | Archiving Parameter: User | SYARC_ARCUSER | — | CHAR | 12 | 0 |
| `PRINTER` | Archiving Parameter: Target Output Device | SYARC_PRINTER | — | CHAR | 4 | 0 |
| `FORMULAR` | Archiving Parameter: Output Format | SYARC_FORMULAR | — | CHAR | 16 | 0 |
| `ARCHIVPATH` | Archiving Parameter: Standard Path | SYARC_ARCHIVPATH | — | CHAR | 70 | 0 |
| `PROTOKOLL` | Archiving Parameter: Log | SYARC_PROTOKOLL | — | CHAR | 8 | 0 |
| `VERSION` | Archiving Parameter: Version Number | SYARC_VERSION | — | CHAR | 4 | 0 |
| `ACHECK` | Archiving Parameter: Check Total | SYARC_CHECK | — | INT4 | 10 | 0 |
| `PRIPARKEY` | Key for print parameters | SYPRKEY | — | CHAR | 16 | 0 |
| `CONVID` | Conversation ID | GWY_CONVID | — | CHAR | 8 | 0 |
