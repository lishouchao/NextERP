# MDLV — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table MDLV.

- **字段总数**: 9
- **主键字段**: 2
- **所属模块**: MM 物料管理
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `BERID` | MRP Area | CHAR | 10 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `BERID` | MRP Area | CHAR | 10 | 0 | — | BERID |
|  | `BERTY` | Type of MRP Area | NUMC | 2 | 0 | — | BERTY |
|  | `BERTX` | MRP Area Text | CHAR | 40 | 0 | — | BERTX |
|  | `WERZG` | Plant | CHAR | 4 | 0 | T001W | WERKS_D |
|  | `ORTZG` | Receiving Storage Location | CHAR | 4 | 0 | T001L | ORTZG |
|  | `SPE_BNTYP` | Business Types of MRP Area | CHAR | 1 | 0 | — | /SPE/BNTYP |
|  | `MDMA_CREATE_ASSIGNMENTS` | MRP Area: Create Material Assignments Automatically | CHAR | 1 | 0 | — | MDMA_CREATE_ASSIGNMENTS |
|  | `MDMA_PROFILE` | MRP Area Profile | CHAR | 12 | 0 | MDMA_PRF | MDMA_PROFILE |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `MDMA_PRF` | `MDMA_PROFILE` |
| `T000` | `MANDT` |
| `T001L` | `ORTZG` |
| `T001W` | `WERZG` |
