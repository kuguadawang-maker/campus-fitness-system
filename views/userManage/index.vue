<template>
  <div class="user-container">
    <el-card shadow="never" class="search-card">
      <el-form :inline="true" :model="searchForm">
        <el-form-item label="关键词">
          <el-input v-model="searchForm.username" placeholder="搜账号/姓名/邮箱" clearable />
        </el-form-item>
        <el-form-item label="角色">
          <el-select v-model="searchForm.role" placeholder="全部角色" clearable>
            <el-option label="管理员" value="admin" />
            <el-option label="教师" value="teacher" />
            <el-option label="学生" value="student" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="loadData">查询</el-button>
          <el-button type="success" @click="handleAdd">新增用户</el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <el-card shadow="never" style="margin-top: 20px;">
      <el-table :data="tableData" border stripe v-loading="loading">
        <el-table-column type="index" label="序号" width="60" align="center"/>
        <el-table-column prop="username" label="账号" align="center" />
        <el-table-column prop="nickname" label="姓名" align="center" />
        <el-table-column prop="gender" label="性别" width="80" align="center">
          <template #default="scope">
            <el-tag v-if="scope.row.gender === 1">男</el-tag>
            <el-tag v-else-if="scope.row.gender === 2" type="danger">女</el-tag>
            <el-tag v-else type="info">未知</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="phone" label="手机号码" width="150" align="center" />
        <el-table-column prop="email" label="邮箱" width="180" align="center" />
        <el-table-column prop="role" label="角色" width="100" align="center">
          <template #default="scope">
            <el-tag type="warning" v-if="scope.row.role === 'admin'">管理员</el-tag>
            <el-tag type="success" v-else-if="scope.row.role === 'teacher'">教师</el-tag>
            <el-tag v-else>学生</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="创建时间" width="180" align="center" />
      </el-table>
    </el-card>

    <el-dialog v-model="dialogVisible" title="添加新用户" width="500px">
      <el-form :model="form" ref="formRef" :rules="rules" label-width="80px">
        <el-form-item label="账号" prop="username">
          <el-input v-model="form.username" placeholder="请输入登录账号" />
        </el-form-item>
        <el-form-item label="姓名" prop="nickname">
          <el-input v-model="form.nickname" placeholder="请输入真实姓名" />
        </el-form-item>
        <el-form-item label="性别" prop="gender">
          <el-radio-group v-model="form.gender">
            <el-radio :label="1">男</el-radio>
            <el-radio :label="2">女</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="手机号" prop="phone">
          <el-input v-model="form.phone" maxlength="11" />
        </el-form-item>
        <el-form-item label="邮箱" prop="email">
          <el-input v-model="form.email" />
        </el-form-item>
        <el-form-item label="角色" prop="role">
          <el-select v-model="form.role" style="width: 100%">
            <el-option label="学生" value="student" />
            <el-option label="教师" value="teacher" />
            <el-option label="管理员" value="admin" />
          </el-select>
        </el-form-item>
        <div style="text-align: right; color: #999; font-size: 12px;">* 默认密码为 123456</div>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="submitSave">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import request from '../../utils/request' // 确保这个路径是对的

// 变量定义
const loading = ref(false)
const tableData = ref([])
const dialogVisible = ref(false)
const formRef = ref()

// 搜索条件
const searchForm = reactive({
  username: '',
  role: ''
})

// 新增表单
const form = reactive({
  username: '',
  nickname: '',
  gender: 1,
  phone: '',
  email: '',
  role: 'student'
})

// 表单验证规则 (符合需求文档要求的校验)
const rules = {
  username: [{ required: true, message: '请输入账号', trigger: 'blur' }],
  nickname: [{ required: true, message: '请输入姓名', trigger: 'blur' }],
  phone: [
    { required: true, message: '请输入手机号', trigger: 'blur' },
    { pattern: /^1[3-9]\d{9}$/, message: '请输入账号', trigger: 'blur' }],
  nickname: [{ required: true, message: '请输入姓名', trigger: 'blur' }],
  phone: [
    { required: true, message: '请输入手机号', trigger: 'blur' },
    { pattern: /^1[3-9]\d{9}$/, message: '手机号格式不正确', trigger: 'blur' }
  ],
  email: [
    { type: 'email', message: '邮箱格式不正确', trigger: 'blur' }
  ]
}

// 1. 加载数据
const loadData = () => {
  loading.value = true
  // 这里对应后端的 /user/list 接口
  request.get('/api/user/list', { params: searchForm }).then(res => {
    loading.value = false
    if (res.code === '200' || res.code === 200||res.code==='0'||res.code===0) {
      tableData.value = res.data
    } else {
      ElMessage.error(res.msg || '获取失败')
    }
  })
}

// 2. 点击新增
const handleAdd = () => {
  // 重置表单
  form.username = ''
  form.nickname = ''
  form.phone = ''
  form.email = ''
  form.role = 'student'
  dialogVisible.value = true
}

// 3. 提交保存
const submitSave = () => {
  formRef.value.validate((valid: boolean) => {
    if (valid) {
      request.post('/user/add', form).then(res => {
        if (res.code === '200' || res.code === 200) {
          ElMessage.success('添加成功')
          dialogVisible.value = false
          loadData() // 刷新列表
        } else {
          ElMessage.error(res.msg || '添加失败')
        }
      })
    }
  })
}

onMounted(() => {
  loadData()
})
</script>

<style scoped>
.user-container {
  padding: 20px;
}
</style>