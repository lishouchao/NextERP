package com.nexterp.business.controlling.application.service;

import org.springframework.stereotype.Service;

/**
 * CO 统一对象号服务 (对标 SAP OBJNR 编码规则)
 * 格式: 类型前缀/编码,如 CC/1000(成本中心)、OR/0000123(内部订单)
 *
 * @author NextERP
 */
@Service
public class CoObjectNrService {

    public static final String TYPE_COST_CENTER = "CC";
    public static final String TYPE_INTERNAL_ORDER = "OR";
    public static final String TYPE_PRODUCTION_ORDER = "PO";
    public static final String TYPE_GL = "GL";

    /**
     * 构建对象号
     */
    public String build(String type, String code) {
        return type + "/" + code;
    }

    /**
     * 解析类型前缀
     */
    public String parseType(String objNr) {
        if (objNr == null || !objNr.contains("/")) {
            return null;
        }
        return objNr.substring(0, objNr.indexOf('/'));
    }

    /**
     * 解析编码
     */
    public String parseCode(String objNr) {
        if (objNr == null || !objNr.contains("/")) {
            return null;
        }
        return objNr.substring(objNr.indexOf('/') + 1);
    }
}
