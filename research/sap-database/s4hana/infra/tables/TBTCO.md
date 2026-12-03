# TBTCO — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table TBTCO.

- **字段总数**: 58
- **主键字段**: 2
- **所属模块**: 基础设施(跨模块)
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `JOBNAME` | Background Job Name | CHAR | 32 |
| 2 | `JOBCOUNT` | Job ID | CHAR | 8 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `JOBNAME` | Background Job Name | CHAR | 32 | 0 | — | BTCJOB |
| 🔑 | `JOBCOUNT` | Job ID | CHAR | 8 | 0 | — | BTCJOBCNT |
|  | `JOBGROUP` | Summary of jobs for a group | CHAR | 12 | 0 | — | BTCJOBGRP |
|  | `INTREPORT` | Name of internal report for batch job | CHAR | 40 | 0 | — | BTCREP |
|  | `STEPCOUNT` | Job step ID number. | INT4 | 10 | 0 | — | BTCSTEPCNT |
|  | `SDLSTRTDT` | Scheduled start date for background job | DATS | 8 | 0 | — | BTCSDATE |
|  | `SDLSTRTTM` | Scheduled start time for background Job | TIMS | 6 | 0 | — | BTCSTIME |
|  | `BTCSYSTEM` | Target System to Run Background Job | CHAR | 32 | 0 | — | BTCTGTSYS |
|  | `SDLDATE` | Date of job/step scheduling | DATS | 8 | 0 | — | BTCSDLDATE |
|  | `SDLTIME` | Time of a scheduled job/step | TIMS | 6 | 0 | — | BTCSDLTIME |
|  | `SDLUNAME` | Initiator of job/step scheduling | CHAR | 12 | 0 | — | BTCSDLNM |
|  | `LASTCHDATE` | Date of last job change | DATS | 8 | 0 | — | BTCJCHDATE |
|  | `LASTCHTIME` | Time of last job change | TIMS | 6 | 0 | — | BTCJCHTIME |
|  | `LASTCHNAME` | Last job change made by | CHAR | 12 | 0 | — | BTCJCHNM |
|  | `RELDATE` | Release Date for Background Scheduling | DATS | 8 | 0 | — | BTCRELDT |
|  | `RELTIME` | Release time of scheduled background job | TIMS | 6 | 0 | — | BTCRELTM |
|  | `RELUNAME` | User that released scheduled batch job | CHAR | 12 | 0 | — | BTCRELNM |
|  | `STRTDATE` | Job start date | DATS | 8 | 0 | — | BTCXDATE |
|  | `STRTTIME` | Batch Job Start Time | TIMS | 6 | 0 | — | BTCXTIME |
|  | `ENDDATE` | Job start date | DATS | 8 | 0 | — | BTCXDATE |
|  | `ENDTIME` | Batch Job Start Time | TIMS | 6 | 0 | — | BTCXTIME |
|  | `PRDMINS` | Duration period (in minutes) for a batch job | NUMC | 2 | 0 | — | BTCPMIN |
|  | `PRDHOURS` | Duration period (in hours) for a batch job | NUMC | 2 | 0 | — | BTCPHOUR |
|  | `PRDDAYS` | Duration (in days) of DBA action | NUMC | 3 | 0 | — | BTCPDAY |
|  | `PRDWEEKS` | Duration period (in weeks) for a batch job | NUMC | 2 | 0 | — | BTCPWEEK |
|  | `PRDMONTHS` | Duration period (in months) for a batch job | NUMC | 2 | 0 | — | BTCPMNTH |
|  | `PERIODIC` | Periodic Jobs Indicator | CHAR | 1 | 0 | — | BTCPFLAG |
|  | `DELANFREP` | Job deletion indicator after processing | CHAR | 1 | 0 | — | BTCDELFLAG |
|  | `EMERGMODE` | Emergency Job operation indicator (content 'X') | CHAR | 1 | 0 | — | BTCEFLAG |
|  | `STATUS` | State of Background Job | CHAR | 1 | 0 | — | BTCSTATUS |
|  | `NEWFLAG` | New job ID creation flag | CHAR | 1 | 0 | — | BTCNEWFLAG |
|  | `AUTHCKNAM` | Background User Name for Authorization Check | CHAR | 12 | 0 | — | BTCAUTHNAM |
|  | `AUTHCKMAN` | Background client for authorization check | CLNT | 3 | 0 | — | BTCAUTHMAN |
|  | `SUCCNUM` | Number of successor job(s) | INT4 | 10 | 0 | — | BTCSNUM |
|  | `PREDNUM` | Number of previous jobs | INT4 | 10 | 0 | — | BTCPNUM |
|  | `JOBLOG` | TemSe object name | CHAR | 20 | 0 | — | RSTSONAME |
|  | `LASTSTRTDT` | Latest Execution Date for a Background Job | DATS | 8 | 0 | — | BTCLSDATE |
|  | `LASTSTRTTM` | Latest Execution Time for Background Job | TIMS | 6 | 0 | — | BTCLSTIME |
|  | `WPNUMBER` | Work process number | INT4 | 10 | 0 | — | BTCWPNO |
|  | `WPPROCID` | Work process ID | INT4 | 10 | 0 | — | BTCWPPID |
|  | `EVENTID` | Background Processing Event | CHAR | 32 | 0 | — | BTCEVENTID |
|  | `EVENTPARM` | Background Event Parameters (Such as, Jobname/Jobcount) | CHAR | 64 | 0 | — | BTCEVTPARM |
|  | `BTCSYSREAX` | Target System to Run Background Job | CHAR | 32 | 0 | — | BTCTGTSYS |
|  | `JOBCLASS` | Job classification | CHAR | 1 | 0 | — | BTCJOBCLAS |
|  | `PRIORITY` | Job priority | INT4 | 10 | 0 | — | BTCJOBPRIO |
|  | `EVENTCOUNT` | Event number | CHAR | 8 | 0 | — | BTCEVTCNT |
|  | `CHECKSTAT` | Job status check indicator for subsequent job start | CHAR | 1 | 0 | — | BTCCKSTAT |
|  | `CALENDARID` | Factory calendar ID for background processing | CHAR | 2 | 0 | — | BTCCALID |
|  | `PRDBEHAV` | Period behavior of jobs on non-workdays | CHAR | 1 | 0 | — | BTCPRDBHV |
|  | `EXECSERVER` | Server Name | CHAR | 20 | 0 | — | BTCSRVNAME |
|  | `EOMCORRECT` | Correction field for calc. job execution (end-of-mth, cal.) | INT4 | 10 | 0 | — | BTCEOMCORR |
|  | `CALCORRECT` | Correction field for calc. job execution (end-of-mth, cal.) | INT4 | 10 | 0 | — | BTCEOMCORR |
|  | `REAXSERVER` | Server Name | CHAR | 20 | 0 | — | BTCSRVNAME |
|  | `RECLOGSYS` | Logical system | CHAR | 10 | 0 | — | LOGSYS |
|  | `RECOBJTYPE` | Object Type | CHAR | 10 | 0 | — | SWO_OBJTYP |
|  | `RECOBJKEY` | Object key | CHAR | 70 | 0 | — | SWO_TYPEID |
|  | `RECDESCRIB` | Describe flag | CHAR | 10 | 0 | — | SWO_DESCRB |
|  | `TGTSRVGRP` | Server Group Name Background Processing | CHAR | 40 | 0 | — | BPSRVGRPN |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
