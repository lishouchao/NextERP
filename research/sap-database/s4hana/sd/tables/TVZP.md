# TVZP — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table TVZP.

- **字段总数**: 8
- **主键字段**: 2
- **所属模块**: SD 销售与分销
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `PLAVO` | Instruction for Planning Delivery Schedule | CHAR | 4 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | — | MANDT |
| 🔑 | `PLAVO` | Instruction for Planning Delivery Schedule | CHAR | 4 | 0 | — | PLAVO |
|  | `PLALI` | Schedule lines are relevant for delivery | CHAR | 1 | 0 | — | PLALI |
|  | `BAGUE` | Base Date for Planning Delivery Schedule Generation | CHAR | 1 | 0 | — | BAGUE |
|  | `PLAGT` | Date Type of Split Validity Period | CHAR | 1 | 0 | — | PLAGT |
|  | `PLAGD` | Split Validity Period | NUMC | 3 | 0 | — | PLAGD |
|  | `PLAUE` | Adopt Previous Planning Delivery Schedule Lines | CHAR | 1 | 0 | — | PLAUE |
|  | `ASPAU` | Automaticly generates planning delivery schedules | CHAR | 1 | 0 | — | ASPAU |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
