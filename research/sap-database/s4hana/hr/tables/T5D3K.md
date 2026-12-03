# T5D3K — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T5D3K.

- **字段总数**: 4
- **主键字段**: 3
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `VWLVA` | Capital Formation Types | CHAR | 1 |
| 3 | `VWLSO` | Capital Formation Variant | CHAR | 2 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `VWLVA` | Capital Formation Types | CHAR | 1 | 0 | — | VWLVA |
| 🔑 | `VWLSO` | Capital Formation Variant | CHAR | 2 | 0 | — | VWLSO |
|  | `NUSED` | Reserved Field/Unused Field | CHAR | 1 | 0 | — | NUSED |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `T000` | `MANDT` |
