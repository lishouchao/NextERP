# TVVD — SAP S/4HANA 表结构

> SAP table TVVD has 2 primary key fields: MANDT,VPROF.

- **字段总数**: 8
- **主键字段**: 2
- **所属模块**: SD 销售与分销
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `MANDT` | Client | CLNT | 3 |
| 2 | `VPROF` | Profile with default values for contract data | CHAR | 4 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `MANDT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `VPROF` | Profile with default values for contract data | CHAR | 4 | 0 | — | VPROF |
|  | `VLAUFK` | Validity Period Category of Contract | CHAR | 2 | 0 | TVLZ | VLAUK_VEDA |
|  | `VKUESCH` | Assignment Cancellation Procedure/Cancellation Rule | CHAR | 4 | 0 | TVKS | VKUES_VEDA |
|  | `VAKTSCH` | Action at end of contract | CHAR | 4 | 0 | TVAS | VASCH_VEDA |
|  | `VBEGREG` | Rule for calculating contract start date | CHAR | 2 | 0 | TVRG | VBREG_VEDA |
|  | `VENDREG` | Rule for contract end date | CHAR | 2 | 0 | TVRG | RGVTE |
|  | `VASDR` | Date rule for action | CHAR | 2 | 0 | TVRG | VASDR |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `TVRG` | `VBEGREG`, `VENDREG`, `VASDR` |
| `T000` | `MANDT` |
| `TVAS` | `VAKTSCH` |
| `TVKS` | `VKUESCH` |
| `TVLZ` | `VLAUFK` |
