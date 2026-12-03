# ADRCITY — SAP ECC 表结构

- **字段总数**: 5
- **所属模块**: ECC common
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `CLIENT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `COUNTRY` | Country Key | LAND1 | T005 | CHAR | 3 | 0 |
| `CITY_CODE` | City Code for City/Street File | CITY_CODE | — | CHAR | 12 | 0 |
| `COMMU_CODE` | Municipality key | COMMU_CODE | — | CHAR | 15 | 0 |
| `FLAG_STRTS` | Flag: Street directory exists | FLAG_STRTS | — | CHAR | 1 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `CLIENT` |
| `T005` | `COUNTRY` |
