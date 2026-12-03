# SAP S/4HANA 数据库表结构（字段级）

本目录收录 S/4HANA 核心表的**字段级结构**（字段名、DDIC 类型、长度、小数位、检查表/外键、数据元素），
来源为公开 DDIC 参考站 datapanda.eu。

> 完成日期：2026-11-23 · 工具链见 [tools/](tools/)（gen_table_md.py 解析器 / batch_fetch.sh 批量 / closure_drive.sh 闭包驱动）

## 最终状态：1025 张表，十模块外键闭包全部收敛

| 模块 | 表数 | 核心内容 |
|------|------|----------|
| [common 通用](common/tables/) | 11 | T000(集团)、NRIV(号码范围)、TCURC/TCURT/TCURV(货币)、T006(单位)、ADRC/ADRCITY(地址)、BUT000/BUT020(BP) |
| [infra 基础设施](infra/tables/) | 15 | **孤立表专收**：JEST/JCDS/JSTO(状态管理)、CDHDR/CDPOS(更改文档)、NAST(输出)、EDIDC/EDID4/EDIDS(IDoc)、TBTCO/TBTCP(后台作业)、TSP01/TSP02(假脱机)、SWWWIHEAD/SWW_WIHEAD(工作流) |
| [FI/CO 财务](fi-co/tables/) | 226 | ACDOCA/ACDOCT 通用日记账、BKPF/BSEG/BSET、SKA1/SKB1、CSKA/CSKB 成本要素、ANLA 资产族+T08*/T09* 折旧簇、ANLC/ANLP/ANEP 资产值、AUFK、TKEB(CO-PA)、FARR_D_*(RAR)、FEBKO/FEBEP 银行对账、BSID/BSAD/BSIK/BSAK 未清/已清索引、KNC1/LFC1/GLT0 余额、COEP/COSS/COSP CO 单据/汇总、CKIS 成本估算、UKM_ITEM 信贷、T001~T09X 全配置簇 |
| [SD 销售](sd/tables/) | 201 | VBAK/VBAP/LIKP/LIPS/VBRK/VBRP 单据流、VBFA 凭证流、KONV/KONP/KONH+A001~A060 条件技术、T68* 定价/输出簇、TV* 配置全簇、KNA1/KNVV/KNVP 客户 |
| [MM 物料](mm/tables/) | 47 | MARA/MARC/MARD/MARM、MCH1/MCHA/MCHB 批次、MATDOC/MKPF/MSEG、MLIT/MLCD 物料分类账、EKKO/EKPO/EBAN 采购族、T141-T149C 类型/移动配置 |
| [PP 生产](pp/tables/) | 41 | MAST/STKO/STPO BOM、PLKO/PLPO 工艺路线、CRHD/CRTX 工作中心、AFKO/AFPO/AFRU 订单、PBIM/PBED 需求管理、成本核算簇 |
| [QM 质量](qm/tables/) | 28 | QALS 检验批、QAVE 使用决策、QAMV 结果、QMEL 质量通知、QPMK/QPGR 主检验特性、检验目录族 |
| [PM 维护](pm/tables/) | 16 | EQUI/EQUZ/EQSE 设备、IFLOT/ILOA 功能位置、AFIH、T351/T356*/T357* 计划/优先级簇 |
| [PS 项目](ps/tables/) | 12 | PROJ/PRPS/PRHI、PROJS/PRPSS(S/4 视图)、PSM_D_* 预算控制 |
| [WM 仓储](wm/tables/) | 41 | MLGN/MLGT、LAGP/LQUA、LTAK/LTAP 转移单、T300-T399 仓储配置簇 |
| [HR 人力](hr/tables/) | 425 | PA0000-0099 人事 InfoType（标准存在的全部）、PA2001-2013 时间管理、HRP1000-1050 OM/PD 对象、CATS 工时、T5xx 全配置链（工资 T512W、缺勤 T554S、薪资等级 T510、组织 T503/T513…） |

## 完整度说明（诚实声明）

**1062 张表**：十模块外键闭包收敛 + **40 张孤立表补齐**（37 成功 + 2 张站点无记录：NACO、UKM_BP_DATA）。
完整度分三层：

| 层级 | 规模 | 当前状态 |
|------|------|----------|
| L1 核心业务骨干 | 106 表 | ✅ 完成 |
| L2 模块级完整（配置+文本+条件存取+孤立表） | 1062 表 | ✅ 十模块全部完成 |
| L3 全系统 DDIC（S4CORE 全部对象，含兼容性视图） | ~100,000+ 表 | ❌ 只能从已安装系统导出（DD02L/DD03L），公开站点逐表抓取不现实 |

**下一步边界提示**：孤立表（尤其 NAST/BSID/COSS/EDIDC）又暴露 544 张新引用，但它们属于
**范围外的新功能区**：地址管理(ADR*)、基金管理(FM*)、合同应收(FKK*)、CRM 服务(DPR_*)、
DDIC 元数据表(DD02L/DD03L) 等。若要继续扩展即为新模块立项，需另行决策。

### 方法（tools/ 可复用）

1. **外键闭包**：以已抓表为起点，沿"检查表"引用 BFS，按模块前缀过滤，迭代至零新增
   （SD 6 轮、FI/CO 8 轮、HR 因 InfoType→T5xx 长链达十余轮）
2. **显式序列补充**：FK 图不可达的系列表 —— SD 的 A001~A060 条件存取表、HR 的 PA/HRP InfoType 系列
3. **失败重试**：瞬时下载故障重抓即可；站点无此表的（54 个空缺 InfoType 号码）如实记录为不存在

### 诚实边界

- 闭包覆盖"结构性关联"表；各模块仍有**孤立表**（不被外键引用的，如状态 JEST/JCDS、部分输出/打印表）未纳入
- datapanda 站点本身的覆盖度即边界（54 个 InfoType 号码站点无记录，与标准系统空缺号一致）
- 54 个 PA/HRP 空缺号码明细：PA0018/0047/0089/0091/0097/0099、PA2000、PA2008-PA2050（时间管理 2014+）、HRP1012/1022/1200/1202-1204/1207
