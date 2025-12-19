import api from './api'

const analyticsService = {
    async getDeviceScores(deviceId) {
        const response = await api.get(`/analytics/api/v1/analytics/eco-score/device/${deviceId}`);
        return response.data;
    },

    async getCarbonFootprint(companyId, period) {
        const params = { companyId, period };
        const response = await api.get('/analytics/api/v1/analytics/carbon/company', { params });
        return response.data;
    },

    async getGamificationProfile(deviceId) {
        const response = await api.get(`/analytics/api/v1/analytics/gamification/device/${deviceId}`);
        return response.data;
    },

    async getRanking(companyId) {
        const params = { companyId };
        const response = await api.get('/analytics/api/v1/analytics/ranking', { params });
        return response.data;
    },

    async getAnomalies(companyId) {
        const params = { companyId };
        const response = await api.get('/analytics/api/v1/analytics/anomalies', { params });
        return response.data;
    },

    async getRepartition(companyId) {
        const params = { companyId };
        const response = await api.get('/analytics/api/v1/analytics/stats/repartition', { params });
        return response.data;
    },

    async getQuests(deviceId) {
        const response = await api.get(`/analytics/api/v1/analytics/quests/device/${deviceId}`);
        return response.data;
    }
}

export default analyticsService
