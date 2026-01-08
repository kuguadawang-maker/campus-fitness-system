<template>
  <div class="home-container">
    <el-row :gutter="20" style="margin-bottom: 20px;">
      <el-col :span="6">
        <el-card shadow="hover" class="data-card">
          <div class="card-title">今日监测人数</div>
          <div class="card-num">128</div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card shadow="hover" class="data-card">
          <div class="card-title">异常检出率</div>
          <div class="card-num" style="color: #ff4d4f">5.2%</div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card shadow="hover" class="data-card">
          <div class="card-title">本月累计</div>
          <div class="card-num">3,450</div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card shadow="hover" class="data-card">
          <div class="card-title">系统运行天数</div>
          <div class="card-num">12</div>
        </el-card>
      </el-col>
    </el-row>

	  <el-row :gutter="20" style="margin-bottom: 20px;">
      <el-col :span="16">
        <el-card shadow="never" title="近10日体测趋势">
          <div id="lineChart" style="height: 300px;"></div>
        </el-card>
      </el-col>
      <el-col :span="8">
        <el-card shadow="never" title="体测项目分布">
          <div id="pieChart" style="height: 300px;"></div>
        </el-card>
      </el-col>
    </el-row>

    <el-card shadow="never" title="实时监测记录 (最近10条)">
      <el-table :data="realTimeList" style="width: 100%" size="small">
        <el-table-column prop="time" label="检测时间" width="180" />
        <el-table-column prop="user" label="操作用户" width="120" />
        <el-table-column prop="type" label="检测项目" />
        <el-table-column prop="result" label="检测结果">
          <template #default="scope">
            <el-tag :type="scope.row.status === '正常' ? 'success' : 'danger'">
              {{ scope.row.result }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="score" label="AI置信度" />
      </el-table>
    </el-card>
  </div>
</template>

<script setup lang="ts">
import { onMounted, ref } from 'vue'
import * as echarts from 'echarts' // 如果报错找不到echarts，请告诉我，我给你换简单写法

// 模拟实时数据
const realTimeList = ref([
  { time: '2026-01-06 14:20:01', user: '张三', type: '引体向上', result: '完成 12 个', status: '正常', score: '98%' },
  { time: '2026-01-06 14:18:22', user: '李四', type: '深蹲', result: '姿势不标准', status: '异常', score: '85%' },
  { time: '2026-01-06 14:15:10', user: '王五', type: '50米跑', result: '7.2秒', status: '正常', score: '99%' },
  { time: '2026-01-06 14:12:05', user: '赵六', type: '立定跳远', result: '2.3米', status: '正常', score: '95%' },
])

// 初始化图表
const initCharts = () => {
  // 1. 折线图 (近10日趋势)
  const lineChart = echarts.init(document.getElementById('lineChart'))
  lineChart.setOption({
    tooltip: { trigger: 'axis' },
    xAxis: { type: 'category', data: ['12-28', '12-29', '12-30', '12-31', '01-01', '01-02', '01-03', '01-04', '01-05', '01-06'] },
    yAxis: { type: 'value' },
    series: [{
      data: [120, 132, 101, 134, 90, 230, 210, 180, 200, 128],
      type: 'line',
      smooth: true,
      itemStyle: { color: '#409EFF' }
    }]
  })
    // 2. 饼图 (项目分布)
  const pieChart = echarts.init(document.getElementById('pieChart'))
  pieChart.setOption({
    tooltip: { trigger: 'item' },
    series: [{
      type: 'pie',
      radius: '60%',
      data: [
        { value: 1048, name: '引体向上' },
        { value: 735, name: '深蹲' },
        { value: 580, name: '立定跳远' },
        { value: 484, name: '50米跑' },
        { value: 300, name: '仰卧起坐' }
      ]
    }]
  })
}

onMounted(() => {
  // 稍微延迟一下等待DOM加载
  setTimeout(() => {
    initCharts()
  }, 100)
})
</script>

<style scoped>
.home-container {
  padding: 20px;
  background: #f0f2f5;
  min-height: 100vh;
}
.data-card {
  text-align: center;
  margin-bottom: 10px;
}
.card-title {
  color: #999;
  font-size: 14px;
}
.card-num {
  font-size: 24px;
  font-weight: bold;
  margin-top: 10px;
  color: #333;
}
</style>