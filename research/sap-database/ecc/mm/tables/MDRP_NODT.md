# MDRP_NODT — SAP ECC 表结构

- **字段总数**: 8
- **所属模块**: ECC mm
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `NODETYPE` | Node type: supply chain network | NODETYPE | — | CHAR | 3 | 0 |
| `ICONBIG` | Icon in text fields (substitute display, alias) | ICON_D | — | CHAR | 4 | 0 |
| `ICONMIDDLE` | Icon in text fields (substitute display, alias) | ICON_D | — | CHAR | 4 | 0 |
| `ICONSMALL` | Icon in text fields (substitute display, alias) | ICON_D | — | CHAR | 4 | 0 |
| `PLANTFLG` | Indicator: node = plant | PLANTFLG | — | CHAR | 1 | 0 |
| `SUPPFLG` | Indicator node = vendor | SUPPFLG | — | CHAR | 1 | 0 |
| `CUSTFLG` | Indicator: node = customer | CUSTFLG | — | CHAR | 1 | 0 |
| `STOCKFLG` | Indicator: node = warehouse | STOCKFLG | — | CHAR | 1 | 0 |
