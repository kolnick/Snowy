<template>
	<xn-form-container
		:title="formData.id ? '编辑角色登录登出日志' : '增加角色登录登出日志'"
		:width="700"
		v-model:open="open"
		:destroy-on-close="true"
		@close="onClose"
	>
		<a-form ref="formRef" :model="formData" :rules="formRules" layout="vertical">
			<a-form-item label="平台Id：" name="platformId">
				<a-input v-model:value="formData.platformId" placeholder="请输入平台Id" allow-clear />
			</a-form-item>
			<a-form-item label="最后一次登录的来源：" name="lastLoginSource">
				<a-input v-model:value="formData.lastLoginSource" placeholder="请输入最后一次登录的来源" allow-clear />
			</a-form-item>
			<a-form-item label="设备ID：" name="deviceId">
				<a-input v-model:value="formData.deviceId" placeholder="请输入设备ID" allow-clear />
			</a-form-item>
			<a-form-item label="主服ID：" name="mainId">
				<a-input v-model:value="formData.mainId" placeholder="请输入主服ID" allow-clear />
			</a-form-item>
			<a-form-item label="区服ID：" name="serverId">
				<a-input v-model:value="formData.serverId" placeholder="请输入区服ID" allow-clear />
			</a-form-item>
			<a-form-item label="时间：" name="eventCreateTime">
				<a-date-picker v-model:value="formData.eventCreateTime" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择时间" style="width: 100%" />
			</a-form-item>
			<a-form-item label="角色Id：" name="roleId">
				<a-input v-model:value="formData.roleId" placeholder="请输入角色Id" allow-clear />
			</a-form-item>
			<a-form-item label="用户ID：" name="uid">
				<a-input v-model:value="formData.uid" placeholder="请输入用户ID" allow-clear />
			</a-form-item>
			<a-form-item label="角色名称：" name="name">
				<a-input v-model:value="formData.name" placeholder="请输入角色名称" allow-clear />
			</a-form-item>
			<a-form-item label="平台id：" name="ptAccountId">
				<a-input v-model:value="formData.ptAccountId" placeholder="请输入平台id" allow-clear />
			</a-form-item>
			<a-form-item label="日志类型：" name="logType">
				<a-input v-model:value="formData.logType" placeholder="请输入日志类型" allow-clear />
			</a-form-item>
			<a-form-item label="等级：" name="level">
				<a-input v-model:value="formData.level" placeholder="请输入等级" allow-clear />
			</a-form-item>
			<a-form-item label="vip等级：" name="vipLevel">
				<a-input v-model:value="formData.vipLevel" placeholder="请输入vip等级" allow-clear />
			</a-form-item>
			<a-form-item label="最后一次登录时间：" name="lastLoginTime">
				<a-date-picker v-model:value="formData.lastLoginTime" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择最后一次登录时间" style="width: 100%" />
			</a-form-item>
			<a-form-item label="最后一次登出时间：" name="lastOfflineTime">
				<a-date-picker v-model:value="formData.lastOfflineTime" value-format="YYYY-MM-DD HH:mm:ss" show-time placeholder="请选择最后一次登出时间" style="width: 100%" />
			</a-form-item>
			<a-form-item label="最后一次登录IP：" name="lastLoginIp">
				<a-input v-model:value="formData.lastLoginIp" placeholder="请输入最后一次登录IP" allow-clear />
			</a-form-item>
		</a-form>
		<template #footer>
			<a-button style="margin-right: 8px" @click="onClose">关闭</a-button>
			<a-button type="primary" @click="onSubmit" :loading="submitLoading">保存</a-button>
		</template>
	</xn-form-container>
</template>

<script setup name="roleLoginLogoutLogForm">
	import { cloneDeep } from 'lodash-es'
	import { required } from '@/utils/formRules'
	import roleLoginLogoutLogApi from '@/api/biz/roleLoginLogoutLogApi'
	// 抽屉状态
	const open = ref(false)
	const emit = defineEmits({ successful: null })
	const formRef = ref()
	// 表单数据
	const formData = ref({})
	const submitLoading = ref(false)

	// 打开抽屉
	const onOpen = (record) => {
		open.value = true
		if (record) {
			let recordData = cloneDeep(record)
			formData.value = Object.assign({}, recordData)
		}
	}
	// 关闭抽屉
	const onClose = () => {
		formRef.value.resetFields()
		formData.value = {}
		open.value = false
	}
	// 默认要校验的
	const formRules = {
	}
	// 验证并提交数据
	const onSubmit = () => {
		formRef.value
			.validate()
			.then(() => {
				submitLoading.value = true
				const formDataParam = cloneDeep(formData.value)
				roleLoginLogoutLogApi
					.roleLoginLogoutLogSubmitForm(formDataParam, formDataParam.id)
					.then(() => {
						onClose()
						emit('successful')
					})
					.finally(() => {
						submitLoading.value = false
					})
			})
			.catch(() => {})
	}
	// 抛出函数
	defineExpose({
		onOpen
	})
</script>
