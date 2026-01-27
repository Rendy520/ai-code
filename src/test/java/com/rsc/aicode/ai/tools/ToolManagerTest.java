package com.rsc.aicode.ai.tools;

import jakarta.annotation.Resource;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Arrays;

@SpringBootTest
class ToolManagerTest {

    @Resource
    private ToolManager toolManager;

    @Test
    void getAllTools() {
        Arrays.stream(toolManager.getAllTools()).forEach(tool -> {
            System.out.println(tool.getToolName());
        });
        Assertions.assertNotNull(toolManager);
    }
}