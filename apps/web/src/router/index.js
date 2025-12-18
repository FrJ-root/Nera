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
      path: '/register',
      name: 'register',
      component: () => import('@/pages/RegisterPage.vue'),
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

  if (to.meta.requiresAuth && !authStore.isAuthenticated) {
    next({ name: 'login' })
  } else if (to.meta.requiresGuest && authStore.isAuthenticated) {
    next({ name: 'dashboard' })
  } else {
    next()
  }
})

export default router

