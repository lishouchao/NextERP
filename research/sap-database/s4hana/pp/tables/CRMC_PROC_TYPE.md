# CRMC_PROC_TYPE — SAP S/4HANA 表结构

> Explore the structure, fields and relationships of SAP table CRMC_PROC_TYPE.

- **字段总数**: 64
- **主键字段**: 2
- **所属模块**: PP 生产计划
- **数据来源**: datapanda.eu（公开 DDIC 参考）

## 主键

| # | 字段 | 说明 | 类型 | 长度 |
|---|------|------|------|------|
| 1 | `CLIENT` | Client | CLNT | 3 |
| 2 | `PROCESS_TYPE` | Business Transaction Type | CHAR | 4 |

## 字段结构

| Key | 字段 | 说明 | 类型 | 长度 | 小数 | 检查表 | 数据元素 |
|-----|------|------|------|------|------|--------|----------|
| 🔑 | `CLIENT` | Client | CLNT | 3 | 0 | T000 | MANDT |
| 🔑 | `PROCESS_TYPE` | Business Transaction Type | CHAR | 4 | 0 | — | CRMT_PROCESS_TYPE |
|  | `PROCESS_BLOCKED` | Active Indicator: Transaction | CHAR | 1 | 0 | — | CRMT_PROCESS_BLOCKED |
|  | `NUMBER_RANGE_INT` | Number range number | CHAR | 2 | 0 | NRIV | NRNR |
|  | `NUMBER_RANGE_EXT` | Number range number | CHAR | 2 | 0 | NRIV | NRNR |
|  | `INCR_ITEM_PROC` | Increment Item Number in Transaction | NUMC | 6 | 0 | — | CRMT_INCREMENT_ITEM_PROCESS |
|  | `INCR_S_ITEM_PROC` | Increment Subitem Number in Operation | NUMC | 6 | 0 | — | CRMT_INCREMENT_SUBITEM_PROCESS |
|  | `TEXT_PROCEDURE` | Text Determination Procedure | CHAR | 8 | 0 | COMC_TEXT_P | COMT_TEXT_DET_PROCEDURE |
|  | `PART_DETERM_PROC` | ID of a Partner Determination Procedure | CHAR | 8 | 0 | CRMC_PARTNER_PDD | COMT_PARTNER_DETERM_PROC |
|  | `USER_STAT_PROC` | Status Profile | CHAR | 8 | 0 | TJ20 | J_STSMA |
|  | `OBJECT_TYPE` | Leading Business Transaction Category | CHAR | 10 | 0 | CRMC_SUBOB_CAT | CRMT_SWO_OBJTYP_PROCESS |
|  | `ORG_PARTNER_PFT` | Partner Function Category | CHAR | 4 | 0 | — | COMT_PARTNER_PFT |
|  | `ORG_PROFILID` | Organizational Data Profile | CHAR | 12 | 0 | CRMC_ORGPROF | CRMT_ORG_PROFILID |
|  | `EARLY_ORDER_NO` | Early Document Number Assignment | CHAR | 1 | 0 | — | CRMT_EARLY_ORDER_NO |
|  | `NO_CHANGE_DOCS` | No Change Document Update for Transaction Type | CHAR | 1 | 0 | — | CRMT_NO_CHANGE_DOCS |
|  | `NO_IMPL_CH_DOCS` | No Implicit Change Documents for Sets at Item Level | CHAR | 1 | 0 | — | CRMT_NO_IMPLICIT_CHD |
|  | `TIMEPROFILE` | Name of Date Profile | CHAR | 12 | 0 | TIMEPF | TIMECONT |
|  | `ACTIONPROFILE` | PPF: Name of Action Profile | CHAR | 30 | 0 | PPFTCONDE | PPFDCNTXT |
|  | `CANCPROC` | Cancellation Procedure | CHAR | 4 | 0 | CRMC_CANCPROC | CRMT_CANC_PROCEDURE |
|  | `PON_VALID` |  | CHAR | 1 | 0 | — | — |
|  | `PON_PRODID_CHECK` |  | CHAR | 1 | 0 | — | — |
|  | `COND_GROUP_NAME` | Condition Group for Price Agreements | CHAR | 10 | 0 | /SAPCND/GROUP | CRMT_COND_GROUP_NAME |
|  | `CUSTMAT_VALID` | Transaction Type can Process Partner Product Number | CHAR | 1 | 0 | — | CRMT_CUSTMAT_VALID |
|  | `STATUS_OBJ_TYPE` | Status object type in Service business transac. | CHAR | 3 | 0 | — | CRMT_STATUS_OBJECT_TYPE |
|  | `CONTRACT_MESSAGE` | Contract Determination | CHAR | 1 | 0 | — | CRMT_CONTRACT_MESSAGE |
|  | `ELIGIBLE_PARTNER` | Authorized Partners in Contract Search | CHAR | 1 | 0 | — | CRMT_ELIGIBLE_PARTNER |
|  | `GTIN_VALID` | Transaction type can process GTIN | CHAR | 1 | 0 | — | CRMT_GTIN_VALID |
|  | `POSTPROCESS_FROM` | Postprocessing is Only Useful From This No. of Items | NUMC | 3 | 0 | — | CRMT_POSTPROCESS_LINES_FROM |
|  | `ALLOW_PART_PROC` | Part. Doc. Processing Permitted | CHAR | 1 | 0 | — | CRMT_ALLOW_PART_PROC |
|  | `COMM_DATE` | Calculation of Commitment Date | CHAR | 1 | 0 | — | CRMT_COMM_DATE_SWITCH |
|  | `ERR_GRP` | Incompleteness Group: Transaction/Item | CHAR | 4 | 0 | CRMC_ERR_GRP | CRMT_ERR_GRP |
|  | `ALTID_PROFILE` | Profile for Alternative IDs | CHAR | 30 | 0 | COMC_ALTID_PRFL | COMT_ALTID_PROFILE |
|  | `PROD_DET_PROC` | Proc. for Product Substitution | CHAR | 6 | 0 | /SAPCND/CTLIST | CRMT_PROD_DET_PROCEDURE |
|  | `OBJREF_PROF_ID` | Profile ID for Object Relationships | CHAR | 10 | 0 | CRMC_OBJREF_PF | CRMT_OBJREF_PROFILE |
|  | `TEMPLATE_TYPE` | Service Transaction: Template Type | CHAR | 1 | 0 | — | CRMT_TEMPLATE_TYPE |
|  | `REFERRENCE_DOC` | Creation with Reference Document Possible | CHAR | 1 | 0 | — | CRMT_REFERRENCE_DOC_FLAG |
|  | `QUOTATIO_MESSAGE` | Quotation Determination | CHAR | 1 | 0 | — | CRMT_QUOTATION_MESSAGE |
|  | `CONTRACT_QUANVAL` | Flag Whether Value or Quantity Contract | CHAR | 1 | 0 | — | CRMT_CONTRACT_QUAN_VAL |
|  | `ELIG_HIER_TYPE` | Hierarchy Category for Authorized Sold-To Parties | CHAR | 2 | 0 | — | CRMT_ELIGIBLE_HIERARCHY_TYPE |
|  | `CAMPAIGN_DETERM` |  | CHAR | 1 | 0 | — | — |
|  | `ATP_TYPE` | Type of ATP Check | CHAR | 1 | 0 | — | CRMT_ATP_TYPE |
|  | `TEMPLATE_NAME` | Name of a Folder Template | CHAR | 64 | 0 | CRMD_KW_TEMPL | CRMT_TEMPLATE_NAME |
|  | `TEMPLATE_PROFILE` | CRM Content-Mgmt: Profile for Document Templates | CHAR | 10 | 0 | CRMC_KW_TMPL_PR | CRMT_TEMPL_PROFILE |
|  | `AP_DET_PROC` | Action Profile Determination Procedure | CHAR | 6 | 0 | /SAPCND/CTLIST | CRMT_AP_DET_PROC |
|  | `EXT_REF_PROFILE` | Profile of External References | CHAR | 4 | 0 | CRMC_REF_PROF | CRMT_EXT_REF_PROFILE |
|  | `AGREEMENT_MSG` | Agreement Determination | CHAR | 1 | 0 | — | CRMT_AGREEMENT_MESSAGE |
|  | `CREI_PROFILE` |  | CHAR | 10 | 0 | — | — |
|  | `SC_VALID` | Transaction Can Use Solution Configurator | CHAR | 1 | 0 | — | CRMT_SC_VALID |
|  | `EXT_PROD_ALLOWED` | External Products Allowed | CHAR | 1 | 0 | — | CRMT_EXT_PROD_ALLOWED |
|  | `EXT_PROD_ITCATGR` | Item Category Group For External Products | CHAR | 4 | 0 | CRMC_ITEM_CAT_GR | CRMT_ITEM_CAT_GROUP_EXT_PROD |
|  | `TERRITORY_CHECK` |  | CHAR | 1 | 0 | — | — |
|  | `BTX_CLASS` | CRM Business Transaction Classification | CHAR | 1 | 0 | — | CRMT_TRANSACTION_CLASSIFICATN |
|  | `APRV_DET_PROC` | Approval Determination Procedure ID | CHAR | 8 | 0 | CRMC_APRV_DTPR | CRMT_APRV_DET_PROC |
|  | `AUTH_DOM` | Authorization Domain | CHAR | 16 | 0 | CRMC_AUTH_DOM | CRM_AUTH_DOM |
|  | `CHECKLIST_PROFIL` | Checklist Profile | CHAR | 8 | 0 | CRMC_CHKLST_PF | CRM_CHKLST_PF |
|  | `OBJ_LINKAGE_PROF` | Object Link Profile | CHAR | 8 | 0 | CRMC_OBJLINKPF_D | CRM_IC_OBJECT_LINKAGE_PROFILE |
|  | `DEDUP_PROFILE` |  | CHAR | 4 | 0 | — | — |
|  | `TAX_RELEVANT` |  | CHAR | 1 | 0 | — | — |
|  | `PROD_DESC_SRCH` | Search with Product Description / Product ID | CHAR | 1 | 0 | — | CRM_PROD_DESC_SRCH |
|  | `FOLLOW_WINDOW` | Followup in New Window: Yes/No | CHAR | 1 | 0 | — | CRMT_FOLLOWUP_WINDOW |
|  | `SERVICE_TEAM_PROFILE` | Service Team Profile | CHAR | 12 | 0 | CRMS4C_TEAM_PROF | CRMS4_SERVICE_TEAM_PROFILID |
|  | `PROC_STP_OVW_PRFL` | Profile for Process Step Overview | CHAR | 8 | 0 | CRMS4C_PSO_PRF | CRMS4_PROC_STP_OVW_PRFL |
|  | `REJPROFILE` | Rejection Profile Name | CHAR | 8 | 0 | CRMS4C_REJPROF | CRMS4_REJECT_PROFILE |
|  | `SCENARIO` | Scenario for Price Maintenance | CHAR | 4 | 0 | TSCEN | ESCENARIO |

## 外键关系（检查表）

| 检查表 | 引用字段 |
|--------|----------|
| `/SAPCND/CTLIST` | `PROD_DET_PROC`, `AP_DET_PROC` |
| `NRIV` | `NUMBER_RANGE_INT`, `NUMBER_RANGE_EXT` |
| `/SAPCND/GROUP` | `COND_GROUP_NAME` |
| `COMC_ALTID_PRFL` | `ALTID_PROFILE` |
| `COMC_TEXT_P` | `TEXT_PROCEDURE` |
| `CRMC_APRV_DTPR` | `APRV_DET_PROC` |
| `CRMC_AUTH_DOM` | `AUTH_DOM` |
| `CRMC_CANCPROC` | `CANCPROC` |
| `CRMC_CHKLST_PF` | `CHECKLIST_PROFIL` |
| `CRMC_ERR_GRP` | `ERR_GRP` |
| `CRMC_ITEM_CAT_GR` | `EXT_PROD_ITCATGR` |
| `CRMC_KW_TMPL_PR` | `TEMPLATE_PROFILE` |
| `CRMC_OBJLINKPF_D` | `OBJ_LINKAGE_PROF` |
| `CRMC_OBJREF_PF` | `OBJREF_PROF_ID` |
| `CRMC_ORGPROF` | `ORG_PROFILID` |
| `CRMC_PARTNER_PDD` | `PART_DETERM_PROC` |
| `CRMC_REF_PROF` | `EXT_REF_PROFILE` |
| `CRMC_SUBOB_CAT` | `OBJECT_TYPE` |
| `CRMD_KW_TEMPL` | `TEMPLATE_NAME` |
| `CRMS4C_PSO_PRF` | `PROC_STP_OVW_PRFL` |
| `CRMS4C_REJPROF` | `REJPROFILE` |
| `CRMS4C_TEAM_PROF` | `SERVICE_TEAM_PROFILE` |
| `PPFTCONDE` | `ACTIONPROFILE` |
| `T000` | `CLIENT` |
| `TIMEPF` | `TIMEPROFILE` |
| `TJ20` | `USER_STAT_PROC` |
| `TSCEN` | `SCENARIO` |
