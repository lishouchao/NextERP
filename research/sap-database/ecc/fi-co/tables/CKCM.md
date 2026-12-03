# CKCM — SAP ECC 表结构

- **字段总数**: 14
- **所属模块**: ECC fi-co
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | — | CLNT | 3 | 0 |
| `MODEL` | Costing Model | CK_COSTMODEL | — | CHAR | 10 | 0 |
| `MODELCAT` | Costing Model: Model Type | CKI_MODELCAT | — | CHAR | 4 | 0 |
| `KOKRS` | Controlling Area | KOKRS | — | CHAR | 4 | 0 |
| `BZOBJ` | Reference Object | CK_OBJ | TCK23 | CHAR | 1 | 0 |
| `CFCAT` | Costing: Characteristic Storage Type | CK_CHAR_FILE_CAT | — | CHAR | 2 | 0 |
| `LOGIC` | Costing: Characteristic Logic | CK_CHARACT_LOGIC | — | CHAR | 2 | 0 |
| `TEMPLATE` | Template | ABC_TEMPL | — | CHAR | 10 | 0 |
| `TEMPLATE_CLASS` | Valid Environments | ABC_CLASS | — | CHAR | 3 | 0 |
| `UNAME_CREATE` | Costing Model: Created By | CK_CMUSERNAME | — | CHAR | 12 | 0 |
| `DATE_CREATE` | Costing Model: Date on Which Model Was Created | CK_CMDATE | — | DATS | 8 | 0 |
| `UNAME_CHANGE` | Costing Model: Name of Person Making Last Change | CKCMUSER_CHANGE | — | CHAR | 12 | 0 |
| `DATE_CHANGE` | Costing Model: Date of Last Change | CKCMDATE_CHANGE | — | DATS | 8 | 0 |
| `TIME_CHANGE` | Costing Model: Time of Last Change | CKCMTIME_CHANGE | — | TIMS | 6 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `TCK23` | `BZOBJ` |
