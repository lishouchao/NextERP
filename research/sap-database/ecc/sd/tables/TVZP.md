# TVZP — SAP ECC 表结构

- **字段总数**: 8
- **所属模块**: ECC sd
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | — | CLNT | 3 | 0 |
| `PLAVO` | Planning delivery schedule instruction | PLAVO | — | CHAR | 4 | 0 |
| `PLALI` | Planning delivery schedule lines relevant for delivery | PLALI | — | CHAR | 1 | 0 |
| `BAGUE` | Base date for planning delivery schedule generation | BAGUE | — | CHAR | 1 | 0 |
| `PLAGT` | Date type for validity period of delivery schedule split | PLAGT | — | CHAR | 1 | 0 |
| `PLAGD` | Validity period for delivery schedule split | PLAGD | — | NUMC | 3 | 0 |
| `PLAUE` | Adopt schedule lines from previous planning dlv. sched. | PLAUE | — | CHAR | 1 | 0 |
| `ASPAU` | Automatic planning dlv. sched. with new forecast dlv. sched. | ASPAU | — | CHAR | 1 | 0 |
