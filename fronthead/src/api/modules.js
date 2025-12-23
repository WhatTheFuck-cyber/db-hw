import request from './index'

// 患者相关 API
export const patientApi = {
  // 获取所有患者
  getAll() {
    return request.get('/patients')
  },
  // 根据ID获取患者
  getById(id) {
    return request.get(`/patients/${id}`)
  },
  // 新增患者
  add(data) {
    return request.post('/patients', data)
  },
  // 更新患者
  update(data) {
    return request.put('/patients', data)
  },
  // 多条件查询患者
  search(params) {
    return request.get('/patients/search', { params })
  },
  // 获取患者简要信息
  getBriefInfo() {
    return request.get('/patients/brief-info')
  },
  // 到院登记就诊
  registerVisit(params) {
    return request.post('/patients/register-visit', null, { params })
  }
}

// 预约相关 API
export const appointmentApi = {
  // 创建预约
  create(data) {
    return request.post('/appointments', data)
  },
  // 获取所有预约
  getAll() {
    return request.get('/appointments')
  },
  // 根据ID获取预约
  getById(id) {
    return request.get(`/appointments/${id}`)
  },
  // 更新预约
  update(id, data) {
    return request.put(`/appointments/${id}`, data)
  },
  // 取消预约
  cancel(id) {
    return request.post(`/appointments/${id}/cancel`)
  },
  // 完成预约
  finish(id) {
    return request.post(`/appointments/${id}/finish`)
  },
  // 核验预约
  verify(id) {
    return request.post(`/appointments/${id}/verify`)
  },
  // 多条件查询预约
  search(params) {
    return request.get('/appointments/search', { params })
  }
}

// 科室相关 API
export const departmentApi = {
  // 获取所有科室
  getAll() {
    return request.get('/departments')
  },
  // 根据ID获取科室
  getById(id) {
    return request.get(`/departments/${id}`)
  },
  // 新增科室
  add(data) {
    return request.post('/departments', data)
  },
  // 更新科室
  update(data) {
    return request.put('/departments', data)
  },
  // 删除科室
  delete(id) {
    return request.delete(`/departments/${id}`)
  }
}

// 员工相关 API
export const employeeApi = {
  // 获取所有员工
  getAll(params) {
    return request.get('/employees', { params })
  },
  // 根据ID获取员工
  getById(id) {
    return request.get(`/employees/${id}`)
  },
  // 新增员工
  add(data) {
    return request.post('/employees', data)
  },
  // 更新员工
  update(data) {
    return request.put('/employees', data)
  },
  // 删除员工
  delete(id) {
    return request.delete(`/employees/${id}`)
  }
}

// 缴费相关 API
export const paymentApi = {
  // 就诊缴费结算
  settle(params) {
    return request.post('/payments/settle', null, { params })
  },
  // 获取所有缴费记录
  getAll() {
    return request.get('/payments')
  },
  // 根据ID获取缴费记录
  getById(id) {
    return request.get(`/payments/${id}`)
  }
}

// 报表相关 API
export const reportApi = {
  // 生成收费报表
  generateChargeReport(params) {
    return request.get('/reports/charge', { params })
  },
  // 计算医院营收
  calculateRevenue(params) {
    return request.get('/reports/revenue', { params })
  },
  // 按科室统计营收
  getRevenueByDepartment(params) {
    return request.get('/reports/revenue/department', { params })
  },
  // 按医生统计营收
  getRevenueByDoctor(params) {
    return request.get('/reports/revenue/doctor', { params })
  },
  // 统计就诊人次
  countVisits(params) {
    return request.get('/reports/visits', { params })
  }
}

// 排班相关 API
export const schedulingApi = {
  // 获取所有排班
  getAll() {
    return request.get('/schedulings')
  },
  // 新增排班
  add(data) {
    return request.post('/schedulings', data)
  },
  // 更新排班
  update(data) {
    return request.put('/schedulings', data)
  },
  // 删除排班
  delete(id) {
    return request.delete(`/schedulings/${id}`)
  }
}

// 诊室相关 API
export const clinicRoomApi = {
  // 获取所有诊室
  getAll() {
    return request.get('/clinic-rooms')
  },
  // 根据ID获取诊室
  getById(id) {
    return request.get(`/clinic-rooms/${id}`)
  },
  // 新增诊室
  add(data) {
    return request.post('/clinic-rooms', data)
  },
  // 更新诊室
  update(data) {
    return request.put('/clinic-rooms', data)
  },
  // 删除诊室
  delete(id) {
    return request.delete(`/clinic-rooms/${id}`)
  }
}

// 就诊相关 API
export const treatmentApi = {
  // 获取所有就诊记录
  getAll() {
    return request.get('/treatments')
  },
  // 根据ID获取就诊记录
  getById(id) {
    return request.get(`/treatments/${id}`)
  },
  // 获取医生的待诊患者
  getPendingByDoctor(doctorId) {
    return request.get(`/treatments/doctor/${doctorId}/pending`)
  },
  // 获取医生当前就诊中的患者（包含患者信息）
  getActiveByDoctor(doctorId) {
    return request.get(`/treatments/doctor/${doctorId}/active`)
  },
  // 完成就诊
  complete(id) {
    return request.post(`/treatments/${id}/complete`)
  },
  // 从预约完成就诊（创建treatment记录）
  completeAppointment(doctorId, appointmentId, diagnosis) {
    return request.post('/treatments/complete-appointment', null, {
      params: { doctorId, appointmentId, diagnosis }
    })
  },
  // 创建就诊记录
  create(data) {
    return request.post('/treatments', data)
  },
  // 更新就诊记录
  update(id, data) {
    return request.put(`/treatments/${id}`, data)
  },
  // 删除就诊记录
  delete(id) {
    return request.delete(`/treatments/${id}`)
  }
}

// 检查单相关 API
export const examinationApi = {
  // 获取所有检查单
  getAll() {
    return request.get('/examinations')
  },
  // 根据ID获取检查单
  getById(id) {
    return request.get(`/examinations/${id}`)
  },
  // 根据就诊ID获取检查单
  getByTreatmentId(treatmentId) {
    return request.get(`/examinations/treatment/${treatmentId}`)
  },
  // 创建检查单
  create(data) {
    return request.post('/examinations', data)
  },
  // 更新检查单
  update(id, data) {
    return request.put(`/examinations/${id}`, data)
  },
  // 删除检查单
  delete(id) {
    return request.delete(`/examinations/${id}`)
  }
}

// 处方相关 API
export const prescriptionApi = {
  // 获取所有处方
  getAll() {
    return request.get('/prescriptions')
  },
  // 根据ID获取处方
  getById(id) {
    return request.get(`/prescriptions/${id}`)
  },
  // 根据就诊ID获取处方
  getByTreatmentId(treatmentId) {
    return request.get(`/prescriptions/treatment/${treatmentId}`)
  },
  // 创建处方
  create(data) {
    return request.post('/prescriptions', data)
  },
  // 更新处方
  update(id, data) {
    return request.put(`/prescriptions/${id}`, data)
  },
  // 删除处方
  delete(id) {
    return request.delete(`/prescriptions/${id}`)
  }
}
