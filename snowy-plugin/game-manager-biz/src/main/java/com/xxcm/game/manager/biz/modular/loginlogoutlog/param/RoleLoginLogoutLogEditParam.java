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
package com.xxcm.game.manager.biz.modular.loginlogoutlog.param;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.DateTimeFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 角色登录登出日志编辑参数
 *
 * @author caochaojie
 * @date  2025/11/17 18:35
 **/
@Getter
@Setter
public class RoleLoginLogoutLogEditParam {

    /** 日志ID */
    @ExcelProperty("日志ID")
    @Schema(description = "日志ID", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "id不能为空")
    private Long id;

    /** 平台Id */
    @ExcelProperty("平台Id")
    @Schema(description = "平台Id")
    private Integer platformId;

    /** 最后一次登录的来源 */
    @ExcelProperty("最后一次登录的来源")
    @Schema(description = "最后一次登录的来源")
    private Integer lastLoginSource;

    /** 设备ID */
    @ExcelProperty("设备ID")
    @Schema(description = "设备ID")
    private String deviceId;

    /** 主服ID */
    @ExcelProperty("主服ID")
    @Schema(description = "主服ID")
    private Integer mainId;

    /** 区服ID */
    @ExcelProperty("区服ID")
    @Schema(description = "区服ID")
    private Integer serverId;

    /** 时间 */
    @DateTimeFormat("yyyy-MM-dd HH:mm:ss")
    @ExcelProperty("时间")
    @Schema(description = "时间")
    private Date eventCreateTime;

    /** 角色Id */
    @ExcelProperty("角色Id")
    @Schema(description = "角色Id")
    private Long roleId;

    /** 用户ID */
    @ExcelProperty("用户ID")
    @Schema(description = "用户ID")
    private Long uid;

    /** 角色名称 */
    @ExcelProperty("角色名称")
    @Schema(description = "角色名称")
    private String name;

    /** 平台id */
    @ExcelProperty("平台id")
    @Schema(description = "平台id")
    private String ptAccountId;

    /** 日志类型 */
    @ExcelProperty("日志类型")
    @Schema(description = "日志类型")
    private Integer logType;

    /** 等级 */
    @ExcelProperty("等级")
    @Schema(description = "等级")
    private Integer level;

    /** vip等级 */
    @ExcelProperty("vip等级")
    @Schema(description = "vip等级")
    private Integer vipLevel;

    /** 最后一次登录时间 */
    @DateTimeFormat("yyyy-MM-dd HH:mm:ss")
    @ExcelProperty("最后一次登录时间")
    @Schema(description = "最后一次登录时间")
    private Date lastLoginTime;

    /** 最后一次登出时间 */
    @DateTimeFormat("yyyy-MM-dd HH:mm:ss")
    @ExcelProperty("最后一次登出时间")
    @Schema(description = "最后一次登出时间")
    private Date lastOfflineTime;

    /** 最后一次登录IP */
    @ExcelProperty("最后一次登录IP")
    @Schema(description = "最后一次登录IP")
    private String lastLoginIp;

}
