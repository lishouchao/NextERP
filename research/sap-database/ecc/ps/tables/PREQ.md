# PREQ — SAP ECC 表结构

- **字段总数**: 4
- **所属模块**: ECC ps
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `PRIO_REQ` | Requirement Priority | PRIO_REQ | — | NUMC | 3 | 0 |
| `PRIOGR_URG` | Requirement Urgency Group | PRIOGR_URG | PGRURG | CHAR | 2 | 0 |
| `PRIO_ORG` | Organizational Priority | PRIO_ORG | PORG | CHAR | 1 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `PGRURG` | `PRIOGR_URG` |
| `PORG` | `PRIO_ORG` |
| `T000` | `MANDT` |
