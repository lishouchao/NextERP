# TVRG — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table TVRG.

- **字段总数**: 8
- **主键字段**: 2
- **所属模块**: SD 销售与分销
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `REGEL` | Rule for indirect date determination | CHAR | 2 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | — | MANDT |
| 🔑 | `REGEL` | Rule for indirect date determination | CHAR | 2 | 0 | — | VDREG_VEDA |
|  | `BASDAT` | Baseline date for indirect date determination | CHAR | 2 | 0 | — | VBASD_VEDA |
|  | `ZEITR` | Time period for indirect date determination | DEC | 3 | 0 | — | VLAEN_VEDA |
|  | `ZEITE` | Time unit of time period in indirect date determination | CHAR | 1 | 0 | — | VLAEE_VEDA |
|  | `MTEND` | Last of the month switch for date determination | CHAR | 1 | 0 | — | MTEND |
|  | `PERCA` | Calendar used to determine dates | CHAR | 2 | 0 | TFACD | PERCA |
|  | `VKOPO` | Consider contract data from header or item | CHAR | 1 | 0 | — | VKOPO |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `TFACD` | `PERCA` |
