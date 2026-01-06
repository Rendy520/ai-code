package com.rsc.aicode.core;

import com.rsc.aicode.ai.AiCodeGeneratorService;
import com.rsc.aicode.ai.Model.HtmlCodeResult;
import com.rsc.aicode.ai.Model.MultiFileCodeResult;
import com.rsc.aicode.exception.BusinessException;
import com.rsc.aicode.exception.ErrorCode;
import com.rsc.aicode.model.enums.CodeGenTypeEnum;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.io.File;

@Service
public class AiCodeGeneratorFacade {

    @Resource
    AiCodeGeneratorService aiCodeGeneratorService;

    /**
     * 统一入口：根据类型生成并保存代码
     *
     * @param userMessage     用户提示词
     * @param codeGenTypeEnum 生成类型
     * @return 保存的目录
     */
    public  File generateAndSaveCode(String userMessage, CodeGenTypeEnum codeGenTypeEnum) {
         if (codeGenTypeEnum == null) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "生成类型为空");
        }
        return switch (codeGenTypeEnum) {
            case HTML -> generateHtmlCodeAndSave(userMessage);
            case MULTI_FILE -> generateMultiFileCodeAndSave(userMessage);
            default -> {
                String errorMessage = "不支持的生成类型: " +  codeGenTypeEnum;
                throw new BusinessException(ErrorCode.PARAMS_ERROR, errorMessage);
            }
        };
    }

    /**
     * 生成 HTML 模式的代码并保存
     *
     * @param userMessage 用户提示词
     * @return 保存的目录
     */
     private File generateHtmlCodeAndSave(String userMessage) {
        HtmlCodeResult result = aiCodeGeneratorService.generateHtmlCode(userMessage);
        return CodeFileSaver.saveHtmlCodeResult(result);
     }


    /**
     * 生成多文件模式的代码并保存
     *
     * @param userMessage 用户提示词
     * @return 保存的目录
     */
    private File generateMultiFileCodeAndSave(String userMessage) {
        MultiFileCodeResult  result = aiCodeGeneratorService.generateMultiFileCode(userMessage);
         return CodeFileSaver.saveMultiFileCodeResult(result);
    }
}
