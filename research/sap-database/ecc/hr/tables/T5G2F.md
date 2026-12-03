# T5G2F — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table T5G2F.

- **字段总数**: 3
- **主键字段**: 1
- **所属模块**: ECC hr
- **数据来源**: datapanda.eu（公开 DDIC 参考）
- **备注**: leanx 无此表字段页，字段结构回填自 datapanda（S/4 口径，跨版本大概率一致，需以 SE11 为准）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `SSPXR` | Statutory leave payments exclusion reason indicator | CHAR | 2 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `SSPXR` | Statutory leave payments exclusion reason indicator | CHAR | 2 | 0 | — | SSPXR |
|  | `XRAPP` | Validity of exclusion reason | CHAR | 1 | 0 | — | XRAPP |
|  | `XRAFG` | Automatic exclusion reason indicator | CHAR | 1 | 0 | — | XRAFG |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
