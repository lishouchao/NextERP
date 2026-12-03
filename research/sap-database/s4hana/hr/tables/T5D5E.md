# T5D5E — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T5D5E.

- **字段总数**: 10
- **主键字段**: 3
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `MGKEY` | Notification Reason Key | NUMC | 2 |
| 3 | `MELGR` | Number of Notification Reason | NUMC | 3 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | * | MANDT |
| 🔑 | `MGKEY` | Notification Reason Key | NUMC | 2 | 0 | — | VMGKY |
| 🔑 | `MELGR` | Number of Notification Reason | NUMC | 3 | 0 | — | MELGR |
|  | `MTATB` | Reason for Notification | NUMC | 2 | 0 | — | MTATB |
|  | `SAART` | Reason for Notification | NUMC | 2 | 0 | — | MTATB |
|  | `DIFMG` | Notification Reason for Difference Notifications | NUMC | 3 | 0 | — | DIFFM |
|  | `DIFGR` | Reason for Difference Notification | CHAR | 1 | 0 | — | DIFGR |
|  | `MELAR` | Type of Notification Table | NUMC | 2 | 0 | — | MELAR |
|  | `GTEXT` | Description of Notification Reason | CHAR | 45 | 0 | — | TXTMG |
|  | `LOEKZ` | Deletion indicator | CHAR | 1 | 0 | — | LOEKN |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
