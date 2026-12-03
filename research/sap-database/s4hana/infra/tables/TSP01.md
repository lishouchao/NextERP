# TSP01 — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table TSP01.

- **字段总数**: 47
- **主键字段**: 1
- **所属模块**: 基础设施(跨模块)
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `RQIDENT` | Spool request number | INT4 | 10 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `RQIDENT` | Spool request number | INT4 | 10 | 0 | — | RSPOID |
|  | `RQCLIENT` | Client for which object was created | CLNT | 3 | 0 | T000 | RSTSCLIENT |
|  | `RQ0NAME` | Spool request: Name | CHAR | 6 | 0 | — | RSPO0NAME |
|  | `RQ1NAME` | Spool request: Suffix 1 | CHAR | 4 | 0 | — | RSPO1NAME |
|  | `RQ2NAME` | Spool request: Suffix 2 | CHAR | 12 | 0 | — | RSPO2NAME |
|  | `RQOWNER` | User Name | CHAR | 12 | 0 | — | RSPOUSER |
|  | `RQCMODE` | External mode of an SAP dialog | CHAR | 1 | 0 | — | SAPMODE |
|  | `RQFINAL` | Spool request completed | CHAR | 1 | 0 | — | RSPOFINAL |
|  | `RQCRETIME` | Time a spool request was created | CHAR | 16 | 0 | — | RSPOCRTIME |
|  | `RQDELTIME` | Spool Request Deleted At | CHAR | 16 | 0 | — | RSPODLTIME |
|  | `RQREARULE` | TemSe: Read protection rule number | INT2 | 5 | 0 | — | RSTSREARUL |
|  | `RQDELRULE` | TemSe: Number of delete protection rule | INT2 | 5 | 0 | — | RSTSDELRUL |
|  | `RQAPPRULE` | TemSe: Number of add protection rule | INT2 | 5 | 0 | — | RSTSAPPRUL |
|  | `RQMODRULE` | TemSe: Number of change protection rule | INT2 | 5 | 0 | — | RSTSMODRUL |
|  | `RQ1DISPO` | Print immediately or later | CHAR | 1 | 0 | — | RSPO1DISPO |
|  | `RQ2DISPO` | Delete spool request automatically | CHAR | 1 | 0 | — | RSPO2DISPO |
|  | `RQ3DISPO` | Spool option 3: Automatic re-routing | CHAR | 1 | 0 | — | RSPO3DISPO |
|  | `RQDEST` | Spool: Output device | CHAR | 4 | 0 | TSP03 | RSPOPNAME |
|  | `RQCOPIES` | Number of copies | INT1 | 3 | 0 | — | RSPOCOPIES |
|  | `RQPRIO` | Spool: Spool or print request priority | INT1 | 3 | 0 | — | RSPOPRIO |
|  | `RQPAPER` | Spool: Format type | CHAR | 16 | 0 | TSP1D | RSPOPAPFAM |
|  | `RQPJREQ` | Spool: No. output requests for spool request total | INT2 | 5 | 0 | — | RSPOPJTOTL |
|  | `RQPJDONE` | Number of output requests processed | INT2 | 5 | 0 | — | RSPOPJDONE |
|  | `RQPJSERR` | Spool: Number of output requests with problems | INT2 | 5 | 0 | — | RSPOPJSERR |
|  | `RQPJHERR` | Spool: Number of output requests with errors (no printout) | INT2 | 5 | 0 | — | RSPOPJHERR |
|  | `RQWRITER` | TemSe: General counter | INT2 | 5 | 0 | — | RSTSCNT |
|  | `RQERROR` | Spool: Error status | CHAR | 1 | 0 | — | RSPOERROR |
|  | `RQO1NAME` | TemSe object name | CHAR | 20 | 0 | — | RSTSONAME |
|  | `RQO1PART` | TemSe: Number of the part of a TemSe object | INT2 | 5 | 0 | — | RSTSPART |
|  | `RQO1CLIE` | Client for which object was created | CLNT | 3 | 0 | T000 | RSTSCLIENT |
|  | `RQTITLE` | Title of a spool request | CHAR | 68 | 0 | — | RSPOTITLE |
|  | `RQDELETED` | Delete flag for spool requests | CHAR | 1 | 0 | — | RSPODELFLG |
|  | `RQSAPTITLE` | Print SAP cover page | CHAR | 1 | 0 | * | RSPOSAPTTL |
|  | `RQUNXTITLE` | Print operating system cover page | CHAR | 1 | 0 | — | RSPOUNXTTL |
|  | `RQRECEIVER` | Spool: Recipient of spool request | CHAR | 12 | 0 | — | RSPORECEIV |
|  | `RQDIVISION` | Department | CHAR | 12 | 0 | — | RSPODIVISI |
|  | `RQARCHTYPE` | Archive type (internal, not on screen) | CHAR | 1 | 0 | — | RSPOARCHTY |
|  | `RQARCHDEST` | Archiving device | CHAR | 4 | 0 | TSP03 | RSPOARCHDE |
|  | `RQARCHSTAT` | Spool: Archive status of spool request | CHAR | 1 | 0 | — | RSPOARCHST |
|  | `RQAUTH` | Value for authorization check | CHAR | 12 | 0 | — | RSPOAUTH |
|  | `RQISPROTOK` | Flag: Whether this request is a log for another request | CHAR | 1 | 0 | — | RSPOISPROT |
|  | `RQTELELAN` | Country/Region Key | CHAR | 3 | 0 | * | LAND1 |
|  | `RQTELENUM` | Telecommunications partner | CHAR | 30 | 0 | — | SKTELNR |
|  | `RQTELENUME` | Telecommunications partner | CHAR | 30 | 0 | — | SKTELNR |
|  | `RQMODTIME` | Last time a spool request was changed | CHAR | 16 | 0 | — | RSPOMODTIM |
|  | `RQDOCTYPE` | Spool: document type | CHAR | 6 | 0 | — | RSPODOCTYP |
|  | `RQPOSNAME` | Spool: Long name of printers for host spooler | CHAR | 50 | 0 | — | RSPOPRNAME |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `RQCLIENT`, `RQO1CLIE` |
| `TSP03` | `RQDEST`, `RQARCHDEST` |
| `TSP1D` | `RQPAPER` |
