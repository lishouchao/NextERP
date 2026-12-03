// ==================== 六引擎类型定义 (E1-E4) ====================

/**
 * MRP 运行头
 */
export interface MrpRunHeader {
  id: number;
  runNo: string;
  scopeJson?: string;
  status: string; // RUNNING / COMPLETED / FAILED
  materialCount?: number;
  demandCount?: number;
  supplyCount?: number;
  plannedOrderCount?: number;
  prCount?: number;
  startedAt?: string;
  finishedAt?: string;
  errorMessage?: string;
}

/**
 * MRP 计划订单 (对标 PLAF)
 */
export interface MrpPlannedOrder {
  id: number;
  runHeaderId?: number;
  materialId: number;
  materialCode?: string;
  plantId: number;
  orderType: string; // PURCHASE / PRODUCTION
  quantity: number;
  startDate?: string;
  finishDate: string;
  status: string; // OPEN / CONVERTED / CANCELLED
  remark?: string;
}

/**
 * 定价条件类型 (对标 T685)
 */
export interface PricingConditionType {
  id: number;
  conditionTypeCode: string;
  conditionTypeName: string;
  accessSequenceCode?: string;
  calculationType: string; // A 百分比 / B 固定 / C 数量
  condClass: string; // P 定价 / D 折扣 / F 运费 / T 税
  isStatistics: boolean;
  isMandatory: boolean;
  isManual: boolean;
}

/**
 * 定价存取序列步骤 (对标 T682)
 */
export interface PricingAccessStep {
  id: number;
  accessSequenceCode: string;
  stepNo: number;
  fieldName: string; // customerId / materialId / salesOrgId / distributionChannel
  isRequired: boolean;
}

/**
 * 定价过程 (对标 T683)
 */
export interface PricingProcedure {
  id: number;
  procedureCode: string;
  procedureName: string;
  description?: string;
}

/**
 * 定价过程步骤 (对标 T683S)
 */
export interface PricingProcedureStep {
  id: number;
  procedureCode: string;
  stepNo: number;
  conditionTypeCode: string;
  subTotalKey?: string;
  isActive: boolean;
}

/**
 * 自动记账规则 (E3,对标 OBYC 简化)
 */
export interface FiPostingRule {
  id: number;
  businessEvent: string; // SD_BILLING / MM_GR / MM_INVOICE / MM_GI
  lineItem: number;
  companyCode: string;
  documentTypeCode?: string;
  accountCode: string;
  accountId?: number;
  accountName?: string;
  debitCredit: string; // D / C
  amountSource: string; // NET / TAX / GROSS / ZERO
  partnerSource: string; // NONE / EVENT_CUSTOMER / EVENT_VENDOR
  itemTextTemplate?: string;
}

/**
 * 未清项账龄行 (四桶聚合)
 */
export interface OpenItemAgingRow {
  partnerId?: number;
  bucket0to30: number;
  bucket31to60: number;
  bucket61to90: number;
  bucket90plus: number;
  total: number;
}

/**
 * 未清项明细
 */
export interface FiOpenItem {
  id: number;
  openItemType: string; // AR / AP
  partnerId?: number;
  partnerCode?: string;
  companyCode: string;
  amount: number;
  refFiscalYear: number;
  refEntryId: number;
  refLineItem: number;
  documentDate?: string;
  dueDate?: string;
  clearingStatus: string; // OPEN / CLEARED
}

/**
 * 薪资运行目录 (对标 HRPY_RGDIR)
 */
export interface HrPayrollRun {
  id: number;
  runNo: string;
  batchNo?: string;
  payrollYear: number;
  payrollMonth: number;
  payrollPeriod: string;
  companyCode?: string;
  status: string; // 1 释放 / 2 试算 / 3 确认 / 4 修正
  employeeCount?: number;
  totalGross?: number;
  totalDeduction?: number;
  totalTax?: number;
  totalNet?: number;
  startedAt?: string;
  finishedAt?: string;
  confirmedBy?: string;
}

/**
 * 工资类型 (结构化估值特征,E4)
 */
export interface HrWageType {
  id: number;
  wageTypeCode: string;
  wageTypeName: string;
  wageCategory: string; // 1基本 2津贴 3奖金 4扣款 5社保 6公积金 7个税 8其他
  calcType: string; // 1固定 2比例 3结构化 4累进
  fixedAmount?: number;
  ratio?: number;
  valuationBase?: number; // 1固定额 2 IT0008 项 3月度统计 4社保基数 5公积金基数 6前序工资类型 7应税剩余
  baseWageTypeCode?: string;
  operator?: string; // ADD / SUBTRACT / MULTIPLY_RATIO / TAX_PROGRESSIVE
  dcIndicator: string; // D 应发 / C 扣款
  sortOrder: number;
  isTaxable: boolean;
  isSocialBase: boolean;
  isFundBase: boolean;
  status: number;
}

/**
 * 成本估算 (CoCostEstimate)
 */
export interface CoCostEstimate {
  id: number;
  estimateNumber: string;
  materialId?: number;
  materialCode?: string;
  materialName?: string;
  plantCode?: string;
  estimateType?: string;
  estimateVersion?: string;
  quantity?: number;
  materialCost?: number;
  laborCost?: number;
  overheadCost?: number;
  totalCost?: number;
  unitCost?: number;
  estimateStatus?: string;
}

// ==================== 表单/查询类型 ====================

export interface MrpRunRequest {
  tenantId: number;
  plantIds?: number[];
  mrpControllers?: string[];
}

export interface PricingPreviewRequest {
  tenantId: number;
  customerId: number;
  materialId: number;
  qty: number;
  pricingDate?: string;
}

export interface PayrollRunRequest {
  tenantId: number;
  year: number;
  month: number;
  companyCode?: string;
}

export interface WageTypeFormData {
  wageTypeCode: string;
  wageTypeName: string;
  wageCategory: string;
  calcType: string;
  fixedAmount?: number;
  ratio?: number;
  valuationBase?: number;
  baseWageTypeCode?: string;
  operator?: string;
  dcIndicator: string;
  sortOrder: number;
  isTaxable: boolean;
  isSocialBase: boolean;
  isFundBase: boolean;
  tenantId: number;
}

export interface ClearItemsRequest {
  tenantId: number;
  clearingFiscalYear: number;
  clearingDocId: number;
  refs: { refFiscalYear: number; refEntryId: number; refLineItem: number }[];
}
