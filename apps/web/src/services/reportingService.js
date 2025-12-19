import api from './api'

const reportingService = {
  async generateReport(reportData) {
    const response = await api.post('/reporting/api/v1/reports/generate', reportData)
    return response.data
  },

  async getReportStatus(id) {
    const response = await api.get(`/reporting/api/v1/reports/${id}/status`)
    return response.data
  },

  async downloadReport(id) {
    const response = await api.get(`/reporting/api/v1/reports/${id}/download`, {
      responseType: 'blob'
    })
    return response.data
  },

  async listReports(companyId = null) {
    const params = companyId ? { companyId } : {}
    const response = await api.get('/reporting/api/v1/reports', { params })
    return response.data
  }
}

export default reportingService

