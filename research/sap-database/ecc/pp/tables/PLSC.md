# PLSC — SAP ECC 表结构

- **字段总数**: 18
- **所属模块**: ECC pp
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `PLSCN` | Planning Scenario of Long-Term Planning | PLSCN | — | NUMC | 3 | 0 |
| `PSACT` | Planning scenario status | PSACT | — | CHAR | 1 | 0 |
| `PLSCT` | Planning scenario description | PLSCT | — | CHAR | 40 | 0 |
| `PDAT1` | Start of the planning period | PDAT1 | — | DATS | 8 | 0 |
| `PDAT2` | End of planning period | PDAT2 | — | DATS | 8 | 0 |
| `MDATE` | Plng scenario: key date for chnge status of material master | MDATE | — | DATS | 8 | 0 |
| `SBFLG` | Long-term plnng: depend.reqmts for reorder point materials | SBFLG | — | CHAR | 1 | 0 |
| `SSTCK` | Opening stock for long-term planning | SSTCK | — | CHAR | 1 | 0 |
| `SSTFL` | Long term planning: average plant stock compiled | SSTFL | — | CHAR | 1 | 0 |
| `VERSA` | Active version of available capacity | KAPVERSAKT | TC36 | NUMC | 2 | 0 |
| `FIXEL` | Long-term planning: include firmed issues and receipts | FIXEL | — | CHAR | 1 | 0 |
| `VRSIO` | Version number in the information structure | VRSIO | P44V | CHAR | 3 | 0 |
| `EISDT` | Date of last data transfer to the purchasing info system | EISDT | — | DATS | 8 | 0 |
| `VSBCO` | Inventory controlling version | VRSIO_BCO | P44V | CHAR | 3 | 0 |
| `BCODT` | Date of last data transfer to inventory controlling | BCODT | — | DATS | 8 | 0 |
| `FIXLO` | Long-term planning: switch off planning time fence | FIXLO | — | CHAR | 1 | 0 |
| `EINPL` | Long-term planning: single-item planning in scenario on/off | EINPL | — | CHAR | 1 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `P44V` | `VRSIO`, `VSBCO` |
| `T000` | `MANDT` |
| `TC36` | `VERSA` |
