# EDID4 — SAP ECC 表结构

- **字段总数**: 9
- **所属模块**: ECC infra
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | — | CLNT | 3 | 0 |
| `DOCNUM` | IDoc number | EDI_DOCNUM | — | NUMC | 16 | 0 |
| `COUNTER` | Counter in cluster table | EDI_CLUSTC | — | NUMC | 3 | 0 |
| `SEGNUM` | Number of SAP segment | IDOCDSGNUM | — | NUMC | 6 | 0 |
| `SEGNAM` | Name of SAP segment | EDI_SEGNAM | — | CHAR | 30 | 0 |
| `PSGNUM` | Number of the hierarchically higher SAP segment | EDI_PSGNUM | — | NUMC | 6 | 0 |
| `HLEVEL` | Hierarchy level | EDI_HLEVEL | — | NUMC | 2 | 0 |
| `DTINT2` | Length field for VARC field | EDI_DTINT2 | — | INT2 | 5 | 0 |
| `SDATA` | Application data | EDI_SDATA | — | LCHR | 1000 | 0 |
