import { defineStore } from 'pinia'
import { ref, computed } from 'vue'
import authService from '@/services/authService'

export const useAuthStore = defineStore('auth', () => {
  const user = ref(JSON.parse(localStorage.getItem('user')) || null)
  const token = ref(localStorage.getItem('token') || null)

  const isAuthenticated = computed(() => !!token.value)

  async function login(email, password) {
    try {
      const response = await authService.login(email, password)
      token.value = response.accessToken
      user.value = response.user
      localStorage.setItem('token', response.accessToken)
      localStorage.setItem('user', JSON.stringify(response.user))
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
      // In register response, the structure might be different, let's ensure we store the user
      // Assuming response contains user details or we might need to fetch them
      user.value = response.user || response
      localStorage.setItem('token', response.token)
      localStorage.setItem('user', JSON.stringify(user.value))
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
    localStorage.removeItem('user')
  }

  async function fetchUser() {
    try {
      const response = await authService.getMe()
      user.value = response
      localStorage.setItem('user', JSON.stringify(response))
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

