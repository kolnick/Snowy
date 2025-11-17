import { baseRequest } from '@/utils/request'

const request = (url, ...arg) => baseRequest(`/biz/loginlogoutlog/` + url, ...arg)

/**
 * 角色登录登出日志Api接口管理器
 *
 * @author caochaojie
 * @date  2025/11/17 18:35
 **/
export default {
	// 获取角色登录登出日志分页
	roleLoginLogoutLogPage(data) {
		return request('page', data, 'get')
	},
	// 提交角色登录登出日志表单 edit为true时为编辑，默认为新增
	roleLoginLogoutLogSubmitForm(data, edit = false) {
		return request(edit ? 'edit' : 'add', data)
	},
	// 删除角色登录登出日志
	roleLoginLogoutLogDelete(data) {
		return request('delete', data)
	},
	// 获取角色登录登出日志详情
	roleLoginLogoutLogDetail(data) {
		return request('detail', data, 'get')
	},
	// 下载角色登录登出日志导入模板
    roleLoginLogoutLogDownloadTemplate(data) {
        return request('downloadImportTemplate', data, 'get', {
            responseType: 'blob'
        })
    },
    // 导入角色登录登出日志
    roleLoginLogoutLogImport(data) {
        return request('importData', data)
    },
    // 导出角色登录登出日志
    roleLoginLogoutLogExport(data) {
        return request('exportData', data, 'post', {
            responseType: 'blob'
        })
    }
}
