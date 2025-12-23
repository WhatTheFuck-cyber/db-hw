<template>
  <div class="doctor-view">
    <el-container>
      <!-- 顶部导航 -->
      <el-header class="header">
        <h2>社区医院门诊管理系统 - 医生工作台</h2>
        <div class="nav-buttons">
          <el-button :type="$route.path === '/patient' ? 'primary' : ''" @click="$router.push('/patient')">患者服务</el-button>
          <el-button :type="$route.path === '/reception' ? 'primary' : ''" @click="$router.push('/reception')">前台服务</el-button>
          <el-button :type="$route.path === '/doctor' ? 'primary' : ''" @click="$router.push('/doctor')">医生工作台</el-button>
          <el-button :type="$route.path === '/admin' ? 'primary' : ''" @click="$router.push('/admin')">管理后台</el-button>
        </div>
      </el-header>

      <el-main>
        <el-card class="box-card">
          <template #header>
            <div class="card-header">
              <span>医生接诊</span>
            </div>
          </template>

          <!-- 选择医生 -->
          <el-form :inline="true" style="margin-bottom: 20px">
            <el-form-item label="当前医生">
              <el-select v-model="selectedDoctorId" placeholder="选择医生" style="width: 200px" @change="loadActivePatients">
                <el-option v-for="doc in doctors" :key="doc.id" :label="doc.name" :value="doc.id" />
              </el-select>
            </el-form-item>
            <el-form-item>
              <el-button type="primary" @click="loadActivePatients" :loading="loading">刷新就诊列表</el-button>
            </el-form-item>
          </el-form>

          <!-- 就诊中患者列表 -->
          <el-table :data="activePatients" style="width: 100%" @row-click="selectPatient" :row-style="{ cursor: 'pointer' }" :highlight-current-row="true" empty-text="暂无就诊中的患者">
            <el-table-column prop="treatment_id" label="就诊ID" width="80" />
            <el-table-column prop="patient_name" label="患者姓名" width="100" />
            <el-table-column prop="patient_phone" label="联系电话" width="120" />
            <el-table-column prop="department_name" label="科室" width="100" />
            <el-table-column prop="treatment_time" label="就诊时间" width="160" :formatter="formatTime" />
            <el-table-column prop="status" label="状态" width="90" align="center">
              <template #default="scope">
                <el-tag :type="getStatusType(scope.row.status)">{{ scope.row.status }}</el-tag>
              </template>
            </el-table-column>
          </el-table>
        </el-card>

        <!-- 就诊详情 -->
        <el-card class="box-card" style="margin-top: 20px" v-if="selectedPatient">
          <template #header>
            <div class="card-header">
              <span>开具就诊单 - 就诊ID: {{ selectedPatient.treatment_id }}</span>
            </div>
          </template>

          <!-- 患者信息 -->
          <el-descriptions :column="4" border style="margin-bottom: 20px">
            <el-descriptions-item label="就诊ID">{{ selectedPatient.treatment_id }}</el-descriptions-item>
            <el-descriptions-item label="患者姓名">{{ selectedPatient.patient_name }}</el-descriptions-item>
            <el-descriptions-item label="联系电话">{{ selectedPatient.patient_phone }}</el-descriptions-item>
            <el-descriptions-item label="就诊时间">{{ formatFullTime(selectedPatient) }}</el-descriptions-item>
          </el-descriptions>

          <!-- 诊断结果 -->
          <el-divider content-position="left">诊断结果</el-divider>
          <el-form style="margin-bottom: 20px">
            <el-form-item label="诊断结果">
              <el-input v-model="diagnosisForm" type="textarea" :rows="3" placeholder="请输入诊断结果" style="width: 100%" />
            </el-form-item>
          </el-form>

          <!-- 检查单管理 -->
          <el-divider content-position="left">检查单</el-divider>
          <el-form :inline="true" style="margin-bottom: 10px">
            <el-form-item label="检查项目">
              <el-input v-model="examFormItem.itemName" placeholder="如：血常规" style="width: 150px" />
            </el-form-item>
            <el-form-item label="说明">
              <el-input v-model="examFormItem.description" placeholder="检查说明" style="width: 200px" />
            </el-form-item>
            <el-form-item>
              <el-button type="primary" @click="addExamination">添加</el-button>
            </el-form-item>
          </el-form>
          <el-table :data="examinations" style="width: 100%; margin-bottom: 20px">
            <el-table-column prop="itemName" label="检查项目" width="150" />
            <el-table-column prop="description" label="说明" />
            <el-table-column label="操作" width="80" align="center">
              <template #default="scope">
                <el-button type="danger" size="small" @click="removeExamination(scope.$index)">删除</el-button>
              </template>
            </el-table-column>
          </el-table>

          <!-- 处方管理 -->
          <el-divider content-position="left">处方</el-divider>
          <el-form :inline="true" style="margin-bottom: 10px">
            <el-form-item label="药品名称">
              <el-input v-model="prescFormItem.drugName" placeholder="如：阿莫西林" style="width: 150px" />
            </el-form-item>
            <el-form-item label="剂量">
              <el-input v-model="prescFormItem.dosage" placeholder="0.5g/次" style="width: 100px" />
            </el-form-item>
            <el-form-item label="用法">
              <el-input v-model="prescFormItem.frequency" placeholder="每日3次" style="width: 100px" />
            </el-form-item>
            <el-form-item>
              <el-button type="primary" @click="addPrescription">添加</el-button>
            </el-form-item>
          </el-form>
          <el-table :data="prescriptions" style="width: 100%; margin-bottom: 20px">
            <el-table-column prop="drugName" label="药品名称" width="150" />
            <el-table-column prop="dosage" label="剂量" width="100" />
            <el-table-column prop="frequency" label="用法" width="100" />
            <el-table-column label="操作" width="80" align="center">
              <template #default="scope">
                <el-button type="danger" size="small" @click="removePrescription(scope.$index)">删除</el-button>
              </template>
            </el-table-column>
          </el-table>

          <!-- 操作按钮 -->
          <div style="text-align: center; margin-top: 20px">
            <el-button type="success" @click="completeTreatment" :loading="saving" size="large">完成就诊（开具就诊单）</el-button>
            <el-button @click="resetForm" size="large">重置</el-button>
          </div>
        </el-card>

        <!-- 完成提示 -->
        <el-card class="box-card success-card" v-if="completedTreatmentId" style="margin-top: 20px">
          <template #header>
            <div class="card-header">
              <span>就诊完成</span>
            </div>
          </template>
          <el-result icon="success" title="就诊已完成" :sub-title="`请患者携带就诊单【ID: ${completedTreatmentId}】前往前台缴费`">
            <template #extra>
              <el-button type="primary" @click="completedTreatmentId = null">关闭</el-button>
            </template>
          </el-result>
        </el-card>
      </el-main>
    </el-container>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { employeeApi, treatmentApi, examinationApi, prescriptionApi } from '../api/modules'

const loading = ref(false)
const saving = ref(false)
const selectedDoctorId = ref(null)
const doctors = ref([])
const activePatients = ref([])
const selectedPatient = ref(null)
const diagnosisForm = ref('')
const completedTreatmentId = ref(null)

const examFormItem = reactive({
  itemName: '',
  description: ''
})

const prescFormItem = reactive({
  drugName: '',
  dosage: '',
  frequency: ''
})

const examinations = ref([])
const prescriptions = ref([])

// 加载医生列表
const loadDoctors = async () => {
  try {
    const data = await employeeApi.getAll()
    doctors.value = data.filter(e => e.position === '医生')
    if (doctors.value.length > 0) {
      selectedDoctorId.value = doctors.value[0].id
      loadActivePatients()
    }
  } catch (error) {
    console.error('加载医生列表失败', error)
  }
}

// 加载就诊中的患者
const loadActivePatients = async () => {
  if (!selectedDoctorId.value) return

  loading.value = true
  try {
    const data = await treatmentApi.getActiveByDoctor(selectedDoctorId.value)
    activePatients.value = data
    if (data.length === 0) {
      ElMessage.info('当前没有就诊中的患者')
    }
  } catch (error) {
    console.error('加载患者列表失败', error)
    ElMessage.error('加载患者列表失败')
  } finally {
    loading.value = false
  }
}

// 选择患者
const selectPatient = async (row) => {
  selectedPatient.value = row
  diagnosisForm.value = row.diagnosis || ''

  // 加载该就诊的检查单和处方
  try {
    const [examData, prescData] = await Promise.all([
      examinationApi.getByTreatmentId(row.treatment_id),
      prescriptionApi.getByTreatmentId(row.treatment_id)
    ])
    examinations.value = examData
    prescriptions.value = prescData
  } catch (error) {
    console.error('加载检查单和处方失败', error)
  }
}

// 添加检查单
const addExamination = () => {
  if (!examFormItem.itemName) {
    ElMessage.warning('请输入检查项目名称')
    return
  }

  examinations.value.push({
    treatmentId: selectedPatient.value.treatment_id,
    itemName: examFormItem.itemName,
    description: examFormItem.description
  })

  examFormItem.itemName = ''
  examFormItem.description = ''
}

// 删除检查单
const removeExamination = (index) => {
  examinations.value.splice(index, 1)
}

// 添加处方
const addPrescription = () => {
  if (!prescFormItem.drugName) {
    ElMessage.warning('请输入药品名称')
    return
  }

  prescriptions.value.push({
    treatmentId: selectedPatient.value.treatment_id,
    drugName: prescFormItem.drugName,
    dosage: prescFormItem.dosage,
    frequency: prescFormItem.frequency
  })

  prescFormItem.drugName = ''
  prescFormItem.dosage = ''
  prescFormItem.frequency = ''
}

// 删除处方
const removePrescription = (index) => {
  prescriptions.value.splice(index, 1)
}

// 完成就诊
const completeTreatment = async () => {
  if (!selectedPatient.value) {
    ElMessage.warning('请先选择患者')
    return
  }

  try {
    await ElMessageBox.confirm('确认完成就诊？开具就诊单后患者将前往缴费', '提示')

    saving.value = true

    const appointmentId = selectedPatient.value.treatment_id // 实际是appointmentId

    // 保存检查单
    for (const exam of examinations.value) {
      if (!exam.id) {
        await examinationApi.create({ ...exam, treatmentId: appointmentId })
      }
    }

    // 保存处方
    for (const presc of prescriptions.value) {
      if (!presc.id) {
        await prescriptionApi.create({ ...presc, treatmentId: appointmentId })
      }
    }

    // 从预约完成就诊（创建treatment记录，更新appointment状态）
    const result = await treatmentApi.completeAppointment(
      selectedDoctorId.value,
      appointmentId,
      diagnosisForm.value
    )

    // 显示成功信息
    completedTreatmentId.value = result.treatmentId
    ElMessage.success('就诊单已开具！')

    // 刷新列表并重置
    loadActivePatients()
    resetForm()
  } catch (error) {
    if (error !== 'cancel') {
      console.error('完成就诊失败', error)
      ElMessage.error(error.response?.data?.msg || error.message || '操作失败，请稍后重试')
    }
  } finally {
    saving.value = false
  }
}

// 重置表单
const resetForm = () => {
  selectedPatient.value = null
  diagnosisForm.value = ''
  examFormItem.itemName = ''
  examFormItem.description = ''
  prescFormItem.drugName = ''
  prescFormItem.dosage = ''
  prescFormItem.frequency = ''
  examinations.value = []
  prescriptions.value = []
}

// 格式化时间（表格用）
const formatTime = (row) => {
  if (!row.treatment_time) return ''
  const date = new Date(row.treatment_time)
  return `${date.getMonth() + 1}/${date.getDate()} ${String(date.getHours()).padStart(2, '0')}:${String(date.getMinutes()).padStart(2, '0')}`
}

// 格式化完整时间
const formatFullTime = (row) => {
  if (!row.treatment_time) return ''
  return new Date(row.treatment_time).toLocaleString('zh-CN')
}

// 获取状态标签类型
const getStatusType = (status) => {
  const map = {
    '待就诊': 'info',
    '就诊中': 'warning',
    '待缴费': 'primary',
    '已完成': 'success'
  }
  return map[status] || 'info'
}

onMounted(() => {
  loadDoctors()
})
</script>

<style scoped>
.doctor-view {
  min-height: 100vh;
  background: linear-gradient(135deg, #f5f7fa 0%, #e8eef5 100%);
}

.header {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 0 40px;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
}

.header h2 {
  margin: 0;
  font-size: 22px;
  font-weight: 600;
}

.nav-buttons .el-button {
  margin-left: 10px;
  border-radius: 6px;
}

.el-main {
  max-width: 1200px;
  margin: 0 auto;
  padding: 24px;
}

.box-card {
  border-radius: 12px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.08);
  border: none;
}

.box-card :deep(.el-card__header) {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  padding: 16px 20px;
}

.box-card :deep(.el-card__body) {
  padding: 20px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-weight: 600;
  font-size: 15px;
  color: white;
}

.success-card :deep(.el-card__header) {
  background: linear-gradient(135deg, #56ab2f 0%, #a8e063 100%);
}

.el-table {
  border-radius: 8px;
}

.el-table :deep(.el-table__row) {
  cursor: pointer;
}

.el-table :deep(.el-table__row:hover) {
  background-color: #e8f0fe !important;
}

.el-table :deep(.el-table__row.current-row) {
  background-color: #d0e1fd !important;
}

.el-divider {
  margin: 16px 0;
}

.el-divider :deep(.el-divider__text) {
  color: #667eea;
  font-weight: 600;
}

.el-button {
  border-radius: 6px;
}

.el-button--success {
  background: linear-gradient(135deg, #56ab2f 0%, #a8e063 100%);
  border: none;
}
</style>
