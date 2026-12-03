# TSP02 — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table TSP02.

- **字段总数**: 35
- **主键字段**: 2
- **所属模块**: 基础设施(跨模块)
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `PJIDENT` | Spool request number | INT4 | 10 |
| 2 | `PJNUMMER` | Spool: output request number | INT2 | 5 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `PJIDENT` | Spool request number | INT4 | 10 | 0 | — | RSPOID |
| 🔑 | `PJNUMMER` | Spool: output request number | INT2 | 5 | 0 | — | RSPOPJNUM |
|  | `PJDEST` | Spool: Output device | CHAR | 4 | 0 | TSP03 | RSPOPNAME |
|  | `PJPAPER` | Spool: Format type | CHAR | 16 | 0 | TSP1D | RSPOPAPFAM |
|  | `PJPHYPAPER` | Format the Printer Actually Users | CHAR | 16 | 0 | TSP1D | RSPOPAPPHY |
|  | `PJCREATIME` | Time spool request was created | CHAR | 16 | 0 | — | RSPOCRETIM |
|  | `PJSTATUS` | Spool: Output request status | CHAR | 1 | 0 | — | RSPOPJSTAT |
|  | `PJINFO` | TemSe: General counter | INT2 | 5 | 0 | — | RSTSCNT |
|  | `PJCOPIES` | Number of copies | INT1 | 3 | 0 | — | RSPOCOPIES |
|  | `PJSTRTPAGE` | Spool: Start page for OTF printout | INT4 | 10 | 0 | — | RSPOSPAGE |
|  | `PJENDPAGE` | Spool: Last page for partial printout | INT4 | 10 | 0 | — | RSPOEPAGE |
|  | `PJOWNER` | User Name | CHAR | 12 | 0 | — | RSPOUSER |
|  | `PJFINADONE` | Number of output requests processed | INT2 | 5 | 0 | — | RSPOPJDONE |
|  | `PJFINASERR` | Spool: Number of output requests with problems | INT2 | 5 | 0 | — | RSPOPJSERR |
|  | `PJFINAHERR` | Spool: Number of output requests with errors (no printout) | INT2 | 5 | 0 | — | RSPOPJHERR |
|  | `PJHOSTID` | Host spooler ID for output request | CHAR | 20 | 0 | — | RSPOPJHID |
|  | `PJCLIENT` | Client for which object was created | CLNT | 3 | 0 | T000 | RSTSCLIENT |
|  | `PJSTRTTIME` | System log time stamp | CHAR | 16 | 0 | — | RSLGTIME |
|  | `PJAENDTIME` | System log time stamp | CHAR | 16 | 0 | — | RSLGTIME |
|  | `PJHENDTIME` | System log time stamp | CHAR | 16 | 0 | — | RSLGTIME |
|  | `PJINFOMSG` | Comment | CHAR | 50 | 0 | — | CHAR50 |
|  | `PJSIZE` | Print request size | INT4 | 10 | 0 | — | RSPOPJSIZE |
|  | `PJERRPROT` | Spool request number | INT4 | 10 | 0 | — | RSPOID |
|  | `PJPRIO` | Spool: Spool or print request priority | INT1 | 3 | 0 | — | RSPOPRIO |
|  | `PJREASON` | Reason for print request | CHAR | 1 | 0 | — | RSPOREASON |
|  | `PJTITLE` | Title of a spool request | CHAR | 68 | 0 | — | RSPOTITLE |
|  | `PJRECEIVER` | Spool: Recipient of spool request | CHAR | 12 | 0 | — | RSPORECEIV |
|  | `PJDIVISION` | Department | CHAR | 12 | 0 | — | RSPODIVISI |
|  | `PJTELENUM` | Telecommunications partner | CHAR | 30 | 0 | — | SKTELNR |
|  | `PJWORKHOST` | Host name | CHAR | 32 | 0 | — | RSPOHOST |
|  | `PJSERVER` | Application Server Instance | CHAR | 20 | 0 | — | MSNAME |
|  | `PJLFDDCOPY` | Copy count | INT1 | 3 | 0 | — | RSPODCOPY |
|  | `PJLFDPCOPY` | Copy counter | INT1 | 3 | 0 | — | RSPOPCOPY |
|  | `PJPOSNAME` | Spool: Long name of printers for host spooler | CHAR | 50 | 0 | — | RSPOPRNAME |
|  | `PJACTTIME` | System log time stamp | CHAR | 16 | 0 | — | RSLGTIME |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `TSP1D` | `PJPAPER`, `PJPHYPAPER` |
| `T000` | `PJCLIENT` |
| `TSP03` | `PJDEST` |
