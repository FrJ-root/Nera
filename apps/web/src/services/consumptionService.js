import api from './api'

const consumptionService = {
    async getDevices(companyId) {
        const params = { companyId };
        const response = await api.get('/consumption/api/v1/consumption/devices', { params });
        return response.data;
    },

    async getDeviceDetails(deviceId) {
        const response = await api.get(`/consumption/api/v1/consumption/device/${deviceId}/details`);
        return response.data;
    },

    async getDeviceHistory(deviceId) {
        const response = await api.get(`/consumption/api/v1/consumption/device/${deviceId}`);
        return response.data;
    }
}

export default consumptionService
