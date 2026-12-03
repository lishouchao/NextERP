# T52RELID — SAP ECC 表结构

- **字段总数**: 3
- **所属模块**: ECC hr
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `RELID` | Area identifier for cluster in tables PCLx | RELID_PCL | — | CHAR | 2 | 0 |
| `TYPENAME` | Type name in dictionary for HR cluster tables PCLx | HRPCLX_TYPE | — | CHAR | 30 | 0 |
| `VERSION` | Version in cluster files | PVRSN | — | CHAR | 2 | 0 |
