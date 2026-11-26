package com.orgmind.ingest;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;
import java.util.List;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

/**
 * 业务事件标识提取器(幂等去重键)
 *
 * <p>优先取事件载荷中的业务单据号;取不到时退化为载荷 SHA-256 摘要
 * (同一业务事件的重复投递载荷相同,仍可去重)。</p>
 */
public final class BusinessKeyExtractor {

    /** 常见业务键字段,按优先级尝试 */
    private static final List<String> KEY_FIELDS = List.of(
            "orderNumber", "poNumber", "purchaseOrderNumber", "deliveryNumber",
            "billingNumber", "invoiceNumber", "materialCode", "materialNumber",
            "productionOrderNumber", "bomId", "routingId", "prNumber",
            "orderId", "id");

    private static final ObjectMapper MAPPER = new ObjectMapper();

    private BusinessKeyExtractor() {
    }

    public static String extract(String eventType, String payloadJson) {
        try {
            JsonNode root = MAPPER.readTree(payloadJson);
            for (String field : KEY_FIELDS) {
                JsonNode node = root.get(field);
                if (node != null && !node.isNull() && !node.asText().isBlank()) {
                    return node.asText();
                }
            }
        } catch (Exception ignored) {
            // 载荷不可解析时退化为摘要
        }
        return sha256(payloadJson);
    }

    private static String sha256(String value) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            return HexFormat.of().formatHex(digest.digest(value.getBytes(StandardCharsets.UTF_8)));
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 不可用", e);
        }
    }
}
