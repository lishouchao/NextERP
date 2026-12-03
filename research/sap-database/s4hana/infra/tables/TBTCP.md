# TBTCP — SAP S/4HANA 表结构

> SAP table TBTCP has 3 primary key fields: JOBNAME,JOBCOUNT,STEPCOUNT.

- **字段总数**: 71
- **主键字段**: 3
- **所属模块**: 基础设施(跨模块)
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `JOBNAME` | Background Job Name | CHAR | 32 |
| 2 | `JOBCOUNT` | Job ID | CHAR | 8 |
| 3 | `STEPCOUNT` | Job step ID number. | INT4 | 10 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `JOBNAME` | Background Job Name | CHAR | 32 | 0 | — | BTCJOB |
| 🔑 | `JOBCOUNT` | Job ID | CHAR | 8 | 0 | — | BTCJOBCNT |
| 🔑 | `STEPCOUNT` | Job step ID number. | INT4 | 10 | 0 | — | BTCSTEPCNT |
|  | `PROGNAME` | Program name within a step (e.g. report) | CHAR | 40 | 0 | — | BTCPROG |
|  | `PROGFROMLN` | Line number in an internal report. | INT4 | 10 | 0 | — | BTCSRCLINE |
|  | `PROGTOLN` | Line number in an internal report. | INT4 | 10 | 0 | — | BTCSRCLINE |
|  | `SDLDATE` | Date of job/step scheduling | DATS | 8 | 0 | — | BTCSDLDATE |
|  | `SDLTIME` | Time of a scheduled job/step | TIMS | 6 | 0 | — | BTCSDLTIME |
|  | `SDLUNAME` | Initiator of job/step scheduling | CHAR | 12 | 0 | — | BTCSDLNM |
|  | `VARIANT` | Name of variant within a step | CHAR | 14 | 0 | — | BTCVARIANT |
|  | `AUTHCKNAM` | Background User Name for Authorization Check | CHAR | 12 | 0 | — | BTCAUTHNAM |
|  | `LISTIDENT` | ID of batch job output list in the spool | NUMC | 10 | 0 | — | BTCLISTID |
|  | `XPGPID` | ID of external program | CHAR | 10 | 0 | — | BTCXPGPID |
|  | `XPGTGTSYS` | Target System to Run Background Job | CHAR | 32 | 0 | — | BTCTGTSYS |
|  | `XPGRFCDEST` | Logical destination (specified in function call) | CHAR | 32 | 0 | * | RFCDEST |
|  | `XPGPROG` | Name of external program (possibly with access path) | CHAR | 128 | 0 | — | BTCXPGPGM |
|  | `XPGPARAMS` | Parameters of external program (string) | CHAR | 255 | 0 | — | BTCXPGPAR |
|  | `XPGFLAG` | Identification of step as ABAP, ext. command or program | CHAR | 1 | 0 | — | BTCSTEPTYP |
|  | `CONNCNTL` | Control flag for external program (e.g. trace level) | CHAR | 1 | 0 | — | BTCXPGCNTL |
|  | `STDINCNTL` | Control flag for external program (e.g. trace level) | CHAR | 1 | 0 | — | BTCXPGCNTL |
|  | `STDOUTCNTL` | Control flag for external program (e.g. trace level) | CHAR | 1 | 0 | — | BTCXPGCNTL |
|  | `STDERRCNTL` | Control flag for external program (e.g. trace level) | CHAR | 1 | 0 | — | BTCXPGCNTL |
|  | `TRACECNTL` | Control flag for external program (e.g. trace level) | CHAR | 1 | 0 | — | BTCXPGCNTL |
|  | `TERMCNTL` | Control flag for external program (e.g. trace level) | CHAR | 1 | 0 | — | BTCXPGCNTL |
|  | `STATUS` | Status of step in background processing | CHAR | 1 | 0 | — | BTCPSTATUS |
|  | `EXITCODE` | Exit code of an external program | INT4 | 10 | 0 | — | BTCXPGEXIT |
|  | `LANGUAGE` | Language Key | LANG | 1 | 0 | * | SPRAS |
|  | `EXTCMD` | Name of Logical Command | CHAR | 18 | 0 | — | SXPGLOGCMD |
|  | `OPSYSTEM` | Operating System of Application Server | CHAR | 10 | 0 | — | SYOPSYS |
|  | `PDEST` | Spool Output Device | CHAR | 4 | 0 | * | SYPDEST |
|  | `PRCOP` | Number of Spool Copies | NUMC | 3 | 0 | — | SYPRCOP |
|  | `PLIST` | Spool Request | CHAR | 12 | 0 | — | SYPLIST |
|  | `PRTXT` | Spool Description | CHAR | 68 | 0 | — | SYPRTXT |
|  | `PRIMM` | Immediate Spool Print | CHAR | 1 | 0 | — | SYPRIMM |
|  | `PRREL` | Immediate Spool Deletion | CHAR | 1 | 0 | — | SYPRREL |
|  | `PRNEW` | New Spool Request | CHAR | 1 | 0 | — | SYPRNEW |
|  | `PEXPI` | Spool Retention Period | NUMC | 1 | 0 | — | SYPEXPI |
|  | `LINCT` | Page Length of List | INT4 | 10 | 0 | — | SYLINCT |
|  | `LINSZ` | Line width of list | INT4 | 10 | 0 | — | SYLINSZ |
|  | `PAART` | Spool Format | CHAR | 16 | 0 | * | SYPAART |
|  | `PRBIG` | Spool Cover Sheet | CHAR | 1 | 0 | — | SYPRBIG |
|  | `PRSAP` | Print: SAP cover page | CHAR | 1 | 0 | — | SYPRSAP |
|  | `PRREC` | Spool Recipient Name | CHAR | 12 | 0 | — | SYPRREC |
|  | `PRABT` | Spool Department Name | CHAR | 12 | 0 | — | SYPRABT |
|  | `PRBER` | Print: Authorization | CHAR | 12 | 0 | — | SYPRBER |
|  | `PRDSN` | Spool File | CHAR | 6 | 0 | — | SYPRDSN |
|  | `PTYPE` | Print: Type of spool request | CHAR | 12 | 0 | — | SYPTYPE |
|  | `ARMOD` | Print: Archiving mode | CHAR | 1 | 0 | — | SYARMOD |
|  | `FOOTL` | Print: Output footer | CHAR | 1 | 0 | — | SYFOOTL |
|  | `PRCHK` | Print: Check sum for print and archiving parameters | INT4 | 10 | 0 | — | SYCHECK |
|  | `SAP_OBJECT` | Archiving Parameter: Object Type of SAP Object | CHAR | 10 | 0 | * | SYARC_SAP_OBJECT |
|  | `AR_OBJECT` | Archiving Parameter: Document Type | CHAR | 10 | 0 | * | SYARC_AR_OBJECT |
|  | `ARCHIV_ID` | Archiving Parameter: Target Storage System | CHAR | 2 | 0 | — | SYARC_ARCHIV_ID |
|  | `DOC_TYPE` | Archiving Parameter: Document Type | CHAR | 20 | 0 | * | SYARC_DOC_TYPE |
|  | `RPC_HOST` | Archiving Parameter: RPC Host | CHAR | 32 | 0 | — | SYARC_RPC_HOST |
|  | `RPC_SERVIC` | Archiving Parameter: RPC Service/RFC Destination | CHAR | 32 | 0 | — | SYARC_RPC_SERVIC |
|  | `INTERFACE` | Archiving Parameter: Communication Connection Component | CHAR | 14 | 0 | — | SYARC_INTERFACE |
|  | `MANDANT` | Archiving Parameter: Client | CLNT | 3 | 0 | * | SYARC_MANDANT |
|  | `REPORT` | Archiving Parameter: Program Name | CHAR | 40 | 0 | * | SYARC_REPORT |
|  | `INFO` | Archiving Parameter: Info Field | CHAR | 3 | 0 | — | SYARC_INFO |
|  | `ARCTEXT` | Archiving Parameter: Text Information Field | CHAR | 40 | 0 | — | SYARC_ARCTEXT |
|  | `DATUM` | Archiving Parameter: Archiving Date | CHAR | 8 | 0 | — | SYARC_DATUM |
|  | `ARCUSER` | Archiving Parameter: User | CHAR | 12 | 0 | — | SYARC_ARCUSER |
|  | `PRINTER` | Archiving Parameter: Target Output Device | CHAR | 4 | 0 | * | SYARC_PRINTER |
|  | `FORMULAR` | Archiving Parameter: Output Format | CHAR | 16 | 0 | — | SYARC_FORMULAR |
|  | `ARCHIVPATH` | Archiving Parameter: Standard Path | CHAR | 70 | 0 | — | SYARC_ARCHIVPATH |
|  | `PROTOKOLL` | Archiving Parameter: Log | CHAR | 8 | 0 | — | SYARC_PROTOKOLL |
|  | `VERSION` | Archiving Parameter: Version Number | CHAR | 4 | 0 | — | SYARC_VERSION |
|  | `ACHECK` | Archiving Parameter: Check Total | INT4 | 10 | 0 | — | SYARC_CHECK |
|  | `PRIPARKEY` | Key for print parameters | CHAR | 16 | 0 | — | SYPRKEY |
|  | `CONVID` | Conversation ID | CHAR | 8 | 0 | — | GWY_CONVID |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
