<template>
  <div class="space-y-8">
    <!-- Top Navigation & Header -->
    <div class="flex flex-col md:flex-row md:items-center justify-between gap-4">
      <div>
        <router-link to="/devices" class="text-sm font-medium text-gray-500 hover:text-nera-600 flex items-center mb-2 transition-colors">
          <svg class="w-4 h-4 mr-1" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M10 19l-7-7m0 0l7-7m-7 7h18"></path></svg>
          Retour Devices
        </router-link>
        <h1 class="text-3xl font-bold text-gray-900 flex items-center gap-3">
           💻 {{ device.name }}
        </h1>
      </div>
      
      <div class="flex items-center gap-3">
         <button class="btn-secondary flex items-center gap-2">
           <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M10.325 4.317c.426-1.756 2.924-1.756 3.35 0a1.724 1.724 0 002.573 1.066c1.543-.94 3.31.826 2.37 2.37a1.724 1.724 0 001.065 2.572c1.756.426 1.756 2.924 0 3.35a1.724 1.724 0 00-1.066 2.573c.94 1.543-.826 3.31-2.37 2.37a1.724 1.724 0 00-2.572 1.065c-.426 1.756-2.924 1.756-3.35 0a1.724 1.724 0 00-2.573-1.066c-1.543.94-3.31-.826-2.37-2.37a1.724 1.724 0 00-1.065-2.572c-1.756-.426-1.756-2.924 0-3.35a1.724 1.724 0 001.066-2.573c-.94-1.543.826-3.31 2.37-2.37.996.608 2.296.07 2.572-1.065z"></path><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15 12a3 3 0 11-6 0 3 3 0 016 0z"></path></svg>
           Config
         </button>
         <button class="bg-red-50 text-red-600 hover:bg-red-100 px-4 py-2 rounded-xl text-sm font-bold flex items-center gap-2 transition-colors">
           <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 7l-.867 12.142A2 2 0 0116.138 21H7.862a2 2 0 01-1.995-1.858L5 7m5 4v6m4-6v6m1-10V4a1 1 0 00-1-1h-4a1 1 0 00-1 1v3M4 7h16"></path></svg>
           Supp
         </button>
      </div>
    </div>

    <!-- Top Row: Info & Eco-Score & Consumption -->
    <div class="grid grid-cols-1 lg:grid-cols-3 gap-6">
      <!-- Informations -->
      <div class="bg-white rounded-2xl p-6 shadow-sm border border-gray-100 flex flex-col h-full">
         <h2 class="text-sm font-bold text-gray-500 uppercase tracking-wider mb-4 border-b border-gray-100 pb-2">Informations</h2>
          <div class="space-y-3 flex-1 text-sm">
              <div class="flex justify-between"><span class="text-gray-500">👤 Utilisateur:</span> <span class="font-medium text-gray-900">{{ device.ownerName }}</span></div>
              <div class="flex justify-between"><span class="text-gray-500">🏢 Département:</span> <span class="font-medium text-gray-900">{{ device.department }}</span></div>
              <div class="flex justify-between"><span class="text-gray-500">💼 Profil:</span> <span class="font-medium text-gray-900">{{ device.profile }}</span></div>
              <div class="flex justify-between"><span class="text-gray-500">🖥️ Type:</span> <span class="font-medium text-gray-900">{{ device.hardwareModel }}</span></div>
              <div class="flex justify-between"><span class="text-gray-500">💻 OS:</span> <span class="font-medium text-gray-900">{{ device.os }}</span></div>
              <div class="flex justify-between"><span class="text-gray-500">🌐 IP:</span> <span class="font-medium text-gray-900 font-mono">{{ device.ipAddress }}</span></div>
              <div class="flex justify-between"><span class="text-gray-500">📅 Enregistré:</span> <span class="font-medium text-gray-900">{{ device.registrationDate }}</span></div>
              <div class="flex justify-between"><span class="text-gray-500">🔄 Dernière sync:</span> <span class="text-green-600 font-medium">À l'instant</span></div>
          </div>
      </div>

       <!-- Eco-Score -->
      <div class="bg-white rounded-2xl p-6 shadow-sm border border-gray-100 flex flex-col h-full items-center text-center justify-center relative overflow-hidden">
          <div class="absolute inset-0 bg-gradient-to-br from-green-50 to-transparent opacity-50"></div>
          <h2 class="text-sm font-bold text-gray-500 uppercase tracking-wider mb-4 relative z-10">Eco-Score</h2>
          
          <div class="relative z-10 mb-4">
              <div class="w-24 h-24 rounded-full border-4 border-nera-500 flex items-center justify-center bg-white shadow-lg">
                 <div>
                    <span class="block text-3xl font-bold text-nera-600">{{ device.ecoScoreGrade }}</span>
                    <span class="block text-xs text-gray-400 font-bold">({{ device.ecoScoreValue }}/100)</span>
                 </div>
              </div>
          </div>
          
          <div class="relative z-10 space-y-1">
             <p class="text-sm font-bold text-green-600 flex items-center justify-center">
               <svg class="w-4 h-4 mr-1" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M13 7h8m0 0v8m0-8l-8 8-4-4-6 6"></path></svg>
               +3 pts vs mois dernier
             </p>
             <p class="text-xs text-gray-500">🏆 Top 5% de l'entreprise</p>
          </div>
      </div>

       <!-- Stats Grid Column -->
       <div class="space-y-6">
           <!-- Realtime Consumption -->
           <div class="bg-gray-900 rounded-2xl p-6 shadow-lg text-white relative overflow-hidden">
              <div class="flex justify-between items-center mb-4">
                 <h2 class="text-sm font-bold text-gray-400 uppercase tracking-wider">Consommation Temps Réel</h2>
                 <span class="inline-block w-2 h-2 rounded-full bg-green-400 animate-pulse"></span>
              </div>
              
               <div class="flex justify-between items-end mb-2">
                  <span class="text-4xl font-bold text-white">{{ device.currentPowerW }}<span class="text-lg text-gray-400 ml-1">W</span></span>
                 <div class="text-right">
                    <p class="text-xs text-gray-400">Moyenne: 38W</p>
                    <p class="text-xs text-gray-400">Attendue: 40W</p>
                 </div>
              </div>

              <!-- Progress Bar -->
              <div class="w-full bg-gray-700 rounded-full h-2 mb-4">
                <div class="bg-gradient-to-r from-green-400 to-emerald-500 h-2 rounded-full" style="width: 48%"></div>
              </div>
              
              <div class="flex items-start gap-2">
                 <svg class="w-5 h-5 text-green-400 flex-shrink-0" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 12l2 2 4-4m6 2a9 9 0 11-18 0 9 9 0 0118 0z"></path></svg>
                 <p class="text-xs text-gray-300 leading-tight">Consommation inférieure de 20% au profil "Développeur"</p>
              </div>
           </div>
       </div>
    </div>

    <!-- Middle Row: History & Metrics -->
    <div class="grid grid-cols-1 lg:grid-cols-2 gap-6">
       <!-- History Chart -->
       <div class="bg-white rounded-2xl p-6 shadow-sm border border-gray-100">
          <h2 class="text-sm font-bold text-gray-500 uppercase tracking-wider mb-6">📈 Historique (7 jours)</h2>
          
          <div class="h-48 flex items-end justify-between px-2 gap-2 relative">
             <!-- Mock Chart Lines (using bars for simplicity in pure CSS) -->
             <div v-if="history.length === 0" class="absolute inset-0 flex items-center justify-center text-gray-400 italic">Chargement...</div>
             <div v-for="(h, i) in history.slice(0, 7)" :key="i" 
                  class="w-full bg-nera-50 hover:bg-nera-100 rounded-t transition-all relative group"
                  :style="`height: ${(h.value / 200) * 100}%`"
             >
                <div class="opacity-0 group-hover:opacity-100 absolute -top-8 left-1/2 -translate-x-1/2 bg-gray-900 text-white text-[10px] px-2 py-1 rounded whitespace-nowrap z-20">
                    {{ h.value }}W
                </div>
             </div>
          </div>
          <div class="flex justify-between mt-2 text-xs text-gray-400 px-2 font-mono">
             <span>L</span><span>M</span><span>M</span><span>J</span><span>V</span><span>S</span><span>D</span>
          </div>
          
          <div class="mt-4 pt-4 border-t border-gray-50 flex justify-between text-sm">
             <span class="text-gray-500">Total semaine: <span class="font-bold text-gray-900">2.8 kWh</span></span>
             <span class="text-orange-500 font-medium">CO2: 146g</span>
          </div>
       </div>

       <!-- System Metrics -->
       <div class="bg-white rounded-2xl p-6 shadow-sm border border-gray-100">
           <h2 class="text-sm font-bold text-gray-500 uppercase tracking-wider mb-6">📋 Métriques Système</h2>
           
           <div class="space-y-4">
              <!-- CPU -->
              <div>
                 <div class="flex justify-between mb-1">
                    <span class="text-xs font-bold text-gray-600">CPU</span>
                    <span class="text-xs font-bold text-gray-900">42%</span>
                 </div>
                 <div class="w-full bg-gray-100 rounded-full h-2">
                    <div class="bg-blue-500 h-2 rounded-full" style="width: 42%"></div>
                 </div>
              </div>

               <!-- RAM -->
              <div>
                 <div class="flex justify-between mb-1">
                    <span class="text-xs font-bold text-gray-600">RAM</span>
                    <span class="text-xs font-bold text-gray-900">35%</span>
                 </div>
                 <div class="w-full bg-gray-100 rounded-full h-2">
                    <div class="bg-purple-500 h-2 rounded-full" style="width: 35%"></div>
                 </div>
              </div>
              
              <div class="grid grid-cols-2 gap-4 pt-2">
                 <div class="bg-gray-50 p-3 rounded-xl border border-gray-100">
                    <p class="text-xs text-gray-500 mb-1">Écran</p>
                    <p class="font-bold text-gray-900">70% <span class="text-xs font-normal text-gray-500 font-mono">Lum</span></p>
                 </div>
                 <div class="bg-gray-50 p-3 rounded-xl border border-gray-100">
                    <p class="text-xs text-gray-500 mb-1">Mode</p>
                    <p class="font-bold text-gray-900">Normal</p>
                 </div>
              </div>

              <button class="w-full btn-outline text-xs py-2 mt-2">
                 Activer Mode Éco Système
              </button>
           </div>
       </div>
    </div>

    <!-- Recommendations -->
    <div class="bg-gradient-to-r from-emerald-50 to-white rounded-2xl p-6 border border-emerald-100 shadow-sm">
       <div class="flex items-start gap-4">
          <div class="bg-white p-2 rounded-full shadow-sm text-2xl">💡</div>
          <div>
             <h3 class="font-bold text-gray-900 text-lg">Recommandations Personnalisées</h3>
             <p class="text-green-700 font-medium text-sm mt-1 mb-4">✅ Excellent! Ce poste est parmi les plus efficients.</p>
             
              <ul class="space-y-2">
                 <li v-if="quests.length === 0" class="text-sm text-gray-500 italic">Aucune recommandation spécifique pour le moment.</li>
                 <li v-for="quest in quests" :key="quest.id" class="flex items-center text-sm text-gray-600">
                    <svg class="w-4 h-4 text-green-500 mr-2" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M5 13l4 4L19 7"></path></svg>
                    {{ quest.title }}: {{ quest.description }}
                 </li>
              </ul>
          </div>
       </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute } from 'vue-router'
import consumptionService from '@/services/consumptionService'
import analyticsService from '@/services/analyticsService'

const route = useRoute()
const deviceId = route.params.id

const device = ref({
    name: 'Chargement...',
    ownerName: '...',
    department: '...',
    profile: '...',
    hardwareModel: '...',
    os: '...',
    ipAddress: '...',
    registrationDate: '...',
    currentPowerW: 0,
    ecoScoreGrade: '?',
    ecoScoreValue: 0
})

const history = ref([])
const quests = ref([])
const loading = ref(true)

onMounted(async () => {
    loading.value = true
    try {
        // 1. Details
        const details = await consumptionService.getDeviceDetails(deviceId)
        device.value = details

        // 2. History
        const historyData = await consumptionService.getDeviceHistory(deviceId)
        history.value = historyData

        // 3. Quests
        const questsData = await analyticsService.getQuests(deviceId)
        quests.value = questsData

    } catch (err) {
        console.error('Failed to fetch device details:', err)
    } finally {
        loading.value = false
    }
})
</script>

