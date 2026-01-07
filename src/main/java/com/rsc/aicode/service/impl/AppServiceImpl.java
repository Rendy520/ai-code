package com.rsc.aicode.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.rsc.aicode.model.entity.App;
import com.rsc.aicode.mapper.AppMapper;
import com.rsc.aicode.service.AppService;
import org.springframework.stereotype.Service;

/**
 * 应用 服务层实现。
 *
 * @author 程序员小帅
 */
@Service
public class AppServiceImpl extends ServiceImpl<AppMapper, App>  implements AppService{

}
