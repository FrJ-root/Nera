import api from './api'

// MOCK AUTH SERVICE FOR FRONTEND DEMO
const authService = {
  async login(email, password) {
    // Simulate API delay
    await new Promise(resolve => setTimeout(resolve, 500));

    // Return mock success regardless of credentials
    return {
      token: 'mock-jwt-token-for-demo',
      user: {
        id: '1',
        email: email,
        firstName: 'Demo',
        lastName: 'User',
        role: 'ADMIN'
      }
    };
  },

  async register(userData) {
    await new Promise(resolve => setTimeout(resolve, 500));
    return {
      token: 'mock-jwt-token-for-demo',
      user: {
        id: '1',
        ...userData,
        role: 'USER'
      }
    };
  },

  async getMe() {
    return {
      id: '1',
      email: 'demo@nera.com',
      firstName: 'Demo',
      lastName: 'User',
      role: 'ADMIN'
    };
  }
}

export default authService

