# T5D5E — SAP ECC 表结构

- **字段总数**: 10
- **所属模块**: ECC hr
- **数据来源**: leanx.eu（公开 ECC 时代 DDIC 参考）
- **注**: 主键判定为启发式（常见键字段名匹配），以 SE11 为准

## 字段结构

| 字段 | 说明 | 数据元素 | 检查表 | 类型 | 长度 | 小数 |
|------|------|----------|--------|------|------|------|
| `MANDT` | Client | MANDT | — | CLNT | 3 | 0 |
| `MGKEY` | Notification Reason Key | VMGKY | — | NUMC | 2 | 0 |
| `MELGR` | Number of Notification Reason | MELGR | — | NUMC | 3 | 0 |
| `MTATB` | Reason for Notification | MTATB | — | NUMC | 2 | 0 |
| `SAART` | Reason for Notification | MTATB | — | NUMC | 2 | 0 |
| `DIFMG` | Notification Reason for Difference Notifications | DIFFM | — | NUMC | 3 | 0 |
| `DIFGR` | Reason for Difference Notification | DIFGR | — | CHAR | 1 | 0 |
| `MELAR` | Type of Notification Table | MELAR | — | NUMC | 2 | 0 |
| `GTEXT` | Description of Notification Reason | TXTMG | — | CHAR | 45 | 0 |
| `LOEKZ` | Deletion indicator | LOEKN | — | CHAR | 1 | 0 |
