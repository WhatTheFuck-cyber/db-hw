import { createRouter, createWebHistory } from 'vue-router'

const routes = [
  {
    path: '/',
    redirect: '/patient'
  },
  {
    path: '/patient',
    name: 'Patient',
    component: () => import('../views/PatientView.vue'),
    meta: { title: '患者服务' }
  },
  {
    path: '/reception',
    name: 'Reception',
    component: () => import('../views/ReceptionView.vue'),
    meta: { title: '前台服务' }
  },
  {
    path: '/doctor',
    name: 'Doctor',
    component: () => import('../views/DoctorView.vue'),
    meta: { title: '医生工作台' }
  },
  {
    path: '/admin',
    name: 'Admin',
    component: () => import('../views/AdminView.vue'),
    meta: { title: '管理后台' }
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

export default router
