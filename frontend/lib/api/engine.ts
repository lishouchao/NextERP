// ==================== 六引擎 API 客户端 (E1-E4) ====================
import api from './client';
import type { ApiResponse, PageResult } from '@/types';
import type {
  MrpRunHeader,
  MrpPlannedOrder,
  MrpRunRequest,
  PricingConditionType,
  PricingAccessStep,
  PricingProcedure,
  PricingProcedureStep,
  PricingPreviewRequest,
  FiPostingRule,
  OpenItemAgingRow,
  FiOpenItem,
  HrPayrollRun,
  PayrollRunRequest,
  HrWageType,
  WageTypeFormData,
  ClearItemsRequest,
} from '@/types/engine';

// ==================== MRP (E2) ====================
export const mrpApi = {
  run: (params: MrpRunRequest) =>
    api.post<unknown, ApiResponse<string>>(`/api/v1/mrp/run`, null, { params }),

  listRuns: (tenantId: number) =>
    api.get<unknown, ApiResponse<MrpRunHeader[]>>(`/api/v1/mrp/runs`, { params: { tenantId } }),

  getRun: (runNo: string) =>
    api.get<unknown, ApiResponse<MrpRunHeader>>(`/api/v1/mrp/runs/${runNo}`),

  getPlannedOrders: (runNo: string) =>
    api.get<unknown, ApiResponse<MrpPlannedOrder[]>>(`/api/v1/mrp/runs/${runNo}/planned-orders`),
};

// ==================== 定价配置 (E1) ====================
export const pricingConfigApi = {
  createConditionType: (data: Partial<PricingConditionType> & { tenantId: number }) =>
    api.post<unknown, ApiResponse<number>>(`/api/v1/pricing/condition-types`, data),

  getConditionType: (conditionTypeCode: string, tenantId: number) =>
    api.get<unknown, ApiResponse<PricingConditionType | null>>(`/api/v1/pricing/condition-types`, {
      params: { conditionTypeCode, tenantId },
    }),

  deleteConditionType: (id: number) =>
    api.delete<unknown, ApiResponse<void>>(`/api/v1/pricing/condition-types/${id}`),

  createAccessStep: (data: Partial<PricingAccessStep> & { tenantId: number }) =>
    api.post<unknown, ApiResponse<number>>(`/api/v1/pricing/access-steps`, data),

  listAccessSteps: (accessSequenceCode: string, tenantId: number) =>
    api.get<unknown, ApiResponse<PricingAccessStep[]>>(`/api/v1/pricing/access-steps`, {
      params: { accessSequenceCode, tenantId },
    }),

  createProcedure: (data: Partial<PricingProcedure> & { tenantId: number }) =>
    api.post<unknown, ApiResponse<number>>(`/api/v1/pricing/procedures`, data),

  getProcedure: (procedureCode: string, tenantId: number) =>
    api.get<unknown, ApiResponse<PricingProcedure | null>>(`/api/v1/pricing/procedures`, {
      params: { procedureCode, tenantId },
    }),

  createProcedureStep: (data: Partial<PricingProcedureStep> & { tenantId: number }) =>
    api.post<unknown, ApiResponse<number>>(`/api/v1/pricing/procedure-steps`, data),

  listProcedureSteps: (procedureCode: string, tenantId: number) =>
    api.get<unknown, ApiResponse<PricingProcedureStep[]>>(`/api/v1/pricing/procedure-steps`, {
      params: { procedureCode, tenantId },
    }),

  preview: (params: PricingPreviewRequest) =>
    api.post<unknown, ApiResponse<Record<string, unknown>>>(`/api/sd/pricing/preview`, null, { params }),
};

// ==================== 自动记账规则 (E3) ====================
export const postingRuleApi = {
  list: (tenantId: number, businessEvent?: string) =>
    api.get<unknown, ApiResponse<FiPostingRule[]>>(`/api/v1/finance/posting-rules`, {
      params: { tenantId, ...(businessEvent ? { businessEvent } : {}) },
    }),

  create: (data: Partial<FiPostingRule> & { tenantId: number }) =>
    api.post<unknown, ApiResponse<number>>(`/api/v1/finance/posting-rules`, data),

  update: (id: number, data: Partial<FiPostingRule>) =>
    api.put<unknown, ApiResponse<FiPostingRule>>(`/api/v1/finance/posting-rules/${id}`, data),

  delete: (id: number) =>
    api.delete<unknown, ApiResponse<void>>(`/api/v1/finance/posting-rules/${id}`),
};

// ==================== 未清项 (E3) ====================
export const openItemApi = {
  list: (tenantId: number, openItemType: string, partnerId?: number) =>
    api.get<unknown, ApiResponse<FiOpenItem[]>>(`/api/v1/finance/open-items`, {
      params: { tenantId, openItemType, ...(partnerId ? { partnerId } : {}) },
    }),

  aging: (tenantId: number, openItemType: string, asOfDate?: string) =>
    api.get<unknown, ApiResponse<OpenItemAgingRow[]>>(`/api/v1/finance/open-items/aging`, {
      params: { tenantId, openItemType, ...(asOfDate ? { asOfDate } : {}) },
    }),

  clear: (data: ClearItemsRequest) =>
    api.post<unknown, ApiResponse<void>>(`/api/v1/finance/open-items/clear`, data),
};

// ==================== 薪资运行 (E4) ====================
export const payrollRunApi = {
  list: (tenantId: number) =>
    api.get<unknown, ApiResponse<HrPayrollRun[]>>(`/api/v1/payroll/runs`, { params: { tenantId } }),

  create: (params: PayrollRunRequest) =>
    api.post<unknown, ApiResponse<string>>(`/api/v1/payroll/runs`, null, { params }),

  simulate: (runNo: string, tenantId: number) =>
    api.post<unknown, ApiResponse<HrPayrollRun>>(`/api/v1/payroll/runs/${runNo}/simulate`, null, {
      params: { tenantId },
    }),

  confirm: (runNo: string, tenantId: number, confirmedBy: string) =>
    api.post<unknown, ApiResponse<HrPayrollRun>>(`/api/v1/payroll/runs/${runNo}/confirm`, null, {
      params: { tenantId, confirmedBy },
    }),

  correct: (runNo: string, tenantId: number) =>
    api.post<unknown, ApiResponse<string>>(`/api/v1/payroll/runs/${runNo}/correct`, null, {
      params: { tenantId },
    }),

  get: (runNo: string) =>
    api.get<unknown, ApiResponse<HrPayrollRun>>(`/api/v1/payroll/runs/${runNo}`),
};

// ==================== 工资类型 (E4) ====================
export const wageTypeApi = {
  search: (params: { tenantId: number; keyword?: string; current?: number; size?: number }) =>
    api.get<unknown, ApiResponse<PageResult<HrWageType>>>(`/api/v1/hrm/wage-types`, { params }),

  listAll: (tenantId: number) =>
    api.get<unknown, ApiResponse<HrWageType[]>>(`/api/v1/hrm/wage-types/all`, { params: { tenantId } }),

  getById: (id: number) =>
    api.get<unknown, ApiResponse<HrWageType>>(`/api/v1/hrm/wage-types/${id}`),

  create: (data: WageTypeFormData) =>
    api.post<unknown, ApiResponse<number>>(`/api/v1/hrm/wage-types`, data),

  update: (id: number, data: WageTypeFormData) =>
    api.put<unknown, ApiResponse<HrWageType>>(`/api/v1/hrm/wage-types/${id}`, data),

  updateStatus: (id: number, status: number) =>
    api.patch<unknown, ApiResponse<void>>(`/api/v1/hrm/wage-types/${id}/status`, null, {
      params: { status },
    }),

  delete: (id: number) =>
    api.delete<unknown, ApiResponse<void>>(`/api/v1/hrm/wage-types/${id}`),
};

// ==================== 成本滚算 (E2) ====================
export const costingApi = {
  rollup: (params: {
    tenantId: number;
    materialId: number;
    materialCode?: string;
    plantCode?: string;
    quantity: number;
    costVersion?: string;
  }) =>
    api.post<unknown, ApiResponse<string>>(`/api/v1/costing/rollup`, null, { params }),
};
