# TVC_FOLLOW_UP — SAP ECC 表结构

- **字段总数**: 6
- **所属模块**: ECC sd
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `ABPATTERN` | Action box pattern | CAS_ABPATTERN | — | NUMC | 4 | 0 |
| `ABFUNCTION` | Key for follow-up action in action box | CAS_ABFUNCTION | — | CHAR | 4 | 0 |
| `SORTNR` | Action box sort sequence in action | CAS_ABSORTNR | — | NUMC | 4 | 0 |
| `WF_TASK` | Task ID | SWW_TASK | — | CHAR | 14 | 0 |
| `ICON` | Icon: Name | CAS_ABICONNAME | — | CHAR | 30 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
