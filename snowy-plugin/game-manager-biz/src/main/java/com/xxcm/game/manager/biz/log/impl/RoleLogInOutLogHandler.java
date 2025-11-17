package com.xxcm.game.manager.biz.log.impl;

import com.xxcm.game.manager.biz.log.PlayerLogHandler;
import com.xxcm.game.manager.biz.modular.loginlogoutlog.convert.LoginLogoutConvert;
import com.xxcm.game.manager.biz.modular.loginlogoutlog.mapper.RoleLoginLogoutLogMapper;
import com.xxcm.game.manager.kafka.log.toServer.manager.actionlog.entity.RoleLogInOutLog;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * @Author: caochaojie
 * @Date: 2025-11-1418:46
 */
@Component
public class RoleLogInOutLogHandler implements PlayerLogHandler<RoleLogInOutLog> {

    @Autowired
    private LoginLogoutConvert loginLogoutConvert;
    @Autowired
    private RoleLoginLogoutLogMapper roleLoginLogoutLogMapper;

    @Override
    public void handle(RoleLogInOutLog log) {
        roleLoginLogoutLogMapper.insert(loginLogoutConvert.convert(log));
    }
}
