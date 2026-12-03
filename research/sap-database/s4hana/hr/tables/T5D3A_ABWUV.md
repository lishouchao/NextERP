# T5D3A_ABWUV — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T5D3A_ABWUV.

- **字段总数**: 2
- **主键字段**: 2
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `ABWUV` | Alternative Determination of Responsible AI Carrier | CHAR | 4 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `ABWUV` | Alternative Determination of Responsible AI Carrier | CHAR | 4 | 0 | — | P01_SV_D3_ABWUV |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
