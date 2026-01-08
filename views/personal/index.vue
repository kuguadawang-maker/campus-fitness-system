<template>
	<div class="personal-container">
		<div class="background-decoration">
			<div class="decoration-circle circle-1"></div>
			<div class="decoration-circle circle-2"></div>
			<div class="decoration-circle circle-3"></div>
		</div>
		
		<div class="personal-card-wrapper">
			<el-card shadow="hover" class="personal-card">
				<template #header>
					<div class="card-header">
						<div class="header-content">
							<div class="header-icon">
								<el-icon><UserFilled /></el-icon>
							</div>
							<div class="header-text">
								<h2 class="header-title">个人信息</h2>
								<p class="header-subtitle">管理您的个人资料和账户设置</p>
							</div>
						</div>
						<div class="header-actions">
							<el-tag type="success" effect="dark" class="status-tag">
								<el-icon><SuccessFilled /></el-icon>
								已验证
							</el-tag>
						</div>
					</div>
				</template>
				
				<div class="content-wrapper">
					<!-- 头像区域 -->
					<div class="avatar-section">
						<div class="avatar-container">
							<el-upload
								v-model="state.form.avatar"
								ref="uploadFile"
								class="avatar-uploader"
								action="http://localhost:9999/files/upload"
								:show-file-list="false"
								:on-success="handleAvatarSuccessone"
							>
								<div class="avatar-wrapper">
									<div class="avatar-frame">
										<div class="avatar-preview">
											<img v-if="imageUrl" :src="imageUrl" class="avatar-img" />
											<div v-else class="avatar-placeholder">
												<el-icon><CameraFilled /></el-icon>
											</div>
										</div>
										<div class="avatar-overlay">
											<el-icon><Edit /></el-icon>
										</div>
									</div>
								</div>
							</el-upload>
							<div class="avatar-info">
								<h3 class="user-name">{{ state.form.name || '用户昵称' }}</h3>
								<p class="user-role">{{ state.form.role || '用户角色' }}</p>
								<div class="avatar-tips">
									<el-icon><InfoFilled /></el-icon>
									支持 JPG、PNG 格式，大小不超过 2MB
								</div>
							</div>
						</div>
					</div>

					<!-- 表单区域 -->
					<el-form ref="roleDialogFormRef" :model="state.form" size="large" label-width="auto" class="personal-form">
						<div class="form-sections">
							<!-- 账户信息 -->
							<div class="form-section">
								<div class="section-header">
									<div class="section-icon">
										<el-icon><Lock /></el-icon>
									</div>
									<h3 class="section-title">账户信息</h3>
								</div>
								<div class="section-content">
									<el-form-item label="账号名称" class="form-item-custom">
										<el-input 
											v-model="state.form.username" 
											placeholder="请输入账号名称" 
											clearable
											class="custom-input"
										>
											<template #prefix>
												<el-icon><User /></el-icon>
											</template>
										</el-input>
									</el-form-item>
									
									<el-form-item label="登录密码" class="form-item-custom">
										<el-input 
											v-model="state.form.password" 
											placeholder="请输入登录密码" 
											clearable
											type="password"
											show-password
											class="custom-input"
										>
											<template #prefix>
												<el-icon><Key /></el-icon>
											</template>
										</el-input>
									</el-form-item>
									
									<el-form-item label="用户角色" class="form-item-custom">
										<el-input 
											v-model="state.form.role" 
											disabled 
											class="custom-input role-input"
										>
											<template #prefix>
												<el-icon><Star /></el-icon>
											</template>
										</el-input>
									</el-form-item>
								</div>
							</div>

							<!-- 个人信息 -->
							<div class="form-section">
								<div class="section-header">
									<div class="section-icon">
										<el-icon><User /></el-icon>
									</div>
									<h3 class="section-title">个人信息</h3>
								</div>
								<div class="section-content">
									<el-form-item label="真实姓名" class="form-item-custom">
										<el-input 
											v-model="state.form.name" 
											placeholder="请输入真实姓名" 
											clearable
											class="custom-input"
										>
											<template #prefix>
												<el-icon><Edit /></el-icon>
											</template>
										</el-input>
									</el-form-item>
									
									<el-form-item label="性别" class="form-item-custom">
										<el-input 
											v-model="state.form.sex" 
											placeholder="请输入性别" 
											clearable
											class="custom-input"
										>
											<template #prefix>
												<el-icon><Male /></el-icon>
											</template>
										</el-input>
									</el-form-item>
									
									<el-form-item label="手机号码" class="form-item-custom">
										<el-input 
											v-model="state.form.tel" 
											placeholder="请输入手机号码" 
											clearable
											class="custom-input"
										>
											<template #prefix>
												<el-icon><Iphone /></el-icon>
											</template>
										</el-input>
									</el-form-item>
								</div>
							</div>

							<!-- 联系信息 -->
							<div class="form-section">
								<div class="section-header">
									<div class="section-icon">
										<el-icon><Message /></el-icon>
									</div>
									<h3 class="section-title">联系信息</h3>
								</div>
								<div class="section-content">
									<el-form-item label="电子邮箱" class="form-item-custom">
										<el-input 
											v-model="state.form.email" 
											placeholder="请输入电子邮箱" 
											clearable
											class="custom-input"
										>
											<template #prefix>
												<el-icon><Message /></el-icon>
											</template>
										</el-input>
									</el-form-item>
								</div>
							</div>
						</div>
					</el-form>

					<!-- 操作按钮 -->
					<div class="action-buttons">
						<el-button size="large" class="cancel-btn" @click="resetForm">
							<el-icon><Refresh /></el-icon>
							重置更改
						</el-button>
						<el-button type="primary" @click="upData" size="large" class="submit-btn">
							<el-icon><Check /></el-icon>
							保存更改
						</el-button>
					</div>
				</div>
			</el-card>
		</div>
	</div>
</template>

<script setup lang="ts" name="personal">
import { reactive, ref, onMounted } from 'vue';
import type { UploadInstance, UploadProps } from 'element-plus';
import { ElMessage } from 'element-plus';
import request from '/@/utils/request';
import { useUserInfo } from '/@/stores/userInfo';
import { storeToRefs } from 'pinia';
import { 
	UserFilled, CameraFilled, Check, Lock, Star, Edit, Male, 
	Iphone, Message, Key, InfoFilled, SuccessFilled, Refresh, User 
} from '@element-plus/icons-vue';

const imageUrl = ref('');
const uploadFile = ref<UploadInstance>();
const roleDialogFormRef = ref();

// 存储原始数据用于重置
const originalData = ref({} as any);

const handleAvatarSuccessone: UploadProps['onSuccess'] = (response, uploadFile) => {
	imageUrl.value = URL.createObjectURL(uploadFile.raw!);
	state.form.avatar = response.data;
};

// 定义变量内容
const state = reactive({
	form: {} as any,
});
const stores = useUserInfo();
const { userInfos } = storeToRefs(stores);

// 初始化表格数据
const getTableData = () => {
	request.get('/api/user/' + userInfos.value.userName).then((res) => {
		if (res.code == 0) {
			state.form = { ...res.data };
			// 保存原始数据用于重置
			originalData.value = { ...res.data };
			
			if (state.form['role'] == 'admin') {
				state.form['role'] = '管理员';
				originalData.value['role'] = '管理员';
			} else if (state.form['role'] == 'common') {
				state.form['role'] = '普通用户';
				originalData.value['role'] = '普通用户';
			} else if (state.form['role'] == 'others') {
				state.form['role'] = '其他用户';
				originalData.value['role'] = '其他用户';
			}
			imageUrl.value = state.form.avatar;
			originalData.value.avatar = state.form.avatar;
		} else {
			ElMessage({
				type: 'error',
				message: res.msg,
			});
		}
	});
};

// 重置表单数据
const resetForm = () => {
	state.form = { ...originalData.value };
	imageUrl.value = state.form.avatar;
	ElMessage.success('已重置所有更改');
};

const upData = () => {
	// 创建副本用于提交，避免修改原始数据
	const submitData = { ...state.form };
	
	if (submitData['role'] == '管理员') {
		submitData['role'] = 'admin';
	} else if (submitData['role'] == '普通用户') {
		submitData['role'] = 'common';
	} else if (submitData['role'] == '其他用户') {
		submitData['role'] = 'others';
	}
	
	request.post('/api/user/update', submitData).then((res) => {
		if (res.code == 0) {
			ElMessage.success('修改成功！');
			// 更新原始数据
			getTableData();
		} else {
			ElMessage({
				type: 'error',
				message: res.msg,
			});
		}
	});
};

// 页面加载时
onMounted(() => {
	getTableData();
});
</script>

<style scoped lang="scss">
.personal-container {
	min-height: 100vh;
	background: linear-gradient(135deg, #667eea 0%, #764ba2 50%, #f093fb 100%);
	display: flex;
	align-items: center;
	justify-content: center;
	padding: 40px 20px;
	position: relative;
	overflow: hidden;
}

.background-decoration {
	position: absolute;
	width: 100%;
	height: 100%;
	top: 0;
	left: 0;
	pointer-events: none;
}

.decoration-circle {
	position: absolute;
	border-radius: 50%;
	background: rgba(255, 255, 255, 0.1);
	backdrop-filter: blur(10px);
}

.circle-1 {
	width: 200px;
	height: 200px;
	top: 10%;
	left: 5%;
	animation: float 6s ease-in-out infinite;
}

.circle-2 {
	width: 150px;
	height: 150px;
	top: 60%;
	right: 8%;
	animation: float 8s ease-in-out infinite reverse;
}

.circle-3 {
	width: 100px;
	height: 100px;
	bottom: 20%;
	left: 15%;
	animation: float 10s ease-in-out infinite;
}

@keyframes float {
	0%, 100% { transform: translateY(0px) rotate(0deg); }
	50% { transform: translateY(-20px) rotate(180deg); }
}

.personal-card-wrapper {
	width: 100%;
	max-width: 1000px;
	z-index: 1;
}

.personal-card {
	border-radius: 24px;
	border: none;
	backdrop-filter: blur(20px);
	background: rgba(255, 255, 255, 0.95);
	box-shadow: 0 20px 60px rgba(0, 0, 0, 0.1);
	
	:deep(.el-card__header) {
		padding: 0;
		border-bottom: 1px solid rgba(0, 0, 0, 0.05);
		background: transparent;
		border-radius: 24px 24px 0 0;
	}
}

.card-header {
	display: flex;
	align-items: center;
	justify-content: space-between;
	padding: 30px 40px;
	background: linear-gradient(135deg, rgba(102, 126, 234, 0.1) 0%, rgba(118, 75, 162, 0.1) 100%);
	border-radius: 24px 24px 0 0;
}

.header-content {
	display: flex;
	align-items: center;
	gap: 16px;
}

.header-icon {
	width: 60px;
	height: 60px;
	background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
	border-radius: 16px;
	display: flex;
	align-items: center;
	justify-content: center;
	box-shadow: 0 8px 20px rgba(102, 126, 234, 0.3);
	
	.el-icon {
		color: white;
		font-size: 28px;
	}
}

.header-text {
	.header-title {
		color: #2d3748;
		font-size: 28px;
		font-weight: 700;
		margin: 0 0 4px 0;
	}
	
	.header-subtitle {
		color: #718096;
		font-size: 14px;
		margin: 0;
		font-weight: 500;
	}
}

.status-tag {
	border: none;
	border-radius: 20px;
	padding: 8px 16px;
	font-weight: 500;
	
	.el-icon {
		margin-right: 4px;
	}
}

.content-wrapper {
	padding: 40px;
}

.avatar-section {
	margin-bottom: 40px;
}

.avatar-container {
	display: flex;
	align-items: center;
	gap: 30px;
	padding: 30px;
	background: linear-gradient(135deg, rgba(102, 126, 234, 0.05) 0%, rgba(118, 75, 162, 0.05) 100%);
	border-radius: 20px;
	border: 1px solid rgba(102, 126, 234, 0.1);
}

.avatar-uploader {
	cursor: pointer;
	
	.avatar-wrapper {
		position: relative;
		
		.avatar-frame {
			position: relative;
			width: 120px;
			height: 120px;
			border-radius: 50%;
			background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
			padding: 4px;
			box-shadow: 0 8px 25px rgba(102, 126, 234, 0.3);
			transition: all 0.3s ease;
			
			&:hover {
				transform: scale(1.05);
				box-shadow: 0 12px 35px rgba(102, 126, 234, 0.4);
				
				.avatar-overlay {
					opacity: 1;
				}
			}
		}
		
		.avatar-preview {
			width: 100%;
			height: 100%;
			border-radius: 50%;
			overflow: hidden;
			background: #f8f9fa;
			display: flex;
			align-items: center;
			justify-content: center;
			
			.avatar-img {
				width: 100%;
				height: 100%;
				object-fit: cover;
			}
			
			.avatar-placeholder {
				color: #cbd5e0;
				font-size: 40px;
			}
		}
		
		.avatar-overlay {
			position: absolute;
			top: 0;
			left: 0;
			width: 100%;
			height: 100%;
			background: rgba(102, 126, 234, 0.8);
			border-radius: 50%;
			display: flex;
			align-items: center;
			justify-content: center;
			color: white;
			opacity: 0;
			transition: all 0.3s ease;
			
			.el-icon {
				font-size: 24px;
			}
		}
	}
}

.avatar-info {
	flex: 1;
	
	.user-name {
		color: #2d3748;
		font-size: 24px;
		font-weight: 700;
		margin: 0 0 8px 0;
	}
	
	.user-role {
		color: #667eea;
		font-size: 16px;
		font-weight: 600;
		margin: 0 0 12px 0;
	}
	
	.avatar-tips {
		display: flex;
		align-items: center;
		gap: 8px;
		color: #718096;
		font-size: 13px;
		
		.el-icon {
			color: #667eea;
		}
	}
}

.form-sections {
	display: grid;
	gap: 30px;
	margin-bottom: 40px;
}

.form-section {
	background: white;
	border-radius: 16px;
	border: 1px solid #e2e8f0;
	overflow: hidden;
	box-shadow: 0 4px 12px rgba(0, 0, 0, 0.05);
}

.section-header {
	display: flex;
	align-items: center;
	gap: 12px;
	padding: 20px 24px;
	background: linear-gradient(135deg, rgba(102, 126, 234, 0.05) 0%, rgba(118, 75, 162, 0.05) 100%);
	border-bottom: 1px solid #e2e8f0;
}

.section-icon {
	width: 40px;
	height: 40px;
	background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
	border-radius: 10px;
	display: flex;
	align-items: center;
	justify-content: center;
	
	.el-icon {
		color: white;
		font-size: 20px;
	}
}

.section-title {
	color: #2d3748;
	font-size: 18px;
	font-weight: 600;
	margin: 0;
}

.section-content {
	padding: 24px;
}

:deep(.form-item-custom) {
	margin-bottom: 24px;
	
	.el-form-item__label {
		font-weight: 600;
		color: #4a5568;
		margin-bottom: 8px;
		font-size: 14px;
	}
	
	&:last-child {
		margin-bottom: 0;
	}
}

.custom-input {
	:deep(.el-input__wrapper) {
		border-radius: 12px;
		border: 1px solid #e2e8f0;
		background: #f8f9fa;
		transition: all 0.3s ease;
		box-shadow: none;
		padding: 12px 16px;
		
		&:hover {
			border-color: #cbd5e0;
			background: white;
		}
		
		&.is-focus {
			border-color: #667eea;
			box-shadow: 0 0 0 3px rgba(102, 126, 234, 0.1);
			background: white;
		}
	}
	
	:deep(.el-input__prefix) {
		color: #667eea;
		margin-right: 8px;
	}
}

.role-input {
	:deep(.el-input__wrapper) {
		background: rgba(102, 126, 234, 0.05);
		border-color: rgba(102, 126, 234, 0.2);
	}
}

.action-buttons {
	display: flex;
	justify-content: center;
	gap: 16px;
	margin-top: 40px;
	padding-top: 30px;
	border-top: 1px solid #e2e8f0;
}

.cancel-btn {
	border-radius: 12px;
	padding: 14px 32px;
	font-weight: 600;
	border: 1px solid #e2e8f0;
	color: #718096;
	transition: all 0.3s ease;
	
	&:hover {
		border-color: #667eea;
		color: #667eea;
		transform: translateY(-2px);
		box-shadow: 0 4px 12px rgba(102, 126, 234, 0.2);
	}
	
	.el-icon {
		margin-right: 6px;
	}
}

.submit-btn {
	background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
	border: none;
	border-radius: 12px;
	padding: 14px 32px;
	font-weight: 600;
	transition: all 0.3s ease;
	box-shadow: 0 4px 15px rgba(102, 126, 234, 0.3);
	
	&:hover {
		transform: translateY(-2px);
		box-shadow: 0 8px 25px rgba(102, 126, 234, 0.4);
	}
	
	.el-icon {
		margin-right: 6px;
	}
}

@media (max-width: 768px) {
	.personal-card-wrapper {
		width: 95%;
	}
	
	.content-wrapper {
		padding: 20px;
	}
	
	.card-header {
		padding: 20px;
		flex-direction: column;
		gap: 16px;
		text-align: center;
	}
	
	.avatar-container {
		flex-direction: column;
		text-align: center;
		gap: 20px;
	}
	
	.action-buttons {
		flex-direction: column;
	}
	
	.cancel-btn,
	.submit-btn {
		width: 100%;
	}
}
</style>