package com.rsc.aicode.service;

import com.mybatisflex.core.query.QueryWrapper;
import com.mybatisflex.core.service.IService;
import com.rsc.aicode.model.dto.app.AppAddRequest;
import com.rsc.aicode.model.dto.app.AppQueryRequest;
import com.rsc.aicode.model.entity.App;
import com.rsc.aicode.model.entity.User;
import com.rsc.aicode.model.vo.AppVO;
import reactor.core.publisher.Flux;

import java.util.List;

/**
 * 应用 服务层。
 *
 * @author 程序员小帅
 */
public interface AppService extends IService<App> {

    public Long createApp(AppAddRequest appAddRequest, User loginUser);

    public AppVO getAppVO(App app);

    public QueryWrapper getQueryWrapper(AppQueryRequest appQueryRequest);

    List<AppVO> getAppVOList(List<App> appList);

    Flux<String> chatToGenCode(Long appId, String message, User loginUser);

    String deployApp(Long appId, User loginUser);

    public void generateAppScreenshotAsync(Long appId, String appUrl);
}
