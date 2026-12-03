# TBTCO — SAP ECC 表结构

- **字段总数**: 58
- **所属模块**: ECC infra
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `JOBNAME` | Background job name | BTCJOB | — | CHAR | 32 | 0 |
| `JOBCOUNT` | Job ID | BTCJOBCNT | — | CHAR | 8 | 0 |
| `JOBGROUP` | Summary of jobs for a group | BTCJOBGRP | — | CHAR | 12 | 0 |
| `INTREPORT` | Name of internal report for batch job | BTCREP | — | CHAR | 40 | 0 |
| `STEPCOUNT` | Job step ID number. | BTCSTEPCNT | — | INT4 | 10 | 0 |
| `SDLSTRTDT` | Planned Start Date for Background Job | BTCSDATE | — | DATS | 8 | 0 |
| `SDLSTRTTM` | Planned start time for background Job | BTCSTIME | — | TIMS | 6 | 0 |
| `BTCSYSTEM` | Target System to Run Background Job | BTCTGTSYS | — | CHAR | 32 | 0 |
| `SDLDATE` | Date of job/step scheduling | BTCSDLDATE | — | DATS | 8 | 0 |
| `SDLTIME` | Time of a scheduled job/step | BTCSDLTIME | — | TIMS | 6 | 0 |
| `SDLUNAME` | Initiator of job/step scheduling | BTCSDLNM | — | CHAR | 12 | 0 |
| `LASTCHDATE` | Date of last job change | BTCJCHDATE | — | DATS | 8 | 0 |
| `LASTCHTIME` | Time of last job change | BTCJCHTIME | — | TIMS | 6 | 0 |
| `LASTCHNAME` | Last job change made by | BTCJCHNM | — | CHAR | 12 | 0 |
| `RELDATE` | Release Date for Background Scheduling | BTCRELDT | — | DATS | 8 | 0 |
| `RELTIME` | Release time of scheduled background job | BTCRELTM | — | TIMS | 6 | 0 |
| `RELUNAME` | User that released scheduled batch job | BTCRELNM | — | CHAR | 12 | 0 |
| `STRTDATE` | Job start date | BTCXDATE | — | DATS | 8 | 0 |
| `STRTTIME` | Batch job start time | BTCXTIME | — | TIMS | 6 | 0 |
| `ENDDATE` | Job start date | BTCXDATE | — | DATS | 8 | 0 |
| `ENDTIME` | Batch job start time | BTCXTIME | — | TIMS | 6 | 0 |
| `PRDMINS` | Duration period (in minutes) for a batch job | BTCPMIN | — | NUMC | 2 | 0 |
| `PRDHOURS` | Duration period (in hours) for a batch job | BTCPHOUR | — | NUMC | 2 | 0 |
| `PRDDAYS` | Duration (in days) of DBA action | BTCPDAY | — | NUMC | 3 | 0 |
| `PRDWEEKS` | Duration period (in weeks) for a batch job | BTCPWEEK | — | NUMC | 2 | 0 |
| `PRDMONTHS` | Duration period (in months) for a batch job | BTCPMNTH | — | NUMC | 2 | 0 |
| `PERIODIC` | Periodic Jobs Indicator | BTCPFLAG | — | CHAR | 1 | 0 |
| `DELANFREP` | Job deletion indicator after processing | BTCDELFLAG | — | CHAR | 1 | 0 |
| `EMERGMODE` | Emergency Job operation indicator (content 'X') | BTCEFLAG | — | CHAR | 1 | 0 |
| `STATUS` | State of Background Job | BTCSTATUS | — | CHAR | 1 | 0 |
| `NEWFLAG` | New job ID creation flag | BTCNEWFLAG | — | CHAR | 1 | 0 |
| `AUTHCKNAM` | Background User Name for Authorization Check | BTCAUTHNAM | — | CHAR | 12 | 0 |
| `AUTHCKMAN` | Background client for authorization check | BTCAUTHMAN | — | CLNT | 3 | 0 |
| `SUCCNUM` | Number of successor job(s) | BTCSNUM | — | INT4 | 10 | 0 |
| `PREDNUM` | Number of previous jobs | BTCPNUM | — | INT4 | 10 | 0 |
| `JOBLOG` | TemSe object name | RSTSONAME | — | CHAR | 20 | 0 |
| `LASTSTRTDT` | Latest Execution Date for a Background Job | BTCLSDATE | — | DATS | 8 | 0 |
| `LASTSTRTTM` | Latest Execution Time for Background Job | BTCLSTIME | — | TIMS | 6 | 0 |
| `WPNUMBER` | Work process number | BTCWPNO | — | INT4 | 10 | 0 |
| `WPPROCID` | Work process ID | BTCWPPID | — | INT4 | 10 | 0 |
| `EVENTID` | Background Processing Event | BTCEVENTID | — | CHAR | 32 | 0 |
| `EVENTPARM` | Background Event Parameters (Such as, Jobname/Jobcount) | BTCEVTPARM | — | CHAR | 64 | 0 |
| `BTCSYSREAX` | Target System to Run Background Job | BTCTGTSYS | — | CHAR | 32 | 0 |
| `JOBCLASS` | Job classification | BTCJOBCLAS | — | CHAR | 1 | 0 |
| `PRIORITY` | Job priority | BTCJOBPRIO | — | INT4 | 10 | 0 |
| `EVENTCOUNT` | Event number | BTCEVTCNT | — | CHAR | 8 | 0 |
| `CHECKSTAT` | Job status check indicator for subsequent job start | BTCCKSTAT | — | CHAR | 1 | 0 |
| `CALENDARID` | Factory Calendar ID for Background Processing | BTCCALID | — | CHAR | 2 | 0 |
| `PRDBEHAV` | Period behavior of jobs on non-workdays | BTCPRDBHV | — | CHAR | 1 | 0 |
| `EXECSERVER` | Server name | BTCSRVNAME | — | CHAR | 20 | 0 |
| `EOMCORRECT` | Correction field for calc. job execution (end-of-mth, cal.) | BTCEOMCORR | — | INT4 | 10 | 0 |
| `CALCORRECT` | Correction field for calc. job execution (end-of-mth, cal.) | BTCEOMCORR | — | INT4 | 10 | 0 |
| `REAXSERVER` | Server name | BTCSRVNAME | — | CHAR | 20 | 0 |
| `RECLOGSYS` | Logical system | LOGSYS | — | CHAR | 10 | 0 |
| `RECOBJTYPE` | Object Type | SWO_OBJTYP | — | CHAR | 10 | 0 |
| `RECOBJKEY` | Object key | SWO_TYPEID | — | CHAR | 70 | 0 |
| `RECDESCRIB` | Describe flag | SWO_DESCRB | — | CHAR | 10 | 0 |
| `TGTSRVGRP` | Server Group Name Background Processing | BPSRVGRPN | — | CHAR | 40 | 0 |
