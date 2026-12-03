# TVTR — SAP ECC 表结构

- **字段总数**: 4
- **所属模块**: ECC sd
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | T000 | CLNT | 3 | 0 |
| `VKTRA` | Mode of transport | VKTRA | — | CHAR | 2 | 0 |
| `VKTRT` | Dangerous Goods - Mode-of-Transport Category | THME_MOT | THM151 | NUMC | 2 | 0 |
| `OIJMTI` | OIL-TSW: TSW mode of transport indicator | OIJ_TSWMTI | — | CHAR | 1 | 0 |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
| `THM151` | `VKTRT` |
