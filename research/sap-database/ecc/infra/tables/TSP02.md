# TSP02 — SAP ECC 表结构

- **字段总数**: 7
- **所属模块**: ECC infra
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `PJIDENT` | Spool request number | RSPOID | — | INT4 | 10 | 0 |
| `PJNUMMER` | Spool: output request number | RSPOPJNUM | — | INT2 | 5 | 0 |
| `PJDEST` | Spool: Output device | RSPOPNAME | TSP03 | CHAR | 4 | 0 |
| `PJPAPER` | Spool: Format type | RSPOPAPFAM | TSP1D | CHAR | 16 | 0 |
| `PJPHYPAPER` | Format the Printer Actually Users | RSPOPAPPHY | TSP1D | CHAR | 16 | 0 |
| `PJCREATIME` | Time spool request was created | RSPOCRETIM | — | CHAR | 16 | 0 |
| `PJSTATUS` | Spool: Output request status | RSPOPJSTAT | — | CHAR | 1 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `TSP1D` | `PJPAPER`, `PJPHYPAPER` |
| `TSP03` | `PJDEST` |
