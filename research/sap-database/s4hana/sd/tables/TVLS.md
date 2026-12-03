# TVLS — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table TVLS.

- **字段总数**: 12
- **主键字段**: 2
- **所属模块**: SD 销售与分销
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `LIFSP` | Default Delivery Block | CHAR | 2 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | — | MANDT |
| 🔑 | `LIFSP` | Default Delivery Block | CHAR | 2 | 0 | — | LIFSP |
|  | `SPELF` | Delivery block | CHAR | 1 | 0 | — | SPELF |
|  | `SPEKO` | Picking Block | CHAR | 1 | 0 | — | SPEKO |
|  | `SPEWA` | Goods Issue Block | CHAR | 1 | 0 | — | SPEWA |
|  | `SPEFT` | Block production | CHAR | 1 | 0 | — | SPEFT |
|  | `SPEBE` | Confirmation Block | CHAR | 1 | 0 | — | SPEBE |
|  | `SPEAU` | Sales Order Block | CHAR | 1 | 0 | — | SPEAU |
|  | `SPEDR` | Printing block | CHAR | 1 | 0 | — | SPEDR |
|  | `SPEVI` | Delivery Due List Block | CHAR | 1 | 0 | — | SPEVI |
|  | `MBDIF` | Deferment period for material provision in days | NUMC | 3 | 0 | — | MBDIF |
|  | `PREQ_BLOCK` | Block the Creation of Purchase Requisitions | CHAR | 1 | 0 | — | PREQ_BLOCK |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
