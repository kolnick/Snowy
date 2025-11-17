<template>
	<a-card :bordered="false" style="width: 100%">
		<a-form ref="searchFormRef" :model="searchFormState">
			<a-row :gutter="10">
				<a-col :xs="24" :sm="6" :md="6" :lg="6" :xl="6">
					<a-form-item label="平台Id" name="platformId">
						<a-input v-model:value="searchFormState.platformId" placeholder="请输入平台Id" />
					</a-form-item>
				</a-col>
				<a-col :xs="24" :sm="6" :md="6" :lg="6" :xl="6">
					<a-form-item label="区服ID" name="serverId">
						<a-input v-model:value="searchFormState.serverId" placeholder="请输入区服ID" />
					</a-form-item>
				</a-col>
				<a-col :xs="24" :sm="6" :md="6" :lg="6" :xl="6">
					<a-form-item label="角色名称" name="name">
						<a-input v-model:value="searchFormState.name" placeholder="请输入角色名称" />
					</a-form-item>
				</a-col>
				<a-col :xs="24" :sm="6" :md="6" :lg="6" :xl="6">
					<a-form-item>
						<a-space>
							<a-button type="primary" @click="tableRef.refresh(true)">
								<template #icon>
									<SearchOutlined />
								</template>
								查询
							</a-button>
							<a-button @click="reset">
								<template #icon>
									<redo-outlined />
								</template>
								重置
							</a-button>
						</a-space>
					</a-form-item>
				</a-col>
			</a-row>
		</a-form>
		<s-table
			ref="tableRef"
			:columns="columns"
			:data="loadData"
			:alert="options.alert.show"
			bordered
			:row-key="(record) => record.id"
			:tool-config="toolConfig"
			:row-selection="options.rowSelection"
			:scroll="{ x: 'max-content' }"
		>
			<template #operator class="table-operator">
				<a-space>
					<a-button type="primary" @click="formRef.onOpen()" v-if="hasPerm('roleLoginLogoutLogAdd')">
						<template #icon>
							<plus-outlined />
						</template>
						新增
					</a-button>
					<a-button @click="importModelRef.onOpen()" v-if="hasPerm('roleLoginLogoutLogImport')">
						<template #icon>
							<import-outlined />
						</template>
						<span>导入</span>
					</a-button>
					<a-button @click="exportData" v-if="hasPerm('roleLoginLogoutLogExport')">
						<template #icon>
							<export-outlined />
						</template>
						<span>导出</span>
					</a-button>
					<xn-batch-button
						v-if="hasPerm('roleLoginLogoutLogBatchDelete')"
						buttonName="批量删除"
						icon="DeleteOutlined"
						buttonDanger
						:selectedRowKeys="selectedRowKeys"
						@batchCallBack="deleteBatchRoleLoginLogoutLog"
					/>
				</a-space>
			</template>
			<template #bodyCell="{ column, record }">
				<template v-if="column.dataIndex === 'action'">
					<a-space>
						<a @click="formRef.onOpen(record)" v-if="hasPerm('roleLoginLogoutLogEdit')">编辑</a>
						<a-divider type="vertical" v-if="hasPerm(['roleLoginLogoutLogEdit', 'roleLoginLogoutLogDelete'], 'and')" />
						<a-popconfirm title="确定要删除吗？" @confirm="deleteRoleLoginLogoutLog(record)">
							<a-button type="link" danger size="small" v-if="hasPerm('roleLoginLogoutLogDelete')">删除</a-button>
						</a-popconfirm>
					</a-space>
				</template>
			</template>
		</s-table>
	</a-card>
	<ImportModel ref="importModelRef" />
	<Form ref="formRef" @successful="tableRef.refresh()" />
</template>

<script setup name="loginlogoutlog">
	import { cloneDeep } from 'lodash-es'
	import Form from './form.vue'
	import ImportModel from './importModel.vue'
	import downloadUtil from '@/utils/downloadUtil'
	import roleLoginLogoutLogApi from '@/api/biz/roleLoginLogoutLogApi'

	const searchFormState = ref({})
	const searchFormRef = ref()
	const tableRef = ref()
	const importModelRef = ref()
	const formRef = ref()
	const toolConfig = { refresh: true, height: true, columnSetting: true, striped: false }
	const columns = [
		{
			title: '平台Id',
			dataIndex: 'platformId'
		},
		{
			title: '最后一次登录的来源',
			dataIndex: 'lastLoginSource'
		},
		{
			title: '设备ID',
			dataIndex: 'deviceId'
		},
		{
			title: '主服ID',
			dataIndex: 'mainId'
		},
		{
			title: '区服ID',
			dataIndex: 'serverId'
		},
		{
			title: '时间',
			dataIndex: 'eventCreateTime'
		},
		{
			title: '角色Id',
			dataIndex: 'roleId'
		},
		{
			title: '用户ID',
			dataIndex: 'uid'
		},
		{
			title: '角色名称',
			dataIndex: 'name'
		},
		{
			title: '平台id',
			dataIndex: 'ptAccountId'
		},
		{
			title: '日志类型',
			dataIndex: 'logType'
		},
		{
			title: '等级',
			dataIndex: 'level'
		},
		{
			title: 'vip等级',
			dataIndex: 'vipLevel'
		},
		{
			title: '最后一次登录时间',
			dataIndex: 'lastLoginTime'
		},
		{
			title: '最后一次登出时间',
			dataIndex: 'lastOfflineTime'
		},
		{
			title: '最后一次登录IP',
			dataIndex: 'lastLoginIp'
		}
	]
	// 操作栏通过权限判断是否显示
	if (hasPerm(['roleLoginLogoutLogEdit', 'roleLoginLogoutLogDelete'])) {
		columns.push({
			title: '操作',
			dataIndex: 'action',
			align: 'center',
			fixed: 'right'
		})
	}
	const selectedRowKeys = ref([])
	// 列表选择配置
	const options = {
		alert: {
			show: true,
			clear: () => {
				selectedRowKeys.value = ref([])
			}
		},
		rowSelection: {
			onChange: (selectedRowKey, selectedRows) => {
				selectedRowKeys.value = selectedRowKey
			}
		}
	}
	const loadData = (parameter) => {
		const searchFormParam = cloneDeep(searchFormState.value)
		return roleLoginLogoutLogApi.roleLoginLogoutLogPage(Object.assign(parameter, searchFormParam)).then((data) => {
			return data
		})
	}
	// 重置
	const reset = () => {
		searchFormRef.value.resetFields()
		tableRef.value.refresh(true)
	}
	// 删除
	const deleteRoleLoginLogoutLog = (record) => {
		let params = [
			{
				id: record.id
			}
		]
		roleLoginLogoutLogApi.roleLoginLogoutLogDelete(params).then(() => {
			tableRef.value.refresh(true)
		})
	}
	// 导出
	const exportData = () => {
		if (selectedRowKeys.value.length > 0) {
			const params = selectedRowKeys.value.map((m) => {
				return {
					id: m
				}
			})
			roleLoginLogoutLogApi.roleLoginLogoutLogExport(params).then((res) => {
				downloadUtil.resultDownload(res)
			})
		} else {
			roleLoginLogoutLogApi.roleLoginLogoutLogExport([]).then((res) => {
				downloadUtil.resultDownload(res)
			})
		}
	}
	// 批量删除
	const deleteBatchRoleLoginLogoutLog = (params) => {
		roleLoginLogoutLogApi.roleLoginLogoutLogDelete(params).then(() => {
			tableRef.value.clearRefreshSelected()
		})
	}
</script>
