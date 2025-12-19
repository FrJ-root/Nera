import api from './api'

const alertingService = {
    async getAlerts() {
        const response = await api.get('/alerting/api/v1/alerts');
        return response.data;
    },

    async acknowledgeAlert(id) {
        const response = await api.put(`/alerting/api/v1/alerts/${id}/acknowledge`);
        return response.data;
    },

    async resolveAlert(id) {
        const response = await api.put(`/alerting/api/v1/alerts/${id}/resolve`);
        return response.data;
    }
}

export default alertingService
