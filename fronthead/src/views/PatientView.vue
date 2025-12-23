<template>
  <div class="patient-view">
    <el-container>
      <!-- 顶部导航 -->
      <el-header class="header">
        <h2>社区医院门诊管理系统 - 患者服务</h2>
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
              <span>网上预约挂号</span>
            </div>
          </template>

          <el-form :model="appointmentForm" :rules="rules" ref="appointmentFormRef" label-width="120px">
            <el-form-item label="患者姓名" prop="patientName">
              <el-input v-model="appointmentForm.patientName" placeholder="请输入姓名" />
            </el-form-item>

            <el-form-item label="身份证号" prop="idCard">
              <el-input v-model="appointmentForm.idCard" placeholder="请输入18位身份证号" maxlength="18" />
            </el-form-item>

            <el-form-item label="联系电话" prop="phone">
              <el-input v-model="appointmentForm.phone" placeholder="请输入11位手机号" maxlength="11" />
            </el-form-item>

            <el-form-item label="性别" prop="gender">
              <el-radio-group v-model="appointmentForm.gender">
                <el-radio label="男">男</el-radio>
                <el-radio label="女">女</el-radio>
              </el-radio-group>
            </el-form-item>

            <el-form-item label="就诊科室" prop="departmentId">
              <el-select v-model="appointmentForm.departmentId" placeholder="请选择科室" style="width: 100%">
                <el-option v-for="dept in departments" :key="dept.id" :label="dept.name" :value="dept.id" />
              </el-select>
            </el-form-item>

            <el-form-item label="预计到达时间" prop="expectedArrivalTime">
              <el-date-picker
                v-model="appointmentForm.expectedArrivalTime"
                type="datetime"
                placeholder="选择日期时间"
                format="YYYY-MM-DD HH:mm"
                value-format="YYYY-MM-DDTHH:mm:ss"
                style="width: 100%"
              />
            </el-form-item>

            <el-form-item>
              <el-button type="primary" @click="submitAppointment" :loading="loading">提交预约</el-button>
              <el-button @click="resetForm">重置</el-button>
            </el-form-item>
          </el-form>
        </el-card>

        <!-- 预约查询 -->
        <el-card class="box-card" style="margin-top: 20px;">
          <template #header>
            <div class="card-header">
              <span>我的预约查询</span>
            </div>
          </template>

          <el-form :inline="true">
            <el-form-item label="手机号">
              <el-input v-model="searchPhone" placeholder="输入手机号查询" />
            </el-form-item>
            <el-form-item>
              <el-button type="primary" @click="searchMyAppointments">查询</el-button>
            </el-form-item>
          </el-form>

          <el-table :data="myAppointments" style="width: 100%" v-loading="searchLoading">
            <el-table-column prop="departmentName" label="科室" width="120" />
            <el-table-column prop="expectedArrivalTime" label="预约时间" width="180" />
            <el-table-column prop="status" label="状态" width="100">
              <template #default="scope">
                <el-tag :type="getStatusType(scope.row.status)">{{ scope.row.status }}</el-tag>
              </template>
            </el-table-column>
            <el-table-column prop="voucherNo" label="凭证号" width="180" />
          </el-table>
        </el-card>
      </el-main>
    </el-container>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { departmentApi, appointmentApi, patientApi } from '../api/modules'

const loading = ref(false)
const searchLoading = ref(false)
const departments = ref([])
const myAppointments = ref([])
const searchPhone = ref('')

const appointmentForm = reactive({
  patientName: '',
  idCard: '',
  phone: '',
  gender: '男',
  departmentId: null,
  expectedArrivalTime: ''
})

const rules = {
  patientName: [{ required: true, message: '请输入姓名', trigger: 'blur' }],
  idCard: [
    { required: true, message: '请输入身份证号', trigger: 'blur' },
    { pattern: /^[1-9]\d{5}(18|19|20)\d{2}(0[1-9]|1[0-2])(0[1-9]|[12]\d|3[01])\d{3}[\dXx]$/, message: '身份证号格式不正确', trigger: 'blur' }
  ],
  phone: [
    { required: true, message: '请输入手机号', trigger: 'blur' },
    { pattern: /^1[3-9]\d{9}$/, message: '手机号格式不正确', trigger: 'blur' }
  ],
  gender: [{ required: true, message: '请选择性别', trigger: 'change' }],
  departmentId: [{ required: true, message: '请选择科室', trigger: 'change' }],
  expectedArrivalTime: [{ required: true, message: '请选择预约时间', trigger: 'change' }]
}

const appointmentFormRef = ref(null)

// 获取科室列表
const loadDepartments = async () => {
  try {
    const data = await departmentApi.getAll()
    departments.value = data
  } catch (error) {
    console.error('加载科室失败', error)
  }
}

// 提交预约
const submitAppointment = async () => {
  const valid = await appointmentFormRef.value.validate()
  if (!valid) return

  loading.value = true
  try {
    let patientId

    // 先根据身份证号查询患者是否存在
    const existingPatients = await patientApi.search({ idCard: appointmentForm.idCard })

    if (existingPatients && existingPatients.length > 0) {
      // 患者已存在，直接使用
      patientId = existingPatients[0].id
      ElMessage.info('检测到您已注册，将直接创建预约')
    } else {
      // 患者不存在，先创建患者
      const patientData = {
        name: appointmentForm.patientName,
        idCard: appointmentForm.idCard,
        phone: appointmentForm.phone,
        gender: appointmentForm.gender
      }
      const newPatient = await patientApi.add(patientData)
      patientId = newPatient.id
      ElMessage.success('患者注册成功')
    }

    // 创建预约
    const appointmentData = {
      patientId: patientId,
      departmentId: appointmentForm.departmentId,
      expectedArrivalTime: appointmentForm.expectedArrivalTime
    }
    await appointmentApi.create(appointmentData)

    ElMessage.success('预约成功！请保存凭证号')
    resetForm()
  } catch (error) {
    console.error('预约失败', error)
    ElMessage.error(error.response?.data?.msg || error.message || '预约失败，请稍后重试')
  } finally {
    loading.value = false
  }
}

// 查询我的预约
const searchMyAppointments = async () => {
  if (!searchPhone.value) {
    ElMessage.warning('请输入手机号')
    return
  }

  searchLoading.value = true
  try {
    // 后端只返回"待就诊"状态的预约
    const appointments = await appointmentApi.search({
      phone: searchPhone.value,
      status: '待就诊'
    })
    myAppointments.value = appointments.map(a => ({
      ...a,
      departmentName: departments.value.find(d => d.id === a.departmentId)?.name || '未知'
    }))

    if (myAppointments.value.length === 0) {
      ElMessage.info('没有待就诊的预约记录')
    }
  } catch (error) {
    console.error('查询失败', error)
    ElMessage.error('查询失败，请稍后重试')
  } finally {
    searchLoading.value = false
  }
}

const resetForm = () => {
  appointmentFormRef.value?.resetFields()
}

const getStatusType = (status) => {
  const map = {
    '待就诊': 'warning',
    '就诊中': 'primary',
    '已完成': 'success',
    '已取消': 'info'
  }
  return map[status] || ''
}

onMounted(() => {
  loadDepartments()
})
</script>

<style scoped>
.patient-view {
  min-height: 100vh;
  background: #f5f5f5;
}

.header {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 0 30px;
}

.header h2 {
  margin: 0;
  font-size: 24px;
}

.nav-buttons .el-button {
  margin-left: 10px;
}

.el-main {
  max-width: 900px;
  margin: 0 auto;
  padding: 20px;
}

.box-card {
  border-radius: 8px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-weight: bold;
  font-size: 16px;
}
</style>
