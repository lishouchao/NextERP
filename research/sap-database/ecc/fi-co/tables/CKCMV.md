# CKCMV — SAP ECC 表结构

- **字段总数**: 9
- **所属模块**: ECC fi-co
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | — | CLNT | 3 | 0 |
| `MODEL_VAL` | Costing Model: Model Instance | CKI_MODELINSTANCE | — | NUMC | 15 | 0 |
| `MODEL` | Costing Model | CK_COSTMODEL | — | CHAR | 10 | 0 |
| `USER_CREATE` | User Name | UNAME | — | CHAR | 12 | 0 |
| `DATE_CREATE` | Date | DATUM | — | DATS | 8 | 0 |
| `TIME_CREATE` | Time | UZEIT | — | TIMS | 6 | 0 |
| `CONTAINER_ID` | Costing Model: ID for Characteristic Storage | CK_CONTAINER_ID | — | CHAR | 70 | 0 |
| `LOG_HANDLE` | Application Log: Log Handle | BALLOGHNDL | — | CHAR | 22 | 0 |
| `NO_BDS` | Checkbox | XFELD | — | CHAR | 1 | 0 |
