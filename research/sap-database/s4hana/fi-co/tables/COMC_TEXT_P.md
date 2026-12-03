# COMC_TEXT_P — SAP S/4HANA 表结构

> SAP table COMC_TEXT_P has 3 primary key fields: CLIENT,OBJECT,TEXTPROCEDURE.

- **字段总数**: 3
- **主键字段**: 3
- **所属模块**: HR 人力资源
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `CLIENT` | Client | CLNT | 3 |
| 2 | `OBJECT` | Text Object | CHAR | 10 |
| 3 | `TEXTPROCEDURE` | Text Determination Procedure | CHAR | 8 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `CLIENT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `OBJECT` | Text Object | CHAR | 10 | 0 | COMC_TEXT_O | COMT_TEXT_TEXTOBJECT |
| 🔑 | `TEXTPROCEDURE` | Text Determination Procedure | CHAR | 8 | 0 | — | COMT_TEXT_DET_PROCEDURE |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `COMC_TEXT_O` | `OBJECT` |
| `T000` | `CLIENT` |
