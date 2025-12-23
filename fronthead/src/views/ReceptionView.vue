<template>
  <div class="reception-view">
    <el-container>
      <el-header class="header">
        <h2>社区医院门诊管理系统 - 前台服务</h2>
        <div class="nav-buttons">
          <el-button :type="$route.path === '/patient' ? 'primary' : ''" @click="$router.push('/patient')">患者服务</el-button>
          <el-button :type="$route.path === '/reception' ? 'primary' : ''" @click="$router.push('/reception')">前台服务</el-button>
          <el-button :type="$route.path === '/doctor' ? 'primary' : ''" @click="$router.push('/doctor')">医生工作台</el-button>
          <el-button :type="$route.path === '/admin' ? 'primary' : ''" @click="$router.push('/admin')">管理后台</el-button>
        </div>
      </el-header>

      <el-main>
        <el-tabs v-model="activeTab" type="border-card">
          <!-- 患者登记 -->
          <el-tab-pane label="患者登记" name="register">
            <el-card>
              <el-form :model="patientForm" :rules="patientRules" ref="patientFormRef" label-width="120px">
                <el-form-item label="患者姓名" prop="name">
                  <el-input v-model="patientForm.name" />
                </el-form-item>
                <el-form-item label="性别" prop="gender">
                  <el-radio-group v-model="patientForm.gender">
                    <el-radio label="男">男</el-radio>
                    <el-radio label="女">女</el-radio>
                  </el-radio-group>
                </el-form-item>
                <el-form-item label="身份证号" prop="idCard">
                  <el-input v-model="patientForm.idCard" />
                </el-form-item>
                <el-form-item label="联系电话" prop="phone">
                  <el-input v-model="patientForm.phone" />
                </el-form-item>
                <el-form-item label="就诊科室" prop="departmentId">
                  <el-select v-model="patientForm.departmentId" placeholder="请选择科室" style="width: 100%">
                    <el-option v-for="dept in departments" :key="dept.id" :label="dept.name" :value="dept.id" />
                  </el-select>
                </el-form-item>
                <el-form-item label="诊室号" prop="clinicRoomNo">
                  <el-input v-model="patientForm.clinicRoomNo" placeholder="如：内科1号" />
                </el-form-item>
                <el-form-item>
                  <el-button type="primary" @click="handleRegister" :loading="loading">登记就诊</el-button>
                  <el-button @click="resetPatientForm">重置</el-button>
                </el-form-item>
              </el-form>
            </el-card>
          </el-tab-pane>

          <!-- 预约核验 -->
          <el-tab-pane label="预约核验" name="verify">
            <el-card>
              <el-form :inline="true">
                <el-form-item label="凭证号">
                  <el-input v-model="voucherNo" placeholder="请输入预约凭证号" />
                </el-form-item>
                <el-form-item>
                  <el-button type="primary" @click="handleVerify" :loading="loading">核验</el-button>
                </el-form-item>
              </el-form>

              <el-table :data="appointments" style="width: 100%" v-loading="loading">
                <el-table-column prop="voucherNo" label="凭证号" width="150" />
                <el-table-column prop="patientId" label="患者ID" width="100" />
                <el-table-column prop="departmentId" label="科室ID" width="100" />
                <el-table-column prop="expectedArrivalTime" label="预约时间" width="180" />
                <el-table-column prop="status" label="状态" width="100">
                  <template #default="scope">
                    <el-tag :type="getStatusType(scope.row.status)">{{ scope.row.status }}</el-tag>
                  </template>
                </el-table-column>
                <el-table-column label="操作" width="150">
                  <template #default="scope">
                    <el-button v-if="scope.row.status === '待就诊'" type="primary" size="small" @click="handleVerifyOne(scope.row.id)">核验</el-button>
                    <el-button v-if="scope.row.status === '待就诊'" type="danger" size="small" @click="handleCancel(scope.row.id)">取消</el-button>
                  </template>
                </el-table-column>
              </el-table>
            </el-card>
          </el-tab-pane>

          <!-- 缴费结算 -->
          <el-tab-pane label="缴费结算" name="payment">
            <el-card>
              <el-form :model="paymentForm" :rules="paymentRules" ref="paymentFormRef" label-width="120px">
                <el-form-item label="就诊ID" prop="treatmentId">
                  <el-input v-model="paymentForm.treatmentId" type="number" placeholder="请输入就诊记录ID" />
                </el-form-item>
                <el-form-item label="总金额" prop="amount">
                  <el-input-number v-model="paymentForm.amount" :min="0" :precision="2" style="width: 100%" />
                </el-form-item>
                <el-form-item label="医保报销" prop="medicalInsuranceAmount">
                  <el-input-number v-model="paymentForm.medicalInsuranceAmount" :min="0" :precision="2" style="width: 100%" />
                </el-form-item>
                <el-form-item label="自费金额">
                  <el-input :model-value="(paymentForm.amount - paymentForm.medicalInsuranceAmount).toFixed(2)" disabled style="width: 100%" />
                </el-form-item>
                <el-form-item label="支付方式" prop="paymentMethod">
                  <el-select v-model="paymentForm.paymentMethod" placeholder="请选择支付方式" style="width: 100%">
                    <el-option label="现金" value="现金" />
                    <el-option label="微信" value="微信" />
                    <el-option label="支付宝" value="支付宝" />
                  </el-select>
                </el-form-item>
                <el-form-item>
                  <el-button type="primary" @click="handlePayment" :loading="loading">确认缴费</el-button>
                  <el-button @click="resetPaymentForm">重置</el-button>
                </el-form-item>
              </el-form>
            </el-card>
          </el-tab-pane>

          <!-- 当前就诊患者 -->
          <el-tab-pane label="当前就诊" name="current">
            <el-card>
              <el-button @click="loadCurrentPatients" :loading="loading">刷新</el-button>
              <el-table :data="currentPatients" style="width: 100%; margin-top: 15px;">
                <el-table-column prop="name" label="姓名" width="100" />
                <el-table-column prop="phone" label="电话" width="130" />
                <el-table-column prop="status" label="状态" width="100">
                  <template #default="scope">
                    <el-tag :type="scope.row.status === '就诊中' ? 'primary' : 'warning'">{{ scope.row.status }}</el-tag>
                  </template>
                </el-table-column>
              </el-table>
            </el-card>
          </el-tab-pane>
        </el-tabs>
      </el-main>
    </el-container>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { departmentApi, patientApi, appointmentApi, paymentApi } from '../api/modules'

const activeTab = ref('register')
const loading = ref(false)
const departments = ref([])
const appointments = ref([])
const currentPatients = ref([])
const voucherNo = ref('')

const patientForm = reactive({
  name: '',
  gender: '男',
  idCard: '',
  phone: '',
  departmentId: null,
  clinicRoomNo: ''
})

const patientRules = {
  name: [{ required: true, message: '请输入姓名', trigger: 'blur' }],
  gender: [{ required: true, message: '请选择性别', trigger: 'change' }],
  idCard: [
    { required: true, message: '请输入身份证号', trigger: 'blur' },
    { pattern: /^[1-9]\d{5}(18|19|20)\d{2}((0[1-9])|(1[0-2]))(([0-2][1-9])|10|20|30|31)\d{3}[0-9Xx]$/, message: '身份证号格式不正确', trigger: 'blur' }
  ],
  phone: [
    { required: true, message: '请输入手机号', trigger: 'blur' },
    { pattern: /^1[3-9]\d{9}$/, message: '手机号格式不正确', trigger: 'blur' }
  ],
  departmentId: [{ required: true, message: '请选择科室', trigger: 'change' }],
  clinicRoomNo: [{ required: true, message: '请输入诊室号', trigger: 'blur' }]
}

const paymentForm = reactive({
  treatmentId: null,
  amount: 0,
  medicalInsuranceAmount: 0,
  paymentMethod: '微信'
})

const paymentRules = {
  treatmentId: [{ required: true, message: '请输入就诊ID', trigger: 'blur' }],
  amount: [{ required: true, message: '请输入总金额', trigger: 'blur' }],
  paymentMethod: [{ required: true, message: '请选择支付方式', trigger: 'change' }]
}

const patientFormRef = ref(null)
const paymentFormRef = ref(null)

// 加载科室列表
const loadDepartments = async () => {
  try {
    const data = await departmentApi.getAll()
    departments.value = data
  } catch (error) {
    console.error('加载科室失败', error)
  }
}

// 患者登记
const handleRegister = async () => {
  const valid = await patientFormRef.value.validate()
  if (!valid) return

  loading.value = true
  try {
    let patientId

    // 先根据身份证号查询患者是否存在
    const existingPatients = await patientApi.search({ idCard: patientForm.idCard })

    if (existingPatients && existingPatients.length > 0) {
      // 患者已存在，直接使用
      patientId = existingPatients[0].id
      ElMessage.info('检测到患者已注册，将直接登记就诊')
    } else {
      // 患者不存在，先创建患者
      const newPatient = await patientApi.add(patientForm)
      patientId = newPatient.id
      ElMessage.success('患者注册成功')
    }

    // 登记就诊
    await patientApi.registerVisit({
      patientId,
      departmentId: patientForm.departmentId,
      clinicRoomNo: patientForm.clinicRoomNo
    })

    ElMessage.success('登记成功！')
    resetPatientForm()
  } catch (error) {
    console.error('登记失败', error)
    ElMessage.error(error.response?.data?.msg || error.message || '登记失败，请稍后重试')
  } finally {
    loading.value = false
  }
}

// 查询预约
const handleVerify = async () => {
  if (!voucherNo.value) {
    ElMessage.warning('请输入凭证号')
    return
  }

  loading.value = true
  try {
    const allAppointments = await appointmentApi.getAll()
    appointments.value = allAppointments.filter(a => a.voucherNo === voucherNo.value)

    if (appointments.value.length === 0) {
      ElMessage.warning('未找到该预约')
    }
  } catch (error) {
    console.error('查询失败', error)
  } finally {
    loading.value = false
  }
}

// 核验单个预约
const handleVerifyOne = async (id) => {
  try {
    await ElMessageBox.confirm('确认核验该预约？', '提示')
    await appointmentApi.verify(id)
    ElMessage.success('核验成功！已转为就诊')
    handleVerify() // 刷新列表
  } catch (error) {
    if (error !== 'cancel') {
      console.error('核验失败', error)
    }
  }
}

// 取消预约
const handleCancel = async (id) => {
  try {
    await ElMessageBox.confirm('确认取消该预约？', '提示')
    await appointmentApi.cancel(id)
    ElMessage.success('预约已取消')
    handleVerify() // 刷新列表
  } catch (error) {
    if (error !== 'cancel') {
      console.error('取消失败', error)
    }
  }
}

// 缴费结算
const handlePayment = async () => {
  const valid = await paymentFormRef.value.validate()
  if (!valid) return

  loading.value = true
  try {
    await paymentApi.settle(paymentForm)
    ElMessage.success('缴费成功！')
    resetPaymentForm()
  } catch (error) {
    console.error('缴费失败', error)
  } finally {
    loading.value = false
  }
}

// 加载当前就诊患者
const loadCurrentPatients = async () => {
  loading.value = true
  try {
    const data = await patientApi.getBriefInfo()
    currentPatients.value = data
  } catch (error) {
    console.error('加载失败', error)
  } finally {
    loading.value = false
  }
}

const resetPatientForm = () => {
  patientFormRef.value?.resetFields()
}

const resetPaymentForm = () => {
  paymentFormRef.value?.resetFields()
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
  loadCurrentPatients()
})
</script>

<style scoped>
.reception-view {
  min-height: 100vh;
  background: #f5f5f5;
}

.header {
  background: linear-gradient(135deg, #f093fb 0%, #f5576c 100%);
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
  max-width: 1000px;
  margin: 0 auto;
  padding: 20px;
}

.el-card {
  margin-bottom: 20px;
  border-radius: 8px;
}
</style>
