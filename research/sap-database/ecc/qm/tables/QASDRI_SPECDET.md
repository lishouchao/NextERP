# QASDRI_SPECDET — SAP ECC 表结构

- **字段总数**: 3
- **所属模块**: ECC qm
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `SPEC_DET_RULE` | Specification Determination Rule | QASDR_SPEC_DET_RULE | — | CHAR | 3 | 0 |
| `LOG_DEL` | Number of Days After Which Log Can Be Deleted | QASDR_LOG_DEL | — | NUMC | 4 | 0 |
| `LOG_ACTIVE` | Log Is Active | QASDR_LOG_ACTIVE | — | CHAR | 1 | 0 |
