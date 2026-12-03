# QPMK — SAP ECC 表结构

- **字段总数**: 6
- **所属模块**: ECC qm
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `ZAEHLER` | Plant for the Master Inspection Characteristic | QZAEHLER | — | CHAR | 4 | 0 |
| `MKMNR` | Master Inspection Characteristics | QMERKNR | — | CHAR | 8 | 0 |
| `VERSION` | Version Number of the Master Inspection Characteristic | QVERSNRMK | — | CHAR | 6 | 0 |
| `WERKS` | Plant | WERKS_D | T001W | CHAR | 4 | 0 |
| `GUELTIGAB` | Valid-From Date | DATUV | — | DATS | 8 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T001W` | `WERKS` |
