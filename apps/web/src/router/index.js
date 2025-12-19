import { createRouter, createWebHistory } from 'vue-router'
import { useAuthStore } from '@/stores/authStore'

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    {
      path: '/login',
      name: 'login',
      component: () => import('@/pages/LoginPage.vue'),
      meta: { requiresGuest: true }
    },
    {
      path: '/',
      component: () => import('@/layouts/MainLayout.vue'),
      meta: { requiresAuth: true },
      children: [
        {
          path: '',
          name: 'dashboard',
          component: () => import('@/pages/DashboardPage.vue')
        },
        {
          path: '/devices',
          name: 'devices',
          component: () => import('@/pages/DevicesPage.vue')
        },
        {
          path: '/devices/:id',
          name: 'device-detail',
          component: () => import('@/pages/DeviceDetailPage.vue')
        },
        {
          path: '/analytics',
          name: 'analytics',
          component: () => import('@/pages/AnalyticsPage.vue')
        },
        {
          path: '/alerts',
          name: 'alerts',
          component: () => import('@/pages/AlertsPage.vue')
        },
        {
          path: '/reports',
          name: 'reports',
          component: () => import('@/pages/ReportsPage.vue')
        },
        {
          path: '/admin',
          name: 'admin',
          component: () => import('@/pages/AdminDashboard.vue'),
          meta: { requiresRole: 'ADMIN' }
        },
        {
          path: '/employee',
          name: 'employee-dashboard',
          component: () => import('@/pages/EmployeeDashboard.vue'),
          meta: { requiresRole: 'EMPLOYEE' }
        },
        {
          path: '/employee/assistant',
          name: 'employee-assistant',
          component: () => import('@/pages/EmployeeAssistant.vue'),
          meta: { requiresRole: 'EMPLOYEE' }
        },
        {
          path: '/assistant',
          name: 'assistant',
          component: () => import('@/pages/AssistantPage.vue')
        }
      ]
    }
  ]
})

// Navigation guards
router.beforeEach((to, from, next) => {
  const authStore = useAuthStore()
  const userRole = authStore.user?.role

  // Auth requirement check
  if (to.meta.requiresAuth && !authStore.isAuthenticated) {
    next({ name: 'login' })
    return
  }

  // Redirect authenticated users away from guest-only pages (login/register)
  if (to.meta.requiresGuest && authStore.isAuthenticated) {
    if (userRole === 'ADMIN') next({ name: 'admin' })
    else if (userRole === 'EMPLOYEE') next({ name: 'employee-dashboard' })
    else next({ name: 'dashboard' })
    return
  }

  // Smart landing page redirect (/)
  if (to.path === '/' && authStore.isAuthenticated) {
    if (userRole === 'ADMIN') {
      next({ name: 'admin' })
      return
    }
    if (userRole === 'EMPLOYEE') {
      next({ name: 'employee-dashboard' })
      return
    }
  }

  // Role-based access control
  if (to.meta.requiresRole && userRole !== to.meta.requiresRole) {
    console.warn(`Access denied: Required role ${to.meta.requiresRole}, but found ${userRole}`)
    // Redirect to their appropriate home
    if (userRole === 'ADMIN') next({ name: 'admin' })
    else if (userRole === 'EMPLOYEE') next({ name: 'employee-dashboard' })
    else next({ name: 'dashboard' })
    return
  }

  next()
})

export default router

