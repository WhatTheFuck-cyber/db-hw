<template>
  <div class="admin-view">
    <el-container>
      <el-header class="header">
        <h2>社区医院门诊管理系统 - 管理后台</h2>
        <div class="nav-buttons">
          <el-button :type="$route.path === '/patient' ? 'primary' : ''" @click="$router.push('/patient')">患者服务</el-button>
          <el-button :type="$route.path === '/reception' ? 'primary' : ''" @click="$router.push('/reception')">前台服务</el-button>
          <el-button :type="$route.path === '/doctor' ? 'primary' : ''" @click="$router.push('/doctor')">医生工作台</el-button>
          <el-button :type="$route.path === '/admin' ? 'primary' : ''" @click="$router.push('/admin')">管理后台</el-button>
        </div>
      </el-header>

      <el-main>
        <el-tabs v-model="activeTab" type="border-card">
          <!-- 科室管理 -->
          <el-tab-pane label="科室管理" name="department">
            <el-card>
              <template #header>
                <el-button type="primary" size="small" @click="showDepartmentDialog()">新增科室</el-button>
              </template>
              <el-table :data="departments" style="width: 100%" v-loading="loading">
                <el-table-column prop="id" label="ID" width="80" />
                <el-table-column prop="name" label="科室名称" width="150" />
                <el-table-column prop="description" label="描述" />
                <el-table-column label="操作" width="150">
                  <template #default="scope">
                    <el-button size="small" @click="editDepartment(scope.row)">编辑</el-button>
                    <el-button size="small" type="danger" @click="deleteDepartment(scope.row.id)">删除</el-button>
                  </template>
                </el-table-column>
              </el-table>
            </el-card>
          </el-tab-pane>

          <!-- 员工管理 -->
          <el-tab-pane label="员工管理" name="employee">
            <el-card>
              <template #header>
                <el-button type="primary" size="small" @click="showEmployeeDialog()">新增员工</el-button>
                <el-button size="small" @click="loadEmployees()">刷新</el-button>
              </template>
              <el-table :data="employees" style="width: 100%" v-loading="loading">
                <el-table-column prop="id" label="ID" width="80" />
                <el-table-column prop="jobNo" label="工号" width="120" />
                <el-table-column prop="name" label="姓名" width="100" />
                <el-table-column prop="position" label="岗位" width="100" />
                <el-table-column prop="departmentId" label="科室ID" width="80" />
                <el-table-column prop="title" label="职称" width="120" />
                <el-table-column prop="phone" label="电话" width="130" />
                <el-table-column prop="workStatus" label="状态" width="80" />
                <el-table-column label="操作" width="150">
                  <template #default="scope">
                    <el-button size="small" @click="editEmployee(scope.row)">编辑</el-button>
                    <el-button size="small" type="danger" @click="deleteEmployee(scope.row.id)">删除</el-button>
                  </template>
                </el-table-column>
              </el-table>
            </el-card>
          </el-tab-pane>

          <!-- 排班管理 -->
          <el-tab-pane label="排班管理" name="scheduling">
            <el-card>
              <template #header>
                <el-button type="primary" size="small" @click="showSchedulingDialog()">新增排班</el-button>
                <el-button size="small" @click="loadSchedulings()">刷新</el-button>
              </template>
              <el-table :data="schedulingList" style="width: 100%" v-loading="loading">
                <el-table-column prop="id" label="ID" width="80" />
                <el-table-column prop="doctorId" label="医生ID" width="100" />
                <el-table-column prop="clinicRoomId" label="诊室ID" width="100" />
                <el-table-column prop="startTime" label="开始时间" width="180" />
                <el-table-column prop="endTime" label="结束时间" width="180" />
                <el-table-column prop="status" label="状态" width="100">
                  <template #default="scope">
                    <el-tag :type="scope.row.status === '有效' ? 'success' : 'info'">{{ scope.row.status }}</el-tag>
                  </template>
                </el-table-column>
                <el-table-column label="操作" width="150">
                  <template #default="scope">
                    <el-button size="small" type="danger" @click="deleteScheduling(scope.row.id)">删除</el-button>
                  </template>
                </el-table-column>
              </el-table>
            </el-card>
          </el-tab-pane>

          <!-- 诊室管理 -->
          <el-tab-pane label="诊室管理" name="clinic">
            <el-card>
              <template #header>
                <el-button type="primary" size="small" @click="showClinicRoomDialog()">新增诊室</el-button>
                <el-button size="small" @click="loadClinicRooms()">刷新</el-button>
              </template>
              <el-table :data="clinicRooms" style="width: 100%" v-loading="loading">
                <el-table-column prop="id" label="ID" width="80" />
                <el-table-column prop="roomNo" label="诊室编号" width="150" />
                <el-table-column prop="departmentId" label="科室ID" width="100" />
                <el-table-column prop="status" label="状态" width="100">
                  <template #default="scope">
                    <el-tag :type="scope.row.status === '未使用' ? 'success' : 'warning'">{{ scope.row.status }}</el-tag>
                  </template>
                </el-table-column>
                <el-table-column label="操作" width="150">
                  <template #default="scope">
                    <el-button size="small" @click="editClinicRoom(scope.row)">编辑</el-button>
                    <el-button size="small" type="danger" @click="deleteClinicRoom(scope.row.id)">删除</el-button>
                  </template>
                </el-table-column>
              </el-table>
            </el-card>
          </el-tab-pane>
        </el-tabs>
      </el-main>
    </el-container>

    <!-- 科室对话框 -->
    <el-dialog v-model="departmentDialogVisible" :title="departmentDialogId ? '编辑科室' : '新增科室'" width="500px">
      <el-form :model="departmentForm" label-width="100px">
        <el-form-item label="科室名称">
          <el-input v-model="departmentForm.name" />
        </el-form-item>
        <el-form-item label="描述">
          <el-input v-model="departmentForm.description" type="textarea" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="departmentDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="saveDepartment">确定</el-button>
      </template>
    </el-dialog>

    <!-- 员工对话框 -->
    <el-dialog v-model="employeeDialogVisible" :title="employeeDialogId ? '编辑员工' : '新增员工'" width="500px">
      <el-form :model="employeeForm" label-width="100px">
        <el-form-item label="工号">
          <el-input v-model="employeeForm.jobNo" />
        </el-form-item>
        <el-form-item label="姓名">
          <el-input v-model="employeeForm.name" />
        </el-form-item>
        <el-form-item label="岗位">
          <el-select v-model="employeeForm.position" style="width: 100%">
            <el-option label="医生" value="医生" />
            <el-option label="护士" value="护士" />
            <el-option label="前台" value="前台" />
            <el-option label="收费" value="收费" />
            <el-option label="行政" value="行政" />
          </el-select>
        </el-form-item>
        <el-form-item label="科室ID">
          <el-input-number v-model="employeeForm.departmentId" :min="1" style="width: 100%" />
        </el-form-item>
        <el-form-item label="职称">
          <el-input v-model="employeeForm.title" />
        </el-form-item>
        <el-form-item label="电话">
          <el-input v-model="employeeForm.phone" />
        </el-form-item>
        <el-form-item label="工作状态">
          <el-select v-model="employeeForm.workStatus" style="width: 100%">
            <el-option label="空闲" value="空闲" />
            <el-option label="在忙" value="在忙" />
          </el-select>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="employeeDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="saveEmployee">确定</el-button>
      </template>
    </el-dialog>

    <!-- 诊室对话框 -->
    <el-dialog v-model="clinicRoomDialogVisible" :title="clinicRoomDialogId ? '编辑诊室' : '新增诊室'" width="500px">
      <el-form :model="clinicRoomForm" label-width="100px">
        <el-form-item label="诊室编号">
          <el-input v-model="clinicRoomForm.roomNo" />
        </el-form-item>
        <el-form-item label="科室ID">
          <el-input-number v-model="clinicRoomForm.departmentId" :min="1" style="width: 100%" />
        </el-form-item>
        <el-form-item label="状态">
          <el-select v-model="clinicRoomForm.status" style="width: 100%">
            <el-option label="未使用" value="未使用" />
            <el-option label="使用中" value="使用中" />
          </el-select>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="clinicRoomDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="saveClinicRoom">确定</el-button>
      </template>
    </el-dialog>

    <!-- 排班对话框 -->
    <el-dialog v-model="schedulingDialogVisible" title="新增排班" width="500px">
      <el-form :model="schedulingForm" label-width="120px">
        <el-form-item label="医生ID">
          <el-input-number v-model="schedulingForm.doctorId" :min="1" style="width: 100%" />
        </el-form-item>
        <el-form-item label="诊室ID">
          <el-input-number v-model="schedulingForm.clinicRoomId" :min="1" style="width: 100%" />
        </el-form-item>
        <el-form-item label="开始时间">
          <el-date-picker v-model="schedulingForm.startTime" type="datetime" value-format="YYYY-MM-DDTHH:mm:ss" style="width: 100%" />
        </el-form-item>
        <el-form-item label="结束时间">
          <el-date-picker v-model="schedulingForm.endTime" type="datetime" value-format="YYYY-MM-DDTHH:mm:ss" style="width: 100%" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="schedulingDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="saveScheduling">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { departmentApi, employeeApi, clinicRoomApi, schedulingApi } from '../api/modules'

const activeTab = ref('department')
const loading = ref(false)

// 数据
const departments = ref([])
const employees = ref([])
const schedulingList = ref([])
const clinicRooms = ref([])

// 对话框
const departmentDialogVisible = ref(false)
const departmentDialogId = ref(null)
const departmentForm = reactive({ name: '', description: '' })

const employeeDialogVisible = ref(false)
const employeeDialogId = ref(null)
const employeeForm = reactive({ jobNo: '', name: '', position: '', departmentId: null, title: '', phone: '', workStatus: '空闲' })

const clinicRoomDialogVisible = ref(false)
const clinicRoomDialogId = ref(null)
const clinicRoomForm = reactive({ roomNo: '', departmentId: null, status: '未使用' })

const schedulingDialogVisible = ref(false)
const schedulingForm = reactive({ doctorId: null, clinicRoomId: null, startTime: '', endTime: '', status: '有效' })

// 加载数据
const loadDepartments = async () => {
  loading.value = true
  try {
    departments.value = await departmentApi.getAll()
  } catch (error) {
    console.error('加载科室失败', error)
  } finally {
    loading.value = false
  }
}

const loadEmployees = async () => {
  loading.value = true
  try {
    employees.value = await employeeApi.getAll()
  } catch (error) {
    console.error('加载员工失败', error)
  } finally {
    loading.value = false
  }
}

const loadSchedulings = async () => {
  loading.value = true
  try {
    schedulingList.value = await schedulingApi.getAll()
  } catch (error) {
    console.error('加载排班失败', error)
  } finally {
    loading.value = false
  }
}

const loadClinicRooms = async () => {
  loading.value = true
  try {
    clinicRooms.value = await clinicRoomApi.getAll()
  } catch (error) {
    console.error('加载诊室失败', error)
  } finally {
    loading.value = false
  }
}

// 科室操作
const showDepartmentDialog = () => {
  departmentDialogId.value = null
  Object.assign(departmentForm, { name: '', description: '' })
  departmentDialogVisible.value = true
}

const editDepartment = (row) => {
  departmentDialogId.value = row.id
  Object.assign(departmentForm, { name: row.name, description: row.description })
  departmentDialogVisible.value = true
}

const saveDepartment = async () => {
  try {
    if (departmentDialogId.value) {
      await departmentApi.update({ id: departmentDialogId.value, ...departmentForm })
      ElMessage.success('更新成功')
    } else {
      await departmentApi.add(departmentForm)
      ElMessage.success('添加成功')
    }
    departmentDialogVisible.value = false
    loadDepartments()
  } catch (error) {
    console.error('保存失败', error)
  }
}

const deleteDepartment = async (id) => {
  try {
    await ElMessageBox.confirm('确认删除该科室？', '提示')
    await departmentApi.delete(id)
    ElMessage.success('删除成功')
    loadDepartments()
  } catch (error) {
    if (error !== 'cancel') {
      console.error('删除失败', error)
    }
  }
}

// 员工操作
const showEmployeeDialog = () => {
  employeeDialogId.value = null
  Object.assign(employeeForm, { jobNo: '', name: '', position: '', departmentId: null, title: '', phone: '', workStatus: '空闲' })
  employeeDialogVisible.value = true
}

const editEmployee = (row) => {
  employeeDialogId.value = row.id
  Object.assign(employeeForm, row)
  employeeDialogVisible.value = true
}

const saveEmployee = async () => {
  try {
    if (employeeDialogId.value) {
      await employeeApi.update({ id: employeeDialogId.value, ...employeeForm })
      ElMessage.success('更新成功')
    } else {
      await employeeApi.add(employeeForm)
      ElMessage.success('添加成功')
    }
    employeeDialogVisible.value = false
    loadEmployees()
  } catch (error) {
    console.error('保存失败', error)
  }
}

const deleteEmployee = async (id) => {
  try {
    await ElMessageBox.confirm('确认删除该员工？', '提示')
    await employeeApi.delete(id)
    ElMessage.success('删除成功')
    loadEmployees()
  } catch (error) {
    if (error !== 'cancel') {
      console.error('删除失败', error)
    }
  }
}

// 诊室操作
const showClinicRoomDialog = () => {
  clinicRoomDialogId.value = null
  Object.assign(clinicRoomForm, { roomNo: '', departmentId: null, status: '未使用' })
  clinicRoomDialogVisible.value = true
}

const editClinicRoom = (row) => {
  clinicRoomDialogId.value = row.id
  Object.assign(clinicRoomForm, row)
  clinicRoomDialogVisible.value = true
}

const saveClinicRoom = async () => {
  try {
    if (clinicRoomDialogId.value) {
      await clinicRoomApi.update({ id: clinicRoomDialogId.value, ...clinicRoomForm })
      ElMessage.success('更新成功')
    } else {
      await clinicRoomApi.add(clinicRoomForm)
      ElMessage.success('添加成功')
    }
    clinicRoomDialogVisible.value = false
    loadClinicRooms()
  } catch (error) {
    console.error('保存失败', error)
  }
}

const deleteClinicRoom = async (id) => {
  try {
    await ElMessageBox.confirm('确认删除该诊室？', '提示')
    await clinicRoomApi.delete(id)
    ElMessage.success('删除成功')
    loadClinicRooms()
  } catch (error) {
    if (error !== 'cancel') {
      console.error('删除失败', error)
    }
  }
}

// 排班操作
const showSchedulingDialog = () => {
  Object.assign(schedulingForm, { doctorId: null, clinicRoomId: null, startTime: '', endTime: '', status: '有效' })
  schedulingDialogVisible.value = true
}

const saveScheduling = async () => {
  try {
    await schedulingApi.add(schedulingForm)
    ElMessage.success('添加成功')
    schedulingDialogVisible.value = false
    loadSchedulings()
  } catch (error) {
    console.error('保存失败', error)
  }
}

const deleteScheduling = async (id) => {
  try {
    await ElMessageBox.confirm('确认删除该排班？', '提示')
    await schedulingApi.delete(id)
    ElMessage.success('删除成功')
    loadSchedulings()
  } catch (error) {
    if (error !== 'cancel') {
      console.error('删除失败', error)
    }
  }
}

onMounted(() => {
  loadDepartments()
  loadEmployees()
  loadClinicRooms()
})
</script>

<style scoped>
.admin-view {
  min-height: 100vh;
  background: #f5f5f5;
}

.header {
  background: linear-gradient(135deg, #4facfe 0%, #00f2fe 100%);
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
  max-width: 1200px;
  margin: 0 auto;
  padding: 20px;
}

.el-card {
  margin-bottom: 20px;
  border-radius: 8px;
}
</style>