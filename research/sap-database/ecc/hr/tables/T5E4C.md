# T5E4C — SAP ECC 表结构

- **字段总数**: 6
- **所属模块**: ECC hr
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `OCUPA` | Employment (IA and ID contribution) | PES_OCUPA | — | CHAR | 2 | 0 |
| `ENDDA` | End Date | ENDDA | — | DATS | 8 | 0 |
| `BEGDA` | Start Date | BEGDA | — | DATS | 8 | 0 |
| `ILTPC` | Sick leave contribution type | ILTPC | — | DEC | 5 | 3 |
| `IMSPC` | Contribution type for IMS | IMSPC | — | DEC | 5 | 3 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
