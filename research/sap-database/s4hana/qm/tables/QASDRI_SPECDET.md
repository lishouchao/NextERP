# QASDRI_SPECDET — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table QASDRI_SPECDET.

- **字段总数**: 3
- **主键字段**: 1
- **所属模块**: QM 质量管理
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `SPEC_DET_RULE` | Specification Determination Rule | CHAR | 3 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `SPEC_DET_RULE` | Specification Determination Rule | CHAR | 3 | 0 | — | QASDR_SPEC_DET_RULE |
|  | `LOG_DEL` | Number of Days After Which Log Can Be Deleted | NUMC | 4 | 0 | — | QASDR_LOG_DEL |
|  | `LOG_ACTIVE` | Log Is Active | CHAR | 1 | 0 | — | QASDR_LOG_ACTIVE |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
