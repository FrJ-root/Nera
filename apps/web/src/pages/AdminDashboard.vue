<template>
  <div class="p-6 max-w-7xl mx-auto">
    <div class="mb-8">
      <h1 class="text-3xl font-bold text-gray-900">Administration NERA</h1>
      <p class="text-gray-500 mt-2">Gérez les entreprises et créez des comptes Manager.</p>
    </div>

    <div class="grid grid-cols-1 lg:grid-cols-3 gap-8">
      <!-- Create Manager Form -->
      <div class="lg:col-span-1">
        <div class="bg-white rounded-2xl shadow-sm border border-gray-100 p-6">
          <h2 class="text-xl font-bold text-gray-900 mb-6">Créer un Company Manager</h2>
          
          <form @submit.prevent="handleCreateManager" class="space-y-4">
            <div>
              <label class="block text-sm font-semibold text-gray-700 mb-1">Prénom</label>
              <input v-model="form.firstName" type="text" required class="w-full px-4 py-2.5 bg-gray-50 border border-gray-200 rounded-xl focus:ring-2 focus:ring-nera-500 focus:border-transparent outline-none transition-all" placeholder="Prénom" />
            </div>
            <div>
              <label class="block text-sm font-semibold text-gray-700 mb-1">Nom</label>
              <input v-model="form.lastName" type="text" required class="w-full px-4 py-2.5 bg-gray-50 border border-gray-200 rounded-xl focus:ring-2 focus:ring-nera-500 focus:border-transparent outline-none transition-all" placeholder="Nom" />
            </div>
            <div>
              <label class="block text-sm font-semibold text-gray-700 mb-1">Email Professionnel</label>
              <input v-model="form.email" type="email" required class="w-full px-4 py-2.5 bg-gray-50 border border-gray-200 rounded-xl focus:ring-2 focus:ring-nera-500 focus:border-transparent outline-none transition-all" placeholder="email@entreprise.com" />
            </div>
            <div>
              <label class="block text-sm font-semibold text-gray-700 mb-1">Nom de l'Entreprise</label>
              <input v-model="form.companyName" type="text" required class="w-full px-4 py-2.5 bg-gray-50 border border-gray-200 rounded-xl focus:ring-2 focus:ring-nera-500 focus:border-transparent outline-none transition-all" placeholder="Nom de l'entreprise" />
            </div>
            <div>
              <label class="block text-sm font-semibold text-gray-700 mb-1">Mot de passe temporaire</label>
              <input v-model="form.password" type="password" required class="w-full px-4 py-2.5 bg-gray-50 border border-gray-200 rounded-xl focus:ring-2 focus:ring-nera-500 focus:border-transparent outline-none transition-all" placeholder="••••••••" />
            </div>

            <div v-if="error" class="p-3 text-sm text-red-600 bg-red-50 rounded-lg border border-red-100">
              {{ error }}
            </div>
            <div v-if="success" class="p-3 text-sm text-green-600 bg-green-50 rounded-lg border border-green-100">
              Manager créé avec succès !
            </div>

            <button type="submit" :disabled="loading" class="w-full py-3 px-4 bg-nera-600 hover:bg-nera-700 text-white font-bold rounded-xl shadow-lg shadow-nera-600/20 transition-all transform active:scale-95 disabled:opacity-70">
              <span v-if="loading">Création en cours...</span>
              <span v-else>Créer le Manager</span>
            </button>
          </form>
        </div>
      </div>

      <!-- Overview / Stats -->
      <div class="lg:col-span-2 space-y-8">
        <div class="grid grid-cols-1 sm:grid-cols-2 gap-4">
          <div class="bg-white p-6 rounded-2xl shadow-sm border border-gray-100">
            <div class="text-sm font-medium text-gray-500">Entreprises Actives</div>
            <div class="text-3xl font-bold text-gray-900 mt-1">{{ summary.companiesCount }}</div>
          </div>
          <div class="bg-white p-6 rounded-2xl shadow-sm border border-gray-100">
            <div class="text-sm font-medium text-gray-500">Managers Total</div>
            <div class="text-3xl font-bold text-gray-900 mt-1">{{ summary.managersCount }}</div>
          </div>
        </div>

        <!-- Recent Activities Table (Mock for now) -->
        <div class="bg-white rounded-2xl shadow-sm border border-gray-100 overflow-hidden">
          <div class="px-6 py-4 border-b border-gray-100 flex items-center justify-between">
            <h3 class="font-bold text-gray-900">Activités Récentes</h3>
            <button class="text-sm text-nera-600 font-semibold">Voir tout</button>
          </div>
          <div class="overflow-x-auto">
            <table class="w-full text-left">
              <thead>
                <tr class="bg-gray-50 text-xs font-bold text-gray-500 uppercase tracking-wider">
                  <th class="px-6 py-3">Entreprise</th>
                  <th class="px-6 py-3">Manager</th>
                  <th class="px-6 py-3">Status</th>
                  <th class="px-6 py-3">Date</th>
                </tr>
              </thead>
              <tbody class="divide-y divide-gray-100">
                <tr v-if="summary.recentActivities.length === 0" class="text-center py-4">
                  <td colspan="4" class="px-6 py-4 text-sm text-gray-500 italic">Aucune activité récente.</td>
                </tr>
                <tr v-for="(activity, index) in summary.recentActivities" :key="index" class="hover:bg-gray-50/50 transition-colors">
                  <td class="px-6 py-4 font-medium text-gray-900">{{ activity.companyName }}</td>
                  <td class="px-6 py-4 text-sm text-gray-600">{{ activity.managerName }}</td>
                  <td class="px-6 py-4">
                    <span class="px-2.5 py-1 text-xs font-bold rounded-full" 
                      :class="activity.status === 'Actif' ? 'bg-green-100 text-green-700' : 'bg-yellow-100 text-yellow-700'">
                      {{ activity.status }}
                    </span>
                  </td>
                  <td class="px-6 py-4 text-sm text-gray-500">{{ activity.date }}</td>
                </tr>
              </tbody>
            </table>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import authService from '@/services/authService'

const summary = ref({
  companiesCount: 0,
  managersCount: 0,
  recentActivities: []
})

const form = ref({
  firstName: '',
  lastName: '',
  email: '',
  companyName: '',
  password: ''
})

const loading = ref(false)
const error = ref('')
const success = ref(false)

const fetchSummary = async () => {
  try {
    const data = await authService.getAdminSummary()
    summary.value = data
  } catch (err) {
    console.error('Failed to fetch admin summary:', err)
  }
}

const handleCreateManager = async () => {
  loading.value = true
  error.value = ''
  success.value = false
  
  try {
    await authService.createManager(form.value)
    success.value = true
    // Reset form
    form.value = {
      firstName: '',
      lastName: '',
      email: '',
      companyName: '',
      password: ''
    }
    // Refresh summary
    await fetchSummary()
  } catch (err) {
    error.value = err.response?.data?.message || err.message || "Erreur lors de la création."
  } finally {
    loading.value = false
  }
}

onMounted(fetchSummary)
</script>
