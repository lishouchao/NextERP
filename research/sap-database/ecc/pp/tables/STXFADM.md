# STXFADM — SAP ECC 表结构

- **字段总数**: 11
- **所属模块**: ECC pp
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `FORMNAME` | Smart Forms: Form Name | TDSFNAME | — | CHAR | 30 | 0 |
| `MASTERLANG` | Language Key | SPRAS | — | LANG | 1 | 0 |
| `DEVCLASS` | Package | DEVCLASS | — | CHAR | 30 | 0 |
| `VERSION` | Version | TDVERSION | — | NUMC | 5 | 0 |
| `FIRSTUSER` | Created by | TDFUSER | — | CHAR | 12 | 0 |
| `FIRSTDATE` | Date created | TDFDATE | — | DATS | 8 | 0 |
| `FIRSTTIME` | Time Created | TDFTIME | — | TIMS | 6 | 0 |
| `LASTUSER` | Last changed by | TDLUSER | — | CHAR | 12 | 0 |
| `LASTDATE` | Changed On | TDLDATE | — | DATS | 8 | 0 |
| `LASTTIME` | Last Changed at | TDLTIME | — | TIMS | 6 | 0 |
| `FORMTYPE` | SAP Smart Forms: Smart Form type | TDSFTYPE | — | CHAR | 1 | 0 |
