package com.orgmind.mcp;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.LinkedHashMap;
import java.util.Map;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;

/**
 * OrgMind MCP Server(stdio)
 *
 * <p>最小 MCP 协议实现(JSON-RPC 2.0,换行分隔),把 OrgMind M0 查询面
 * 暴露为 Claude 等客户端可直连的工具:</p>
 *
 * <ul>
 *   <li>orgmind_metrics —— 指标查询(在手订单额/开票额/应付派生/结算等)</li>
 *   <li>orgmind_state —— 实体状态查询(销售订单/交货/开票/采购/生产/…15+ 类)</li>
 *   <li>orgmind_events —— 最近入湖事件流</li>
 *   <li>orgmind_ontology —— 领域本体查询(模块/事件 schema/业务对象/动作)</li>
 *   <li>orgmind_search —— 本体关键词检索</li>
 * </ul>
 *
 * <p>数据来源:orgmind 服务 REST(默认 http://localhost:8090,ORGMIND_URL 可覆盖)
 * + 仓库内 ontology.json(ORGMIND_ONTOLOGY 可覆盖路径)。</p>
 */
public class OrgMindMcpServer {

    private static final ObjectMapper MAPPER = new ObjectMapper();
    private static final String PROTOCOL_VERSION = "2024-11-05";

    private final HttpClient http = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(3))
            .build();
    private final String baseUrl;
    private final JsonNode ontology;

    public OrgMindMcpServer() {
        this.baseUrl = System.getenv().getOrDefault("ORGMIND_URL", "http://localhost:8090");
        this.ontology = loadOntology();
    }

    private JsonNode loadOntology() {
        String path = System.getenv().getOrDefault("ORGMIND_ONTOLOGY",
                Path.of("..", "ontology", "ontology.json").toString());
        try {
            return MAPPER.readTree(Files.readString(Path.of(path), StandardCharsets.UTF_8));
        } catch (Exception e) {
            System.err.println("[orgmind-mcp] 本体加载失败(" + path + "):" + e.getMessage());
            return MAPPER.createObjectNode();
        }
    }

    public static void main(String[] args) throws Exception {
        new OrgMindMcpServer().run();
    }

    private void run() throws IOException {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in, StandardCharsets.UTF_8));
        String line;
        while ((line = in.readLine()) != null) {
            line = line.trim();
            if (line.isEmpty()) {
                continue;
            }
            JsonNode msg;
            try {
                msg = MAPPER.readTree(line);
            } catch (Exception e) {
                continue;
            }
            if (!msg.has("id")) {
                continue; // 通知(initialized/cancelled)无需应答
            }
            ObjectNode response = MAPPER.createObjectNode();
            response.put("jsonrpc", "2.0");
            response.set("id", msg.get("id"));
            try {
                response.set("result", dispatch(msg));
            } catch (Exception e) {
                ObjectNode err = MAPPER.createObjectNode();
                err.put("code", -32603);
                err.put("message", String.valueOf(e.getMessage()));
                response.set("error", err);
            }
            System.out.println(MAPPER.writeValueAsString(response));
            System.out.flush();
        }
    }

    private JsonNode dispatch(JsonNode msg) throws IOException {
        String method = msg.path("method").asText("");
        return switch (method) {
            case "initialize" -> initialize(msg);
            case "ping" -> MAPPER.createObjectNode();
            case "tools/list" -> toolsList();
            case "tools/call" -> toolsCall(msg.path("params"));
            default -> throw new IllegalArgumentException("未知方法: " + method);
        };
    }

    private JsonNode initialize(JsonNode msg) {
        ObjectNode result = MAPPER.createObjectNode();
        result.put("protocolVersion",
                msg.path("params").path("protocolVersion").asText(PROTOCOL_VERSION));
        ObjectNode caps = MAPPER.createObjectNode();
        caps.set("tools", MAPPER.createObjectNode());
        result.set("capabilities", caps);
        ObjectNode info = MAPPER.createObjectNode();
        info.put("name", "orgmind");
        info.put("version", "0.1.0");
        result.set("serverInfo", info);
        return result;
    }

    // ---------------- 工具定义 ----------------

    private JsonNode toolsList() {
        ArrayNode tools = MAPPER.createArrayNode();
        tools.add(tool("orgmind_metrics",
                "查询 OrgMind 指标(组织运营状态度量)。可选按 key 过滤,如 sd.backlog.amount(在手订单额)、"
                        + "sd.billed.amount(已开票额)、ap.derived.amount(应付派生)、co.settled.amount(结算)、pp.wip.count(在制工序)。",
                schema(Map.of("key", "string?"))));
        tools.add(tool("orgmind_state",
                "查询实体当前状态(组织数字孪生快照)。entity_type 如 SD.SalesOrder、SD.Delivery、MM.PurchaseOrder、"
                        + "PP.ProductionOrder、FI.JournalEntry;可选 status 过滤(CREATED/APPROVED/ISSUED/POSTED/…)。",
                schema(Map.of("entity_type", "string", "status", "string?"))));
        tools.add(tool("orgmind_events",
                "查询最近入湖的领域事件流(审计与实时动态)。",
                schema(Map.of("limit", "integer?"))));
        tools.add(tool("orgmind_ontology",
                "查询 NextERP 领域本体(从代码派生):kind=module|event|object|action;"
                        + "可选 name 精确匹配(事件含参数 schema,业务对象含字段与关联边,动作含服务方法签名)。",
                schema(Map.of("kind", "string", "name", "string?"))));
        tools.add(tool("orgmind_search",
                "按关键词检索本体(事件/业务对象/动作/模块名与描述),返回最相关条目。",
                schema(Map.of("q", "string"))));
        ObjectNode result = MAPPER.createObjectNode();
        result.set("tools", tools);
        return result;
    }

    private JsonNode tool(String name, String description, JsonNode inputSchema) {
        ObjectNode t = MAPPER.createObjectNode();
        t.put("name", name);
        t.put("description", description);
        t.set("inputSchema", inputSchema);
        return t;
    }

    /** 简化 schema:类型字符串后缀 "?" 表示可选 */
    private JsonNode schema(Map<String, String> props) {
        ObjectNode schema = MAPPER.createObjectNode();
        schema.put("type", "object");
        ObjectNode properties = MAPPER.createObjectNode();
        props.forEach((k, v) -> {
            ObjectNode p = MAPPER.createObjectNode();
            boolean optional = v.endsWith("?");
            p.put("type", optional ? v.substring(0, v.length() - 1) : v);
            properties.set(k, p);
        });
        schema.set("properties", properties);
        return schema;
    }

    // ---------------- 工具实现 ----------------

    private JsonNode toolsCall(JsonNode params) throws IOException {
        String name = params.path("name").asText();
        JsonNode args = params.path("arguments");
        String text;
        boolean isError = false;
        try {
            text = switch (name) {
                case "orgmind_metrics" -> pretty(get("/api/metrics"
                        + qs("key", args.path("key"))));
                case "orgmind_state" -> pretty(get("/api/state/"
                        + enc(args.path("entity_type").asText("SD.SalesOrder"))
                        + qs("status", args.path("status"))));
                case "orgmind_events" -> pretty(get("/api/events/recent"));
                case "orgmind_ontology" -> pretty(ontologyQuery(
                        args.path("kind").asText("module"), args.path("name").asText(null)));
                case "orgmind_search" -> pretty(ontologySearch(args.path("q").asText("").toLowerCase()));
                default -> {
                    isError = true;
                    yield "未知工具: " + name;
                }
            };
        } catch (Exception e) {
            isError = true;
            text = "查询失败:" + e.getMessage()
                    + "\n(请确认 orgmind 服务已启动:" + baseUrl + ")";
        }
        ObjectNode result = MAPPER.createObjectNode();
        ArrayNode content = MAPPER.createArrayNode();
        ObjectNode c = MAPPER.createObjectNode();
        c.put("type", "text");
        c.put("text", text);
        content.add(c);
        result.set("content", content);
        result.put("isError", isError);
        return result;
    }

    private JsonNode ontologyQuery(String kind, String name) {
        String field = switch (kind) {
            case "event" -> "events";
            case "object" -> "businessObjects";
            case "action" -> "actions";
            default -> "modules";
        };
        JsonNode all = ontology.path(field);
        if (name == null || name.isBlank()) {
            return all;
        }
        ArrayNode matched = MAPPER.createArrayNode();
        for (JsonNode n : all) {
            if (name.equals(n.path("name").asText()) || name.equals(n.path("action").asText())) {
                matched.add(n);
            }
        }
        return matched;
    }

    private JsonNode ontologySearch(String q) {
        if (q == null || q.isBlank()) {
            return MAPPER.createObjectNode().put("error", "缺少关键词 q");
        }
        ArrayNode hits = MAPPER.createArrayNode();
        for (String field : new String[] {"events", "businessObjects", "actions", "modules"}) {
            for (JsonNode n : ontology.path(field)) {
                if (n.toString().toLowerCase().contains(q)) {
                    ObjectNode hit = MAPPER.createObjectNode();
                    hit.put("kind", field);
                    hit.set("entry", n);
                    if (hits.size() < 20) {
                        hits.add(hit);
                    }
                }
            }
        }
        ObjectNode result = MAPPER.createObjectNode();
        result.put("query", q);
        result.set("hits", hits);
        return result;
    }

    // ---------------- HTTP 与工具函数 ----------------

    private JsonNode get(String pathAndQuery) throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(baseUrl + pathAndQuery))
                .timeout(Duration.ofSeconds(5))
                .GET()
                .build();
        HttpResponse<String> response = http.send(request, HttpResponse.BodyHandlers.ofString());
        if (response.statusCode() != 200) {
            throw new IOException("HTTP " + response.statusCode() + " " + pathAndQuery);
        }
        return MAPPER.readTree(response.body());
    }

    private static String enc(String value) {
        return URLEncoder.encode(value, StandardCharsets.UTF_8);
    }

    private static String qs(String name, JsonNode value) {
        if (value == null || value.isNull() || value.asText().isBlank()) {
            return "";
        }
        return "?" + name + "=" + enc(value.asText());
    }

    private static String pretty(JsonNode node) throws IOException {
        return MAPPER.writerWithDefaultPrettyPrinter().writeValueAsString(node);
    }
}
