# T5C1A — SAP ECC 表结构

- **字段总数**: 14
- **所属模块**: ECC hr
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `AHVPF` | AHV/UI obligation | AHVPF | — | CHAR | 1 | 0 |
| `AHPFJ` | AHV/EO/ALV/IV liability | P02_AHPF | — | NUMC | 1 | 0 |
| `AHPFE` | AHV/EO/ALV/IV liability | P02_AHPF | — | NUMC | 1 | 0 |
| `AHPFR` | AHV/EO/IV liability - pensioner | P02_AHPR | — | NUMC | 1 | 0 |
| `IVPFJ` | AHV/EO/ALV/IV liability | P02_AHPF | — | NUMC | 1 | 0 |
| `IVPFE` | AHV/EO/ALV/IV liability | P02_AHPF | — | NUMC | 1 | 0 |
| `IVPFR` | AHV/EO/IV liability - pensioner | P02_AHPR | — | NUMC | 1 | 0 |
| `EOPFJ` | AHV/EO/ALV/IV liability | P02_AHPF | — | NUMC | 1 | 0 |
| `EOPFE` | AHV/EO/ALV/IV liability | P02_AHPF | — | NUMC | 1 | 0 |
| `EOPFR` | AHV/EO/IV liability - pensioner | P02_AHPR | — | NUMC | 1 | 0 |
| `ALPFJ` | AHV/EO/ALV/IV liability | P02_AHPF | — | NUMC | 1 | 0 |
| `ALPFE` | AHV/EO/ALV/IV liability | P02_AHPF | — | NUMC | 1 | 0 |
| `ALPFR` | AHV/EO/ALV/IV liability | P02_AHPF | — | NUMC | 1 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
