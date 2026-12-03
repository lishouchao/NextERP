# T5C2K — SAP ECC 表结构

- **字段总数**: 9
- **所属模块**: ECC hr
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `KANTO` | Tax canton | P02_CQKAN | T5C2F | CHAR | 2 | 0 |
| `QSTAB` | Withholding Tax Scale | P02_CQTAB | — | CHAR | 6 | 0 |
| `LSVAR` | Processing variants | P02_LSVAR | — | CHAR | 2 | 0 |
| `DATEI` | File description | P02_DATEI | — | CHAR | 6 | 0 |
| `FOLGE` | Sequential number | P02_FOLGE | — | NUMC | 1 | 0 |
| `SPALT` | Column number | P02_SPALT | — | NUMC | 2 | 0 |
| `QSTBT` | WhT pay scale indicator BWA | P02_QSTBT | — | CHAR | 10 | 0 |
| `QSTBG` | WhT sex BWA | P02_QSTBG | — | CHAR | 1 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `T5C2F` | `KANTO` |
