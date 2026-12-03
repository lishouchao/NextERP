# PLSC — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table PLSC.

- **字段总数**: 26
- **主键字段**: 2
- **所属模块**: PP 生产计划
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `PLSCN` | Planning Scenario in Long-Term Planning | NUMC | 3 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `PLSCN` | Planning Scenario in Long-Term Planning | NUMC | 3 | 0 | — | PLSCN |
|  | `PSACT` | Planning Scenario Status | CHAR | 1 | 0 | — | PSACT |
|  | `PLSCT` | Planning Scenario Text | CHAR | 40 | 0 | — | PLSCT |
|  | `PDAT1` | Start Date of the Planning Period | DATS | 8 | 0 | — | PDAT1 |
|  | `PDAT2` | End Date of the Planning Period | DATS | 8 | 0 | — | PDAT2 |
|  | `MDATE` | Plng scenario: key date for chnge status of material master | DATS | 8 | 0 | — | MDATE |
|  | `SBFLG` | Long-term plnng: depend.reqmts for reorder point materials | CHAR | 1 | 0 | — | SBFLG |
|  | `SSTCK` | Opening stock for long-term planning | CHAR | 1 | 0 | — | SSTCK |
|  | `SSTFL` | Long term planning: average plant stock compiled | CHAR | 1 | 0 | — | SSTFL |
|  | `VERSA` | Active Version of Available Capacity | NUMC | 2 | 0 | TC36 | KAPVERSAKT |
|  | `FIXEL` | Long-term planning: include firmed issues and receipts | CHAR | 1 | 0 | — | FIXEL |
|  | `VRSIO` | Version number in the information structure | CHAR | 3 | 0 | P44V | VRSIO |
|  | `EISDT` | Date of last data transfer to the purchasing info system | DATS | 8 | 0 | — | EISDT |
|  | `VSBCO` | Inventory controlling version | CHAR | 3 | 0 | P44V | VRSIO_BCO |
|  | `BCODT` | Date of last data transfer to inventory controlling | DATS | 8 | 0 | — | BCODT |
|  | `FIXLO` | Long-term planning: switch off planning time fence | CHAR | 1 | 0 | — | FIXLO |
|  | `EINPL` | Long-term planning: single-item planning in scenario on/off | CHAR | 1 | 0 | — | EINPL |
|  | `KDAKZ` | Long-term planning: Consider sales orders? Yes/No | CHAR | 1 | 0 | — | KDAKZ |
|  | `FBAKZ` | Long-term planning:include firm purchase requisitions yes/no | CHAR | 1 | 0 | — | FBAKZ |
|  | `FPAKZ` | Long-term planning: Include firm planned orders yes/no | CHAR | 1 | 0 | — | FPAFL |
|  | `DIRKZ` | Long-term planning: Use direct production | CHAR | 1 | 0 | — | DIRKZ |
|  | `AVMKZ` | Long-term planning: Do not calculate scrap quantity | CHAR | 1 | 0 | — | AVMKZ |
|  | `LLSKZ` | Long-term planning: Use gross lot size | CHAR | 1 | 0 | — | LLSKZ |
|  | `LTPLS` | Long-term planning lot size procedure (gross) | CHAR | 2 | 0 | T439A | LTPLS |
|  | `LTPID` | Long-term planning: Selection ID for BOMs | CHAR | 2 | 0 | TCS41 | LTPID |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `P44V` | `VRSIO`, `VSBCO` |
| `T000` | `MANDT` |
| `T439A` | `LTPLS` |
| `TC36` | `VERSA` |
| `TCS41` | `LTPID` |
