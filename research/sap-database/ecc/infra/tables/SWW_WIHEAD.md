# SWW_WIHEAD — SAP ECC 表结构

- **字段总数**: 70
- **所属模块**: ECC infra
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `WI_ID` | Work item ID | SWW_WIID | — | NUMC | 12 | 0 |
| `WI_TYPE` | Workflow: Step Type | SWFRWITYPE | — | CHAR | 1 | 0 |
| `WI_CREATOR` | Creator of a work item | SWW_OBJID | — | CHAR | 90 | 0 |
| `WI_LANG` | Language for Texts of a Work Item | SWW_LANG | — | LANG | 1 | 0 |
| `WI_TEXT` | Work item text | SWW_WITEXT | — | CHAR | 120 | 0 |
| `WI_RHTEXT` | Short Text from Task | SWW_RHTEXT | — | CHAR | 40 | 0 |
| `WI_STAT` | Processing Status of a Work Item | SWW_WISTAT | — | CHAR | 12 | 0 |
| `WI_CD` | Creation Date of Work Item | SWW_CD | — | DATS | 8 | 0 |
| `WI_CT` | Creation Time of Work Item | SWW_CT | — | TIMS | 6 | 0 |
| `WI_AED` | End Date of Work Item | SWW_AED | — | DATS | 8 | 0 |
| `WI_AAGENT` | Actual Agent of Work Item | SWW_AAGENT | — | CHAR | 12 | 0 |
| `WI_AADDR` | Key for BOR Object of Type ADDRESS (SWWADDRKEY) | SWWADDRESS | — | CHAR | 28 | 0 |
| `WI_CRUSER` | User Who Created the Work Item | SWW_CRUSER | — | CHAR | 12 | 0 |
| `WI_CRADDR` | Key for BOR Object of Type ADDRESS (SWWADDRKEY) | SWWADDRESS | — | CHAR | 28 | 0 |
| `WI_CHCKWI` | Superordinate Work Item | SWW_CHCKWI | SWWWIHEAD | NUMC | 12 | 0 |
| `WI_CBFB` | Callback Function Module for Work Item Feedback | SWW_CBFB | — | CHAR | 30 | 0 |
| `WI_RH_TASK` | Task ID | SWW_TASK | — | CHAR | 14 | 0 |
| `WI_PRIO` | Priority of a Work Item | SWW_PRIO | — | NUMC | 1 | 0 |
| `WI_CONFIRM` | Indicator showing that end of processing must be confirmed | SWW_WICONF | — | CHAR | 1 | 0 |
| `WI_COMP_EV` | Indicator Denoting That Completion By Event Is Possible | SWW_COMPEV | — | CHAR | 1 | 0 |
| `WI_FORW_BY` | (Last) forwarder of work item | SWW_FORWBY | — | CHAR | 12 | 0 |
| `WI_DISABLE` | Flag: Work item is currently locked | SWW_DISABL | — | CHAR | 1 | 0 |
| `WI_REJECT` | Indicator Denoting that Work Item Can Be Rejected by Agent | SWW_REJECT | — | CHAR | 1 | 0 |
| `TCLASS` | Classification of Tasks | HR_TASK_CL | T77TC | CHAR | 12 | 0 |
| `NOTE_EXIST` | Indicator Denoting that At Least One Note Exists for the WI | SWW_NOTEEX | — | CHAR | 1 | 0 |
| `NOTIFY` | Flag: Whether a Notification of Completion Is To Be Sent | SWW_NOTIFY | — | CHAR | 1 | 0 |
| `RETRY_CNT` | Retries for Work Items with Temporary Errors | SWW_RETCNT | — | NUMC | 2 | 0 |
| `MAX_RETRY` | Retries for Work Items with Temporary Errors | SWW_RETCNT | — | NUMC | 2 | 0 |
| `RC_MODELED` | Indicator whether return code modeled in step definition | SWW_RCMODL | — | CHAR | 1 | 0 |
| `CB_DONE` | Status Transition for Executed Work Item Completed | SWW_CBDONE | — | CHAR | 1 | 0 |
| `HANDLE` | ID of Workflow Trace | SWT_HANDL_ | — | NUMC | 12 | 0 |
| `SYNCCHAIN` | Flag: WI Is Part of a Synchronous Processing Chain | SWW_CHAIN | — | CHAR | 1 | 0 |
| `NO_DEADL` | Flag Denoting Whether WI Contains Deadline Data | SWW_DEADFL | — | CHAR | 1 | 0 |
| `WI_DH_STAT` | Deadline Status of a Work Item | SWW_WIDHST | SWWDHSTEXT | NUMC | 4 | 0 |
| `WI_RELEASE` | Release of SAP System | SYSAPRL | — | CHAR | 4 | 0 |
| `WLC_DISPL` | Display of WI in WLC modeled in step definition | SWW_MODDIS | — | CHAR | 1 | 0 |
| `WI_RESTLOG` | Minimize Number of Entries in Workflow Log | SWD_NOLOG | — | CHAR | 1 | 0 |
| `REMOTE_ID` | Work item ID | SWW_WIID | — | NUMC | 12 | 0 |
| `REMOTE_SYS` | Logical system | LOGSYS | TBDLS | CHAR | 10 | 0 |
| `STATUS_EVT` | Flag: Whether Event STATUS_CHANGED Is To Be Triggered (FIs) | SWW_STAEVT | — | CHAR | 1 | 0 |
| `TIMEOUT` | Time Interval Between Creation of Work Item and Timeout | SWD_BI_W_O | — | INT4 | 10 | 0 |
| `WF_TYPE` | Type of Workflow Definition: Standard, Checklist, Ad Hoc, .. | SWD_WFTYPE | — | NUMC | 4 | 0 |
| `WLC_FLAGS` | WF: Internal, conversion of 4-byte integer <-> 4-byte hex. | SWA_X4 | — | RAW | 4 | 0 |
| `XMLPROT` | Transfer Format Used In Web Activity | SWD_XMLPRT | — | NUMC | 2 | 0 |
| `WAIT4CB` | Wait For Feedback By XML | SWD_WAIT4C | — | CHAR | 1 | 0 |
| `TOP_WI_ID` | Workflow: Unique ID of Top-Level Instance (6.1/get) | SWFRTWIID | — | NUMC | 12 | 0 |
| `DEF_GUID` | Workflow: Unique ID of Step Definition (6.1/get) | SWFRDGUID | — | CHAR | 40 | 0 |
| `EXEC_TIME` | Workflow: De Facto Execution Time in Sec (6.1/get) | SWFREXECTM | — | INT4 | 10 | 0 |
| `NOTE_COUNT` | Number of Attachments | SWFRNOTECN | — | INT4 | 10 | 0 |
| `PRS_PROFIL` | Type of Persistence Profile | SWD_PERSID | — | NUMC | 4 | 0 |
| `CREA_TMP` | Workflow: Creation Time Stamp | SWFRCRETS | — | DEC | 21 | 7 |
| `CHECK_STAT` | Workflow: Status of Post Condition/Wait Condition | SWW_CHKSTA | — | NUMC | 2 | 0 |
| `BTC_PROCES` | Workflow: Background Processing Active for Item | SWW_BTCPRO | — | NUMC | 2 | 0 |
| `MAX_COUNT` | Number of Events to Be Received | SWW_MCNT | — | NUMC | 4 | 0 |
| `ACT_COUNT` | Current Number of Events Received | SWW_ACNT | — | NUMC | 4 | 0 |
| `NODE_TYPE` | Node Type | SWD_NODETP | — | CHAR | 1 | 0 |
| `APPL` | Source application for work queue | SWZ_APPL | — | CHAR | 30 | 0 |
| `DEF_TASK` | Default task for work queue | SWZ_DFTASK | — | CHAR | 14 | 0 |
| `RELEASED` | Indicator Denoting Whether Entire Work Queue Is Released | SWZ_AIREL | — | CHAR | 1 | 0 |
| `MCOA1` | Search term for matchcode use | SWZ_MCOA1 | — | CHAR | 30 | 0 |
| `APPLEXFUNC` | Function module for executing a work queue | SWZ_EXEFCT | — | CHAR | 30 | 0 |
| `BLOCK_GUID` | Workflow: Guid for Block | SWW_BLGUID | — | CHAR | 32 | 0 |
| `BLOCKTYPE` | WFM: Block Type | SWP_BLOCKTYPE | — | NUMC | 4 | 0 |
| `PARENT_WI` | Parent of a Work Item | SWFRPARWI | — | NUMC | 12 | 0 |
| `RNDNUMBER` | Workflow: Random Number | SWF_RNDNUM | — | NUMC | 2 | 0 |
| `WFD_ID` | Number of workflow definition | SWD_WFD_ID | — | CHAR | 10 | 0 |
| `WFD_VERSION` | Version | SWD_VERSIO | — | CHAR | 4 | 0 |
| `WFD_EXETYP` | Workflow Type | SWD_EXETYP | — | CHAR | 1 | 0 |
| `PROCCAT` | Process Category | SWD_PROCCAT | — | CHAR | 10 | 0 |
| `TOP_TASK` | Task Identifier of Top-Level Task | SWW_TOP_TASK | — | CHAR | 14 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `SWWDHSTEXT` | `WI_DH_STAT` |
| `SWWWIHEAD` | `WI_CHCKWI` |
| `T77TC` | `TCLASS` |
| `TBDLS` | `REMOTE_SYS` |
