# TSP01 — SAP ECC 表结构

- **字段总数**: 47
- **所属模块**: ECC infra
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `RQIDENT` | Spool request number | RSPOID | — | INT4 | 10 | 0 |
| `RQCLIENT` | Client for which object was generated | RSTSCLIENT | T000 | CLNT | 3 | 0 |
| `RQ0NAME` | Spool request: Name | RSPO0NAME | — | CHAR | 6 | 0 |
| `RQ1NAME` | Spool request: Suffix 1 | RSPO1NAME | — | CHAR | 4 | 0 |
| `RQ2NAME` | Spool request: Suffix 2 | RSPO2NAME | — | CHAR | 12 | 0 |
| `RQOWNER` | User name | RSPOUSER | — | CHAR | 12 | 0 |
| `RQCMODE` | External mode of an SAP dialog | SAPMODE | — | CHAR | 1 | 0 |
| `RQFINAL` | Spool request completed | RSPOFINAL | — | CHAR | 1 | 0 |
| `RQCRETIME` | Time a spool request was created | RSPOCRTIME | — | CHAR | 16 | 0 |
| `RQDELTIME` | Spool Request Deleted At | RSPODLTIME | — | CHAR | 16 | 0 |
| `RQREARULE` | TemSe: Read protection rule number | RSTSREARUL | — | INT2 | 5 | 0 |
| `RQDELRULE` | TemSe: Number of delete protection rule | RSTSDELRUL | — | INT2 | 5 | 0 |
| `RQAPPRULE` | TemSe: Number of add protection rule | RSTSAPPRUL | — | INT2 | 5 | 0 |
| `RQMODRULE` | TemSe: Number of change protection rule | RSTSMODRUL | — | INT2 | 5 | 0 |
| `RQ1DISPO` | Print immediately or later | RSPO1DISPO | — | CHAR | 1 | 0 |
| `RQ2DISPO` | Delete spool request automatically | RSPO2DISPO | — | CHAR | 1 | 0 |
| `RQ3DISPO` | Spool option 3: Automatic re-routing | RSPO3DISPO | — | CHAR | 1 | 0 |
| `RQDEST` | Spool: Output device | RSPOPNAME | TSP03 | CHAR | 4 | 0 |
| `RQCOPIES` | Number of copies | RSPOCOPIES | — | INT1 | 3 | 0 |
| `RQPRIO` | Spool: Spool or print request priority | RSPOPRIO | — | INT1 | 3 | 0 |
| `RQPAPER` | Spool: Format type | RSPOPAPFAM | TSP1D | CHAR | 16 | 0 |
| `RQPJREQ` | Spool: No. output requests for spool request total | RSPOPJTOTL | — | INT2 | 5 | 0 |
| `RQPJDONE` | Number of output requests processed | RSPOPJDONE | — | INT2 | 5 | 0 |
| `RQPJSERR` | Spool: Number of output requests with problems | RSPOPJSERR | — | INT2 | 5 | 0 |
| `RQPJHERR` | Spool: Number of output requests with errors (no printout) | RSPOPJHERR | — | INT2 | 5 | 0 |
| `RQWRITER` | TemSe: General counter | RSTSCNT | — | INT2 | 5 | 0 |
| `RQERROR` | Spool: Error status | RSPOERROR | — | CHAR | 1 | 0 |
| `RQO1NAME` | TemSe object name | RSTSONAME | — | CHAR | 20 | 0 |
| `RQO1PART` | TemSe: Number of the part of a TemSe object | RSTSPART | — | INT2 | 5 | 0 |
| `RQO1CLIE` | Client for which object was generated | RSTSCLIENT | T000 | CLNT | 3 | 0 |
| `RQTITLE` | Title of a spool request | RSPOTITLE | — | CHAR | 68 | 0 |
| `RQDELETED` | Delete flag for spool requests | RSPODELFLG | — | CHAR | 1 | 0 |
| `RQSAPTITLE` | Print SAP cover page | RSPOSAPTTL | — | CHAR | 1 | 0 |
| `RQUNXTITLE` | Print operating system cover page | RSPOUNXTTL | — | CHAR | 1 | 0 |
| `RQRECEIVER` | Spool: Recipient of spool request | RSPORECEIV | — | CHAR | 12 | 0 |
| `RQDIVISION` | Department | RSPODIVISI | — | CHAR | 12 | 0 |
| `RQARCHTYPE` | Archive type (internal, not on screen) | RSPOARCHTY | — | CHAR | 1 | 0 |
| `RQARCHDEST` | Archiving device | RSPOARCHDE | TSP03 | CHAR | 4 | 0 |
| `RQARCHSTAT` | Spool: Archive status of spool request | RSPOARCHST | — | CHAR | 1 | 0 |
| `RQAUTH` | Value for authorization check | RSPOAUTH | — | CHAR | 12 | 0 |
| `RQISPROTOK` | Flag: Whether this request is a log for another request | RSPOISPROT | — | CHAR | 1 | 0 |
| `RQTELELAN` | Country Key | LAND1 | — | CHAR | 3 | 0 |
| `RQTELENUM` | Telecommunications partner | SKTELNR | — | CHAR | 30 | 0 |
| `RQTELENUME` | Telecommunications partner | SKTELNR | — | CHAR | 30 | 0 |
| `RQMODTIME` | Last time a spool request was changed | RSPOMODTIM | — | CHAR | 16 | 0 |
| `RQDOCTYPE` | Spool: document type | RSPODOCTYP | — | CHAR | 6 | 0 |
| `RQPOSNAME` | Spool: Long name of printers for host spooler | RSPOPRNAME | — | CHAR | 50 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `RQCLIENT`, `RQO1CLIE` |
| `TSP03` | `RQDEST`, `RQARCHDEST` |
| `TSP1D` | `RQPAPER` |
