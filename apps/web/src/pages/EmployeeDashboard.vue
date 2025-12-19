<template>
  <div class="p-6 max-w-7xl mx-auto space-y-8">
    <!-- Header Section -->
    <div class="flex flex-col md:flex-row md:items-center justify-between gap-6">
      <div>
        <h1 class="text-3xl font-bold text-gray-900">Bonjour, {{ authStore.user?.firstName }} ! 👋</h1>
        <p class="text-gray-500 mt-1">Voici un aperçu de votre impact environnemental et de vos succès.</p>
      </div>
      
      <!-- Gamification Mini Widget -->
      <div class="flex items-center gap-4 bg-white p-4 rounded-2xl shadow-sm border border-gray-100">
        <div class="relative">
          <svg class="w-16 h-16 transform -rotate-90">
            <circle cx="32" cy="32" r="28" stroke="currentColor" stroke-width="4" fill="transparent" class="text-gray-100" />
            <circle cx="32" cy="32" r="28" stroke="currentColor" stroke-width="4" fill="transparent" 
              :stroke-dasharray="175.9" 
              :stroke-dashoffset="175.9 * (1 - (gamification.xp / (gamification.level * 100)))" 
              class="text-nera-600 transition-all duration-1000" />
          </svg>
          <div class="absolute inset-0 flex items-center justify-center font-bold text-nera-600">
            Lvl {{ gamification.level }}
          </div>
        </div>
        <div>
          <div class="text-sm font-bold text-gray-900">{{ gamification.xp }} / {{ gamification.level * 100 }} XP</div>
          <div class="text-xs text-gray-500">Prochain niveau à 100%</div>
          <div class="flex items-center gap-1 mt-1">
            <span class="text-yellow-500 font-bold">🪙 {{ gamification.coinsBalance }}</span>
            <span class="text-[10px] text-gray-400 uppercase font-bold">Nera Coins</span>
          </div>
        </div>
      </div>
    </div>

    <!-- Stats Grid -->
    <div class="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-6">
      <div v-for="stat in stats" :key="stat.label" class="bg-white p-6 rounded-2xl shadow-sm border border-gray-100 group hover:border-nera-500/30 transition-all duration-300">
        <div class="flex items-center justify-between mb-4">
          <div :class="`p-3 rounded-xl bg-${stat.color}-50 text-${stat.color}-600 group-hover:scale-110 transition-transform`">
            <component :is="stat.icon" class="w-6 h-6" />
          </div>
          <span v-if="stat.trend" :class="`text-xs font-bold px-2 py-1 rounded-full ${stat.trend > 0 ? 'bg-red-50 text-red-600' : 'bg-green-50 text-green-600'}`">
            {{ stat.trend > 0 ? '+' : '' }}{{ stat.trend }}%
          </span>
        </div>
        <div class="text-sm font-medium text-gray-500">{{ stat.label }}</div>
        <div class="text-2xl font-black text-gray-900 mt-1">{{ stat.value }} {{ stat.unit }}</div>
      </div>
    </div>

    <!-- Main Content Area -->
    <div class="grid grid-cols-1 lg:grid-cols-3 gap-8">
      <!-- Device Performance -->
      <div class="lg:col-span-2 space-y-8">
        <div class="bg-white rounded-2xl shadow-sm border border-gray-100 overflow-hidden">
          <div class="px-6 py-4 border-b border-gray-100 flex items-center justify-between bg-gray-50/50">
            <h3 class="font-bold text-gray-900">Mon Équipement Principale</h3>
            <span class="px-2.5 py-1 text-xs font-bold rounded-full bg-blue-50 text-blue-600 border border-blue-100">Actif</span>
          </div>
          <div class="p-6">
            <div class="flex flex-col md:flex-row gap-8 items-center">
              <div class="relative w-48 h-48">
                <!-- Circular Chart for Eco-Score -->
                <svg class="w-full h-full transform -rotate-90">
                  <circle cx="96" cy="96" r="80" stroke="currentColor" stroke-width="12" fill="transparent" class="text-gray-100" />
                  <circle cx="96" cy="96" r="80" stroke="currentColor" stroke-width="12" fill="transparent" 
                    :stroke-dasharray="502.6" 
                    :stroke-dashoffset="502.6 * (1 - latestScore / 100)" 
                    class="text-green-500 transition-all duration-1000 stroke-round" />
                </svg>
                <div class="absolute inset-0 flex flex-col items-center justify-center">
                  <span class="text-4xl font-black text-gray-900">{{ latestScore }}</span>
                  <span class="text-xs font-bold text-gray-500 uppercase tracking-widest">ECO-SCORE</span>
                </div>
              </div>
              
              <div class="flex-1 w-full space-y-4">
                <div v-for="metric in metrics" :key="metric.name" class="space-y-1.5">
                  <div class="flex justify-between text-sm">
                    <span class="text-gray-600">{{ metric.name }}</span>
                    <span class="font-bold text-gray-900">{{ metric.value }}%</span>
                  </div>
                  <div class="h-2 bg-gray-100 rounded-full overflow-hidden">
                    <div class="h-full bg-nera-500 transition-all duration-1000" :style="{ width: metric.value + '%' }"></div>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>

        <!-- History Chart (Simplifié) -->
        <div class="bg-white p-6 rounded-2xl shadow-sm border border-gray-100">
          <h3 class="font-bold text-gray-900 mb-6">Historique de Performance</h3>
          <div class="h-48 flex items-end gap-2">
            <div v-for="(val, i) in history" :key="i" 
              class="flex-1 bg-nera-100 rounded-t-lg transition-all duration-500 hover:bg-nera-500 group relative"
              :style="{ height: val + '%' }">
              <div class="absolute -top-8 left-1/2 -translate-x-1/2 bg-gray-900 text-white text-[10px] px-2 py-1 rounded opacity-0 group-hover:opacity-100 transition-opacity whitespace-nowrap">
                {{ val }} pts
              </div>
            </div>
          </div>
          <div class="flex justify-between mt-4 text-[10px] text-gray-400 font-bold uppercase tracking-wider">
            <span>Lun</span><span>Mar</span><span>Mer</span><span>Jeu</span><span>Ven</span><span>Sam</span><span>Dim</span>
          </div>
        </div>
      </div>

      <!-- Gamification & Quests -->
      <div class="space-y-6">
        <div class="bg-gradient-to-br from-nera-600 to-purple-600 p-6 rounded-2xl shadow-lg text-white">
          <h3 class="font-bold text-lg mb-4 flex items-center gap-2">
            <span>🎯</span> Défis du jour
          </h3>
          <div class="space-y-4">
            <div v-for="quest in quests" :key="quest.title" class="bg-white/10 backdrop-blur-md rounded-xl p-4 border border-white/10 hover:bg-white/20 transition-all cursor-pointer">
              <div class="flex justify-between items-start mb-2">
                <div class="font-bold text-sm">{{ quest.title }}</div>
                <span class="text-[10px] bg-white text-nera-600 px-2 py-0.5 rounded-full font-black">+{{ quest.reward }} XP</span>
              </div>
              <p class="text-xs text-white/70">{{ quest.description }}</p>
              <div class="mt-3 h-1 bg-white/20 rounded-full overflow-hidden">
                <div class="h-full bg-white transition-all duration-1000" :style="{ width: quest.progress + '%' }"></div>
              </div>
            </div>
          </div>
        </div>

        <!-- Badges -->
        <div class="bg-white p-6 rounded-2xl shadow-sm border border-gray-100">
          <h3 class="font-bold text-gray-900 mb-4">Mes Trophées</h3>
          <div class="grid grid-cols-3 gap-4">
            <div v-for="i in 3" :key="i" class="aspect-square rounded-xl bg-gray-50 flex items-center justify-center group cursor-pointer hover:bg-nera-50 transition-all">
              <div class="text-2xl grayscale group-hover:grayscale-0 transition-all group-hover:scale-125 duration-300">
                {{ ['🌱', '⚡', '🏆'][i-1] }}
              </div>
            </div>
            <div v-for="i in 3" :key="i+3" class="aspect-square rounded-xl border-2 border-dashed border-gray-100 flex items-center justify-center text-gray-200">
              <svg class="w-6 h-6" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path d="M12 15v2m-6 4h12a2 2 0 002-2v-6a2 2 0 00-2-2H6a2 2 0 00-2 2v6a2 2 0 002 2zm10-10V7a4 4 0 00-8 0v4h8z"/></svg>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useAuthStore } from '@/stores/authStore'
import analyticsService from '@/services/analyticsService'

const authStore = useAuthStore()
const gamification = ref({ level: 1, xp: 0, coinsBalance: 0 })
const latestScore = ref(75)
const history = ref([65, 78, 82, 75, 88, 70, 85])

const stats = ref([
  { label: 'Eco-Score Global', value: '82', unit: '/100', color: 'green', icon: 'SparklesIcon', trend: -2 },
  { label: 'Énergie Économisée', value: '12.4', unit: 'kWh', color: 'blue', icon: 'BoltIcon', trend: -15 },
  { label: 'Emissions CO2', value: '3.2', unit: 'kg', color: 'purple', icon: 'GlobeAltIcon', trend: -10 },
  { label: 'Rang Entreprise', value: '4', unit: 'ème', color: 'orange', icon: 'TrophyIcon' }
])

const metrics = ref([
  { name: 'Efficacité CPU', value: 85 },
  { name: 'Consommation Idle', value: 92 },
  { name: 'Impact Carbone', value: 78 }
])

const quests = ref([])

onMounted(async () => {
  if (authStore.user) {
    try {
      // For simplicity, we use a deterministic UUID or a mock ID for the employee's main device
      const deviceId = '309e96f6-1bc2-4f43-b3f4-faf3bc668905' 
      
      // 1. Gamification Profile
      const profile = await analyticsService.getGamificationProfile(deviceId)
      gamification.value = profile
      
      // 2. Eco-Scores & History
      const scores = await analyticsService.getDeviceScores(deviceId)
      if (scores && scores.length > 0) {
        latestScore.value = scores[0].score
        history.value = scores.slice(0, 7).map(s => s.score).reverse()
      }

      // 3. Quests
      const questsData = await analyticsService.getQuests(deviceId)
      if (questsData && questsData.length > 0) {
        quests.value = questsData.map(q => ({
          title: q.title,
          description: q.description,
          reward: q.points || 50,
          progress: q.progress || 0
        }))
      }

    } catch (err) {
      console.error("Failed to load employee data", err)
    }
  }
})
</script>
