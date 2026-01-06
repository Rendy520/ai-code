package com.rsc.aicode.core;

import com.rsc.aicode.model.enums.CodeGenTypeEnum;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.File;

@SpringBootTest
class AiCodeGeneratorFacadeTest {

    @Resource
    private AiCodeGeneratorFacade aiCodeGeneratorFacade;

    @Test
    void generateAndSaveCode() {
        // File file = aiCodeGeneratorFacade.generateAndSaveCode("任务记录网站，不超过30行", CodeGenTypeEnum.MULTI_FILE);
        File file = aiCodeGeneratorFacade.generateAndSaveCode("任务记录网站，不超过20行", CodeGenTypeEnum.HTML);
        Assertions.assertNotNull(file);
    }
}
