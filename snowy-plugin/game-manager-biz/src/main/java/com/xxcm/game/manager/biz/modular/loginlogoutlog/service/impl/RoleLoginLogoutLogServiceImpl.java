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
package com.xxcm.game.manager.biz.modular.loginlogoutlog.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DatePattern;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.alibaba.excel.EasyExcel;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xxcm.game.manager.biz.modular.loginlogoutlog.entity.RoleLoginLogoutLog;
import com.xxcm.game.manager.biz.modular.loginlogoutlog.mapper.RoleLoginLogoutLogMapper;
import com.xxcm.game.manager.biz.modular.loginlogoutlog.param.RoleLoginLogoutLogAddParam;
import com.xxcm.game.manager.biz.modular.loginlogoutlog.param.RoleLoginLogoutLogEditParam;
import com.xxcm.game.manager.biz.modular.loginlogoutlog.param.RoleLoginLogoutLogIdParam;
import com.xxcm.game.manager.biz.modular.loginlogoutlog.param.RoleLoginLogoutLogPageParam;
import com.xxcm.game.manager.biz.modular.loginlogoutlog.service.RoleLoginLogoutLogService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.common.util.CommonDownloadUtil;
import vip.xiaonuo.common.util.CommonResponseUtil;

import java.io.File;
import java.io.IOException;
import java.util.List;

/**
 * 角色登录登出日志Service接口实现类
 *
 * @author caochaojie
 * @date 2025/11/17 18:35
 **/
@Service
public class RoleLoginLogoutLogServiceImpl extends ServiceImpl<RoleLoginLogoutLogMapper, RoleLoginLogoutLog> implements RoleLoginLogoutLogService {

    @Override
    public Page<RoleLoginLogoutLog> page(RoleLoginLogoutLogPageParam roleLoginLogoutLogPageParam) {
        QueryWrapper<RoleLoginLogoutLog> queryWrapper = new QueryWrapper<RoleLoginLogoutLog>().checkSqlInjection();
        if (ObjectUtil.isNotEmpty(roleLoginLogoutLogPageParam.getPlatformId())) {
            queryWrapper.lambda().eq(RoleLoginLogoutLog::getPlatformId, roleLoginLogoutLogPageParam.getPlatformId());
        }
        if (ObjectUtil.isNotEmpty(roleLoginLogoutLogPageParam.getServerId())) {
            queryWrapper.lambda().eq(RoleLoginLogoutLog::getServerId, roleLoginLogoutLogPageParam.getServerId());
        }
        if (ObjectUtil.isNotEmpty(roleLoginLogoutLogPageParam.getName())) {
            queryWrapper.lambda().like(RoleLoginLogoutLog::getName, roleLoginLogoutLogPageParam.getName());
        }
        if (ObjectUtil.isAllNotEmpty(roleLoginLogoutLogPageParam.getSortField(), roleLoginLogoutLogPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(roleLoginLogoutLogPageParam.getSortOrder());
            queryWrapper.orderBy(true, roleLoginLogoutLogPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()), StrUtil.toUnderlineCase(roleLoginLogoutLogPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(RoleLoginLogoutLog::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(RoleLoginLogoutLogAddParam roleLoginLogoutLogAddParam) {
        RoleLoginLogoutLog roleLoginLogoutLog = BeanUtil.toBean(roleLoginLogoutLogAddParam, RoleLoginLogoutLog.class);
        this.save(roleLoginLogoutLog);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(RoleLoginLogoutLogEditParam roleLoginLogoutLogEditParam) {
        RoleLoginLogoutLog roleLoginLogoutLog = this.queryEntity(roleLoginLogoutLogEditParam.getId());
        BeanUtil.copyProperties(roleLoginLogoutLogEditParam, roleLoginLogoutLog);
        this.updateById(roleLoginLogoutLog);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<RoleLoginLogoutLogIdParam> roleLoginLogoutLogIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(roleLoginLogoutLogIdParamList, RoleLoginLogoutLogIdParam::getId));
    }

    @Override
    public RoleLoginLogoutLog detail(RoleLoginLogoutLogIdParam roleLoginLogoutLogIdParam) {
        return this.queryEntity(roleLoginLogoutLogIdParam.getId());
    }

    @Override
    public RoleLoginLogoutLog queryEntity(Long id) {
        RoleLoginLogoutLog roleLoginLogoutLog = this.getById(id);
        if (ObjectUtil.isEmpty(roleLoginLogoutLog)) {
            throw new CommonException("角色登录登出日志不存在，id值为：{}", id);
        }
        return roleLoginLogoutLog;
    }

    @Override
    public void downloadImportTemplate(HttpServletResponse response) throws IOException {
        File tempFile = null;
        try {
            List<RoleLoginLogoutLogEditParam> dataList = CollectionUtil.newArrayList();
            String fileName = "角色登录登出日志导入模板_" + DateUtil.format(DateTime.now(), DatePattern.PURE_DATETIME_PATTERN) + ".xlsx";
            tempFile = FileUtil.file(FileUtil.getTmpDir() + FileUtil.FILE_SEPARATOR + fileName);
            EasyExcel.write(tempFile.getPath(), RoleLoginLogoutLogEditParam.class).sheet("角色登录登出日志").doWrite(dataList);
            CommonDownloadUtil.download(tempFile, response);
        } catch (Exception e) {
            log.error(">>> 角色登录登出日志导入模板下载失败：", e);
            CommonResponseUtil.renderError(response, "角色登录登出日志导入模板下载失败");
        } finally {
            FileUtil.del(tempFile);
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public JSONObject importData(MultipartFile file) {
        try {
            int successCount = 0;
            int errorCount = 0;
            JSONArray errorDetail = JSONUtil.createArray();
            // 创建临时文件
            File tempFile = FileUtil.writeBytes(file.getBytes(), FileUtil.file(FileUtil.getTmpDir() + FileUtil.FILE_SEPARATOR + "roleLoginLogoutLogImportTemplate.xlsx"));
            // 读取excel
            List<RoleLoginLogoutLogEditParam> roleLoginLogoutLogEditParamList = EasyExcel.read(tempFile).head(RoleLoginLogoutLogEditParam.class).sheet().headRowNumber(1).doReadSync();
            List<RoleLoginLogoutLog> allDataList = this.list();
            for (int i = 0; i < roleLoginLogoutLogEditParamList.size(); i++) {
                JSONObject jsonObject = this.doImport(allDataList, roleLoginLogoutLogEditParamList.get(i), i);
                if (jsonObject.getBool("success")) {
                    successCount += 1;
                } else {
                    errorCount += 1;
                    errorDetail.add(jsonObject);
                }
            }
            return JSONUtil.createObj().set("totalCount", roleLoginLogoutLogEditParamList.size()).set("successCount", successCount).set("errorCount", errorCount).set("errorDetail", errorDetail);
        } catch (Exception e) {
            log.error(">>> 角色登录登出日志导入失败：", e);
            throw new CommonException("角色登录登出日志导入失败");
        }
    }

    public JSONObject doImport(List<RoleLoginLogoutLog> allDataList, RoleLoginLogoutLogEditParam roleLoginLogoutLogEditParam, int i) {
        Long id = roleLoginLogoutLogEditParam.getId();
        if (ObjectUtil.hasEmpty(id)) {
            return JSONUtil.createObj().set("index", i + 1).set("success", false).set("msg", "必填字段存在空值");
        } else {
            try {
                int index = CollStreamUtil.toList(allDataList, RoleLoginLogoutLog::getId).indexOf(roleLoginLogoutLogEditParam.getId());
                RoleLoginLogoutLog roleLoginLogoutLog;
                boolean isAdd = false;
                if (index == -1) {
                    isAdd = true;
                    roleLoginLogoutLog = new RoleLoginLogoutLog();
                } else {
                    roleLoginLogoutLog = allDataList.get(index);
                }
                BeanUtil.copyProperties(roleLoginLogoutLogEditParam, roleLoginLogoutLog);
                if (isAdd) {
                    allDataList.add(roleLoginLogoutLog);
                } else {
                    allDataList.remove(index);
                    allDataList.add(index, roleLoginLogoutLog);
                }
                this.saveOrUpdate(roleLoginLogoutLog);
                return JSONUtil.createObj().set("success", true);
            } catch (Exception e) {
                log.error(">>> 数据导入异常：", e);
                return JSONUtil.createObj().set("success", false).set("index", i + 1).set("msg", "数据导入异常");
            }
        }
    }

    @Override
    public void exportData(List<RoleLoginLogoutLogIdParam> roleLoginLogoutLogIdParamList, HttpServletResponse response) throws IOException {
        File tempFile = null;
        try {
            List<RoleLoginLogoutLogEditParam> dataList;
            if (ObjectUtil.isNotEmpty(roleLoginLogoutLogIdParamList)) {
                List<Long> idList = CollStreamUtil.toList(roleLoginLogoutLogIdParamList, RoleLoginLogoutLogIdParam::getId);
                dataList = BeanUtil.copyToList(this.listByIds(idList), RoleLoginLogoutLogEditParam.class);
            } else {
                dataList = BeanUtil.copyToList(this.list(), RoleLoginLogoutLogEditParam.class);
            }
            String fileName = "角色登录登出日志_" + DateUtil.format(DateTime.now(), DatePattern.PURE_DATETIME_PATTERN) + ".xlsx";
            tempFile = FileUtil.file(FileUtil.getTmpDir() + FileUtil.FILE_SEPARATOR + fileName);
            EasyExcel.write(tempFile.getPath(), RoleLoginLogoutLogEditParam.class).sheet("角色登录登出日志").doWrite(dataList);
            CommonDownloadUtil.download(tempFile, response);
        } catch (Exception e) {
            log.error(">>> 角色登录登出日志导出失败：", e);
            CommonResponseUtil.renderError(response, "角色登录登出日志导出失败");
        } finally {
            FileUtil.del(tempFile);
        }
    }
}
