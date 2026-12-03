# SAP ECC 6.0 数据库表结构（字段级）

与 [../s4hana/](../s4hana/)（1025 张）平行的 **ECC 版本参考库**。集团当前生产环境为 ECC，
本目录即以此为口径。表名清单复用 S/4 侧十模块闭包成果 + 12 张 ECC 特有补充
（BSAS/MBEWH/MARDH/COBRA/COBRB/ANEA/KNB1/LFB1 等）。

> 完成日期：2026-11-24 · 工具：tools/gen_leanx_md.py（ECC 解析器）+ s4hana/tools/ 闭包脚本

## 最终状态：1031 张表 / 5.2MB

| 模块 | 表数 | 主要内容 |
|------|------|----------|
| [common](common/tables/) | 11 | T000/NRIV/TCUR*/T006/ADRC/BUT000 |
| [fi-co](fi-co/tables/) | 217 | BKPF/BSEG 真表（非兼容视图）、BSID/BSAD/BSIK/BSAK/KNC1/LFC1/GLT0 原生表、COEP/COSS/COSP 原生 CO 单据、FEBKO 银行对账、ANLA 族 |
| [sd](sd/tables/) | 203 | VBAK 系、LIKP/LIPS/VBRK/VBRP、KONV/KONP、TV* 配置（leanx 部分缺页以 datapanda 回填） |
| [mm](mm/tables/) | 47 | MARA/MARC/MARD、MSEG/MKPF 原生物料凭证、MBEW、EKKO 系 |
| [hr](hr/tables/) | 426 | PA0000-0099 InfoType、PA2001-2013、HRP1000-1050、T5xx 配置链 |
| [pp](pp/tables/) | 18 | MAST/STKO/STPO、PLKO/PLPO、CRHD、AFKO/AFPO |
| [wm](wm/tables/) | 41 | LAGP/LQUA/LTAK/LTAP、T3xx |
| [qm](qm/tables/) | 28 | QALS/QAVE/QAMV/QMEL 族 |
| [pm](pm/tables/) | 14 | EQUI/IFLOT/AFIH 族 |
| [ps](ps/tables/) | 11 | PROJ/PRPS 族 |
| [infra](infra/tables/) | 15 | JEST/CDHDR/NAST/EDIDC/TBTCO/TSP01/SWWWIHEAD 等孤立基础设施表 |

## 数据口径与置信度（重要）

| 来源 | 表数 | 说明 |
|------|------|------|
| **leanx.eu（ECC 口径，原生）** | 878 | ECC 时代 DDIC 参考，与生产环境版本一致性最高 |
| **datapanda.eu 回填（S/4 口径）** | 153 | leanx 无字段页的表（多为跨版本相同的配置表）；文件内**备注字段已标注**，用前建议以 SE11 复核 |
| 未能获取 | 2 | MARAH（物料历史表）、MSSLB（供应商库存）—— 两个站点均无字段页 |

**S/4 与 ECC 的结构性差异**（从抓取过程自动得出）：

- **S/4 独有表（46 张，ECC 中不存在）**：ACDOCA/ACDOCT（通用日记账）、MATDOC（物料账）、
  FINSC_*/FINS_*/FINOC_*/FARR_D_*（新财务架构）、CRMC_*/CRMD_*/CRMS4C_*（CRM 重构）、
  MDG_*/MDMA_PRF、IFIXASSET/IFIMASTFIXASSET（资产-FI 直连）、PSM_D_BDGTCNSTY 等
  —— 完整清单见抓取日志，可作为集团未来 ECC→S/4 迁移差异评估的输入
- **ECC 真表在 S/4 退化为兼容视图**：BSEG/BSID/BSAD/BSIK/BSAK/COEP/COSS/COSP/MKPF/MSEG/GLT0 等
  在本目录是**真表结构**（ECC 口径），在 ../s4hana/ 中是兼容视图口径 —— 两库对比即迁移差异
- 已知数据陷阱：leanx 部分表的字段页为空壳（如 TVKO/TKA01/MARM 在 ECC 分区无字段数据），
  已用 datapanda 回填并标注；leanx 的 COEP=83 字段 vs datapanda(S/4 兼容视图)=115 字段，
  佐证了两源口径的真实差异

## 与 s4hana 库的配合用法

1. **日常参考**：查 ecc/（与生产环境一致）
2. **迁移评估**：`diff` 两库同名表 → 字段差异清单；s4hana 独有清单（46 张）→ 新架构学习范围
3. **建库设计**：NextERP 若以 ECC 数据模型为基准（而非 S/4 简化版），本库为权威输入
