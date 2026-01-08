<template>
  <div style="padding: 20px;">
    <el-card shadow="never">
      <div style="display: flex; gap: 10px;">
        <el-button type="success" @click="handleAdd">新增菜单</el-button>
        <el-button type="info" @click="loadData">刷新列表</el-button>
      </div>
    </el-card>

    <el-card shadow="never" style="margin-top: 20px;">
      <el-table :data="tableData" border stripe row-key="id" default-expand-all>
        <el-table-column prop="name" label="菜单名称" width="180" />
        <el-table-column prop="path" label="路由路径" width="180" />
        <el-table-column prop="icon" label="图标" width="180" align="center">
          <template #default="scope">
            <i :class="scope.row.icon" style="font-size: 18px;"></i>
            {{ scope.row.icon }}
          </template>
        </el-table-column>
        <el-table-column prop="description" label="描述" />
        <el-table-column label="操作" width="180" align="center">
          <template #default="scope">
            <el-button size="small" type="primary" @click="handleEdit(scope.row)">编辑</el-button>
            <el-button size="small" type="danger" @click="handleDelete(scope.row.id)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <el-dialog v-model="dialogVisible" :title="form.id ? '编辑菜单' : '新增菜单'" width="400px">
      <el-form :model="form" label-width="80px">
        <el-form-item label="名称">
          <el-input v-model="form.name" placeholder="例如：数据统计" />
        </el-form-item>
        <el-form-item label="路径">
          <el-input v-model="form.path" placeholder="例如：/stats" />
        </el-form-item>
        <el-form-item label="图标">
          <el-input v-model="form.icon" placeholder="例如：el-icon-data-line" />
        </el-form-item>
        <el-form-item label="描述">
          <el-input v-model="form.description" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="submitSave">保存</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import request from '../../utils/request'

const tableData = ref([])
const dialogVisible = ref(false)
const form = reactive({
  id: null,
  name: '',
  path: '',
  icon: '',
  description: ''
})

// 1. 加载列表
const loadData = () => {
  // ✅ 修复点1: 加上 /api 前缀
  request.get('/api/menu/list').then(res => {
    // ✅ 修复点2: 兼容 code 200 和 0
    if(res.code === '200' || res.code === 200 || res.code === '0' || res.code === 0) {
      tableData.value = res.data
    } else {
      ElMessage.error(res.msg || '获取菜单失败')
    }
  })
}

// 2. 新增按钮
const handleAdd = () => {
  form.id = null
  form.name = ''
  form.path = ''
  form.icon = ''
  form.description = ''
  dialogVisible.value = true
}

// 3. 编辑按钮
const handleEdit = (row: any) => {
  Object.assign(form, row)
  dialogVisible.value = true
}

// 4. 保存提交
const submitSave = () => {
  // ✅ 修复点3: 加上 /api 前缀
  request.post('/api/menu/save', form).then(res => {
    if(res.code === '200' || res.code === 200 || res.code === '0' || res.code === 0) {
      ElMessage.success('保存成功')
      dialogVisible.value = false
      loadData()
    } else {
      ElMessage.error(res.msg || '保存失败')
    }
  })
}

// 5. 删除
const handleDelete = (id: number) => {
  ElMessageBox.confirm('确定删除吗？', '提示', { type: 'warning' }).then(() => {
    // ✅ 修复点4: 加上 /api 前缀
    request.delete('/api/menu/' + id).then(res => {
      if(res.code === '200' || res.code === 200 || res.code === '0' || res.code === 0) {
        ElMessage.success('删除成功')
        loadData()
      }
    })
  })
}

onMounted(() => {
  loadData()
})
</script>