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
package com.xxcm.game.manager.biz.modular.loginlogoutlog.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import com.xxcm.game.manager.biz.modular.loginlogoutlog.entity.RoleLoginLogoutLog;
import com.xxcm.game.manager.biz.modular.loginlogoutlog.param.RoleLoginLogoutLogAddParam;
import com.xxcm.game.manager.biz.modular.loginlogoutlog.param.RoleLoginLogoutLogEditParam;
import com.xxcm.game.manager.biz.modular.loginlogoutlog.param.RoleLoginLogoutLogIdParam;
import com.xxcm.game.manager.biz.modular.loginlogoutlog.param.RoleLoginLogoutLogPageParam;
import com.xxcm.game.manager.biz.modular.loginlogoutlog.service.RoleLoginLogoutLogService;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import vip.xiaonuo.common.annotation.CommonLog;
import vip.xiaonuo.common.pojo.CommonResult;

import java.io.IOException;
import java.util.List;

/**
 * 角色登录登出日志控制器
 *
 * @author caochaojie
 * @date  2025/11/17 18:35
 */
@Tag(name = "角色登录登出日志控制器")
@RestController
@Validated
public class RoleLoginLogoutLogController {

    @Resource
    private RoleLoginLogoutLogService roleLoginLogoutLogService;

    /**
     * 获取角色登录登出日志分页
     *
     * @author caochaojie
     * @date  2025/11/17 18:35
     */
    @Operation(summary = "获取角色登录登出日志分页")
    @SaCheckPermission("/biz/loginlogoutlog/page")
    @GetMapping("/biz/loginlogoutlog/page")
    public CommonResult<Page<RoleLoginLogoutLog>> page(RoleLoginLogoutLogPageParam roleLoginLogoutLogPageParam) {
        return CommonResult.data(roleLoginLogoutLogService.page(roleLoginLogoutLogPageParam));
    }

    /**
     * 添加角色登录登出日志
     *
     * @author caochaojie
     * @date  2025/11/17 18:35
     */
    @Operation(summary = "添加角色登录登出日志")
    @CommonLog("添加角色登录登出日志")
    @SaCheckPermission("/biz/loginlogoutlog/add")
    @PostMapping("/biz/loginlogoutlog/add")
    public CommonResult<String> add(@RequestBody @Valid RoleLoginLogoutLogAddParam roleLoginLogoutLogAddParam) {
        roleLoginLogoutLogService.add(roleLoginLogoutLogAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑角色登录登出日志
     *
     * @author caochaojie
     * @date  2025/11/17 18:35
     */
    @Operation(summary = "编辑角色登录登出日志")
    @CommonLog("编辑角色登录登出日志")
    @SaCheckPermission("/biz/loginlogoutlog/edit")
    @PostMapping("/biz/loginlogoutlog/edit")
    public CommonResult<String> edit(@RequestBody @Valid RoleLoginLogoutLogEditParam roleLoginLogoutLogEditParam) {
        roleLoginLogoutLogService.edit(roleLoginLogoutLogEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除角色登录登出日志
     *
     * @author caochaojie
     * @date  2025/11/17 18:35
     */
    @Operation(summary = "删除角色登录登出日志")
    @CommonLog("删除角色登录登出日志")
    @SaCheckPermission("/biz/loginlogoutlog/delete")
    @PostMapping("/biz/loginlogoutlog/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<RoleLoginLogoutLogIdParam> roleLoginLogoutLogIdParamList) {
        roleLoginLogoutLogService.delete(roleLoginLogoutLogIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取角色登录登出日志详情
     *
     * @author caochaojie
     * @date  2025/11/17 18:35
     */
    @Operation(summary = "获取角色登录登出日志详情")
    @SaCheckPermission("/biz/loginlogoutlog/detail")
    @GetMapping("/biz/loginlogoutlog/detail")
    public CommonResult<RoleLoginLogoutLog> detail(@Valid RoleLoginLogoutLogIdParam roleLoginLogoutLogIdParam) {
        return CommonResult.data(roleLoginLogoutLogService.detail(roleLoginLogoutLogIdParam));
    }

    /**
     * 下载角色登录登出日志导入模板
     *
     * @author caochaojie
     * @date  2025/11/17 18:35
     */
    @Operation(summary = "下载角色登录登出日志导入模板")
    @GetMapping(value = "/biz/loginlogoutlog/downloadImportTemplate", produces = MediaType.APPLICATION_OCTET_STREAM_VALUE)
    public void downloadImportTemplate(HttpServletResponse response) throws IOException {
        roleLoginLogoutLogService.downloadImportTemplate(response);
    }

    /**
     * 导入角色登录登出日志
     *
     * @author caochaojie
     * @date  2025/11/17 18:35
     */
    @Operation(summary = "导入角色登录登出日志")
    @CommonLog("导入角色登录登出日志")
    @SaCheckPermission("/biz/loginlogoutlog/importData")
    @PostMapping("/biz/loginlogoutlog/importData")
    public CommonResult<JSONObject> importData(@RequestPart("file") MultipartFile file) {
        return CommonResult.data(roleLoginLogoutLogService.importData(file));
    }

    /**
     * 导出角色登录登出日志
     *
     * @author caochaojie
     * @date  2025/11/17 18:35
     */
    @Operation(summary = "导出角色登录登出日志")
    @SaCheckPermission("/biz/loginlogoutlog/exportData")
    @PostMapping(value = "/biz/loginlogoutlog/exportData", produces = MediaType.APPLICATION_OCTET_STREAM_VALUE)
    public void exportData(@RequestBody List<RoleLoginLogoutLogIdParam> roleLoginLogoutLogIdParamList, HttpServletResponse response) throws IOException {
        roleLoginLogoutLogService.exportData(roleLoginLogoutLogIdParamList, response);
    }
}
