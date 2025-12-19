import api from './api'

// MOCK AUTH SERVICE FOR FRONTEND DEMO
const authService = {
  async login(email, password) {
    const response = await api.post('/auth/api/v1/auth/login', { email, password });
    return response.data;
  },

  async register(userData) {
    const response = await api.post('/auth/api/v1/auth/register', userData);
    return response.data;
  },

  async getMe() {
    const response = await api.get('/auth/api/v1/auth/me');
    return response.data;
  },

  async createManager(managerData) {
    const response = await api.post('/auth/api/v1/auth/admin/create-manager', managerData)
    return response.data
  },

  async getAdminSummary() {
    const response = await api.get('/auth/api/v1/auth/admin/summary')
    return response.data
  }
}

export default authService
