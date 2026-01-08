<template>
  <div style="padding: 20px;">
    <el-card shadow="never">
      <div style="display: flex; gap: 10px;">
        <el-input v-model="searchName" placeholder="输入学生姓名查询" style="width: 200px;" />
        <el-button type="primary" @click="loadData">查询</el-button>
        <el-button type="success" @click="handleAdd">录入新成绩</el-button>
      </div>
    </el-card>

    <el-card shadow="never" style="margin-top: 20px;">
      <el-table :data="tableData" border stripe>
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="studentName" label="学生姓名" />
        <el-table-column prop="projectName" label="体测项目" />
        <el-table-column prop="score" label="成绩" />
        <el-table-column prop="result" label="评价">
          <template #default="scope">
            <el-tag :type="scope.row.result === '优秀' ? 'success' : 'warning'">{{ scope.row.result }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="测试时间" width="180" />
        <el-table-column label="操作" width="120">
          <template #default="scope">
            <el-button size="small" type="danger" @click="handleDelete(scope.row.id)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <el-dialog v-model="dialogVisible" title="录入成绩" width="400px">
      <el-form :model="form" label-width="80px">
        <el-form-item label="学生姓名">
          <el-input v-model="form.studentName" />
        </el-form-item>
        <el-form-item label="项目名称">
          <el-select v-model="form.projectName" placeholder="请选择">
            <el-option label="50米跑" value="50米跑" />
            <el-option label="立定跳远" value="立定跳远" />
            <el-option label="引体向上" value="引体向上" />
          </el-select>
        </el-form-item>
        <el-form-item label="成绩">
          <el-input v-model="form.score" placeholder="例如：8.5s" />
        </el-form-item>
        <el-form-item label="评价">
           <el-radio-group v-model="form.result">
             <el-radio label="优秀">优秀</el-radio>
             <el-radio label="及格">及格</el-radio>
             <el-radio label="不及格">不及格</el-radio>
           </el-radio-group>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="submitSave">提交</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import request from '../../utils/request'

const tableData = ref([])
const searchName = ref('')
const dialogVisible = ref(false)
const form = reactive({ studentName: '', projectName: '', score: '', result: '及格' })

const loadData = () => {
  request.get('/api/record/list', { params: { name: searchName.value } }).then(res => {
    if(res.code === '200' || res.code === 200 || res.code === 0) {
      tableData.value = res.data
    }
  })
}

const handleAdd = () => {
  form.studentName = ''
  form.score = ''
  dialogVisible.value = true
}

const submitSave = () => {
  request.post('/api/record/save', form).then(res => {
    if(res.code === '200' || res.code === 200 || res.code === 0) {
      ElMessage.success('录入成功')
      dialogVisible.value = false
      loadData()
    }
  })
}

const handleDelete = (id: number) => {
  request.delete('/api/record/' + id).then(res => {
    if(res.code === '200' || res.code === 200 || res.code === 0) {
      ElMessage.success('删除成功')
      loadData()
    }
  })
}

onMounted(() => loadData())
</script>