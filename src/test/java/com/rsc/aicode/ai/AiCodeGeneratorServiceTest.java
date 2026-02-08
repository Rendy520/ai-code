package com.rsc.aicode.ai;

import com.rsc.aicode.ai.model.HtmlCodeResult;
import com.rsc.aicode.ai.model.MultiFileCodeResult;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class AiCodeGeneratorServiceTest {

    @Resource
    AiCodeGeneratorService aiCodeGeneratorService;

    @Test
    void generateHtmlCode() {
        HtmlCodeResult code = aiCodeGeneratorService.generateHtmlCode("为我做一个程序员小帅的博客，不超过20行");
        Assertions.assertNotNull( code);
    }

    @Test
    void generateMutiFileCode() {
        MultiFileCodeResult code = aiCodeGeneratorService.generateMultiFileCode("做个程序员小帅的留言板，不超过30行");
        Assertions.assertNotNull( code);

    }
}
