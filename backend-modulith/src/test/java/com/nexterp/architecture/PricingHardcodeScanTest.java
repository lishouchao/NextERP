package com.nexterp.architecture;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * E1 验收:税率零硬编码扫描
 * main 源码不得出现 "0.13" 字面量(税率必须走 MWST 条件记录配置)
 * 种子数据/测试中的税率数值属配置数据,不在扫描范围
 *
 * @author NextERP
 */
class PricingHardcodeScanTest {

    private static final Pattern HARDCODED_TAX = Pattern.compile("\"0\\.13\"");

    @Test
    @DisplayName("main 源码无 0.13 硬编码 (E1 验收)")
    void mainSourcesContainNoHardcodedTaxRate() throws IOException {
        Path mainJava = Path.of("src/main/java");
        assertTrue(Files.exists(mainJava), "src/main/java 不存在,请在 backend-modulith 目录运行");

        try (Stream<Path> paths = Files.walk(mainJava)) {
            List<Path> violations = paths
                    .filter(p -> p.toString().endsWith(".java"))
                    .filter(p -> {
                        try {
                            return HARDCODED_TAX.matcher(Files.readString(p)).find();
                        } catch (IOException e) {
                            return false;
                        }
                    })
                    .toList();

            assertTrue(violations.isEmpty(),
                    "发现 0.13 硬编码(税率必须走 MWST 条件记录): " + violations);
        }
    }
}
