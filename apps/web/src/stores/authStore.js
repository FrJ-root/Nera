import { defineStore } from 'pinia'
import { ref, computed } from 'vue'
import authService from '@/services/authService'

export const useAuthStore = defineStore('auth', () => {
  const user = ref(null)
  const token = ref(localStorage.getItem('token') || null)

  const isAuthenticated = computed(() => !!token.value)

  async function login(email, password) {
    try {
      const response = await authService.login(email, password)
      token.value = response.accessToken
      user.value = response.user
      localStorage.setItem('token', response.accessToken)
      return { success: true }
    } catch (error) {
      const message = error.response?.data?.message || error.message || "Identifiants incorrects"
      return { success: false, error: message }
    }
  }

  async function register(userData) {
    try {
      const response = await authService.register(userData)
      token.value = response.token
      user.value = response // Use response directly or fetch user
      localStorage.setItem('token', response.token)
      return { success: true }
    } catch (error) {
      const message = error.response?.data?.message || error.message || "Erreur d'inscription"
      return { success: false, error: message }
    }
  }

  async function logout() {
    token.value = null
    user.value = null
    localStorage.removeItem('token')
  }

  async function fetchUser() {
    try {
      const response = await authService.getMe()
      user.value = response
      return { success: true }
    } catch (error) {
      await logout()
      return { success: false, error: error.message }
    }
  }

  return {
    user,
    token,
    isAuthenticated,
    login,
    register,
    logout,
    fetchUser
  }
})

