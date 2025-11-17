/*
 * Copyright [2022] [https://www.xiaonuo.vip]
 *
 * Snowy采用APACHE LICENSE 2.0开源协议，您在使用过程中，需要注意以下几点：
 *
 * 1.请不要删除和修改根目录下的LICENSE文件。
 * 2.请不要删除和修改Snowy源码头部的版权声明。
 * 3.本项目代码可免费商业使用，商业使用请保留源码和相关描述文件的项目出处，作者声明等。
 * 4.分发源码时候，请注明软件出处 https://www.xiaonuo.vip
 * 5.不可二次分发开源参与同类竞品，如有想法可联系团队xiaonuobase@qq.com商议合作。
 * 6.若您的项目无法满足以上几点，需要更多功能代码，获取Snowy商业授权许可，请在官网购买授权，地址为 https://www.xiaonuo.vip
 */
package com.xxcm.game.manager.biz.modular.loginlogoutlog.service;

import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.xxcm.game.manager.biz.modular.loginlogoutlog.entity.RoleLoginLogoutLog;
import com.xxcm.game.manager.biz.modular.loginlogoutlog.param.RoleLoginLogoutLogAddParam;
import com.xxcm.game.manager.biz.modular.loginlogoutlog.param.RoleLoginLogoutLogEditParam;
import com.xxcm.game.manager.biz.modular.loginlogoutlog.param.RoleLoginLogoutLogIdParam;
import com.xxcm.game.manager.biz.modular.loginlogoutlog.param.RoleLoginLogoutLogPageParam;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

/**
 * 角色登录登出日志Service接口
 *
 * @author caochaojie
 * @date 2025/11/17 18:35
 **/
public interface RoleLoginLogoutLogService extends IService<RoleLoginLogoutLog> {

    /**
     * 获取角色登录登出日志分页
     *
     * @author caochaojie
     * @date 2025/11/17 18:35
     */
    Page<RoleLoginLogoutLog> page(RoleLoginLogoutLogPageParam roleLoginLogoutLogPageParam);

    /**
     * 添加角色登录登出日志
     *
     * @author caochaojie
     * @date 2025/11/17 18:35
     */
    void add(RoleLoginLogoutLogAddParam roleLoginLogoutLogAddParam);

    /**
     * 编辑角色登录登出日志
     *
     * @author caochaojie
     * @date 2025/11/17 18:35
     */
    void edit(RoleLoginLogoutLogEditParam roleLoginLogoutLogEditParam);

    /**
     * 删除角色登录登出日志
     *
     * @author caochaojie
     * @date 2025/11/17 18:35
     */
    void delete(List<RoleLoginLogoutLogIdParam> roleLoginLogoutLogIdParamList);

    /**
     * 获取角色登录登出日志详情
     *
     * @author caochaojie
     * @date 2025/11/17 18:35
     */
    RoleLoginLogoutLog detail(RoleLoginLogoutLogIdParam roleLoginLogoutLogIdParam);

    /**
     * 获取角色登录登出日志详情
     *
     * @author caochaojie
     * @date 2025/11/17 18:35
     **/
    RoleLoginLogoutLog queryEntity(Long id);

    /**
     * 下载角色登录登出日志导入模板
     *
     * @author caochaojie
     * @date 2025/11/17 18:35
     */
    void downloadImportTemplate(HttpServletResponse response) throws IOException;

    /**
     * 导入角色登录登出日志
     *
     * @author caochaojie
     * @date 2025/11/17 18:35
     **/
    JSONObject importData(MultipartFile file);

    /**
     * 导出角色登录登出日志
     *
     * @author caochaojie
     * @date 2025/11/17 18:35
     */
    void exportData(List<RoleLoginLogoutLogIdParam> roleLoginLogoutLogIdParamList, HttpServletResponse response) throws IOException;
}
