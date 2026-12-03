# T5CBY — SAP ECC 表结构

- **字段总数**: 6
- **所属模块**: ECC hr
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MOLGA` | Country Grouping | MOLGA | T500L | CHAR | 2 | 0 |
| `APPLI` | Subapplication code | P02_APPLI | — | CHAR | 2 | 0 |
| `DEBUG` | HR-CH: Debugger transaction for processing context | P02_DEBUG | TSTC | CHAR | 20 | 0 |
| `PLCHK` | HR-CH: PC schedule - check function module | P02_PLCHK | TFDIR | CHAR | 30 | 0 |
| `DFABG` | HR-CH: Default application area for processing context | P02_DFABG | T100A | CHAR | 20 | 0 |
| `VSPAR` | HR-CH: Transaction for PC parameter maint. in PC context | P02_VSPTA | TSTC | CHAR | 20 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `TSTC` | `DEBUG`, `VSPAR` |
| `T100A` | `DFABG` |
| `T500L` | `MOLGA` |
| `TFDIR` | `PLCHK` |
