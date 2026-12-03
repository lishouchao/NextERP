# FAGL_SEGM — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table FAGL_SEGM.

- **字段总数**: 2
- **主键字段**: 2
- **所属模块**: FI/CO 财务会计与管理会计
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `SEGMENT` | Segment for Segmental Reporting | CHAR | 10 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | — | MANDT |
| 🔑 | `SEGMENT` | Segment for Segmental Reporting | CHAR | 10 | 0 | — | FB_SEGMENT |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
