package com.xxcm.game.manager.biz.modular.loginlogoutlog.convert;

import com.xxcm.game.manager.biz.modular.loginlogoutlog.entity.RoleLoginLogoutLog;
import com.xxcm.game.manager.kafka.log.toServer.manager.actionlog.entity.RoleLogInOutLog;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

/**
 * @Author: caochaojie
 * @Date: 2025-11-1419:14
 */
@Mapper(componentModel = "spring")
public interface LoginLogoutConvert {

    @Mapping(target = "lastLoginTime", expression = "java(new java.util.Date(log.getLastLoginTime()))")
    @Mapping(target = "lastOfflineTime", expression = "java(new java.util.Date(log.getLastOfflineTime()))")
    @Mapping(target = "eventCreateTime", expression = "java(new java.util.Date(log.getEventCreateTime()))")
    RoleLoginLogoutLog convert(RoleLogInOutLog log);
}
