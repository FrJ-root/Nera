import api from './api'

const aiService = {
    /**
     * Send a chat message to the NERA AI assistant
     * @param {string} message - The user's message
     * @param {string} conversationId - Optional conversation ID for context
     * @returns {Promise<{response: string, suggestedActions: string[]}>}
     */
    async chat(message, conversationId = null) {
        const response = await api.post('/ai/api/v1/ai/chat', {
            message,
            conversationId
        })
        return response.data
    },

    /**
     * Get AI-powered recommendations for a specific context
     * @param {string} context - The context for recommendations (e.g., 'energy', 'alerts')
     * @returns {Promise<{response: string, suggestedActions: string[]}>}
     */
    async getRecommendations(context = 'general') {
        return this.chat(`Donne-moi des recommandations pour optimiser ${context}`)
    },

    /**
     * Analyze a specific device or alert
     * @param {string} deviceId - Device ID to analyze
     * @returns {Promise<{response: string, suggestedActions: string[]}>}
     */
    async analyzeDevice(deviceId) {
        return this.chat(`Analyse le dispositif ${deviceId} et donne-moi un rapport`)
    }
}

export default aiService
