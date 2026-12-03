# KNVP — SAP ECC 表结构

- **字段总数**: 14
- **所属模块**: ECC sd
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `KUNNR` | Customer Number | KUNNR | KNA1 | CHAR | 10 | 0 |
| `VKORG` | Sales Organization | VKORG | TVKO | CHAR | 4 | 0 |
| `VTWEG` | Distribution Channel | VTWEG | TVTW | CHAR | 2 | 0 |
| `SPART` | Division | SPART | TSPA | CHAR | 2 | 0 |
| `PARVW` | Partner Function | PARVW | TPAR | CHAR | 2 | 0 |
| `PARZA` | Partner counter | PARZA | — | NUMC | 3 | 0 |
| `KUNN2` | Customer number of business partner | KUNN2 | KNA1 | CHAR | 10 | 0 |
| `LIFNR` | Account Number of Vendor or Creditor | LIFNR | LFA1 | CHAR | 10 | 0 |
| `PERNR` | Personnel Number | PERNR_D | — | NUMC | 8 | 0 |
| `PARNR` | Number of contact person | PARNR | — | NUMC | 10 | 0 |
| `KNREF` | Customer description of partner (plant, storage location) | KNREF | — | CHAR | 30 | 0 |
| `DEFPA` | Default Partner | DEFPA | — | CHAR | 1 | 0 |
| `EFFECTIVE_DATE` | Field of type DATS | DATS | — | DATS | 8 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `KNA1` | `KUNNR`, `KUNN2` |
| `LFA1` | `LIFNR` |
| `T000` | `MANDT` |
| `TPAR` | `PARVW` |
| `TSPA` | `SPART` |
| `TVKO` | `VKORG` |
| `TVTW` | `VTWEG` |
