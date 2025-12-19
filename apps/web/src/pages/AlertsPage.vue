<template>
  <div class="space-y-8">
    <!-- Header with Actions -->
    <div class="flex flex-col md:flex-row md:items-center justify-between gap-4">
      <div>
        <h1 class="text-2xl font-bold text-gray-900 flex items-center gap-3">
          🔔 Centre d'Alertes
          <span v-if="criticalCount > 0" class="bg-red-100 text-red-600 text-xs font-bold px-2 py-1 rounded-full border border-red-200 animate-pulse">{{ criticalCount }} Critique{{ criticalCount > 1 ? 's' : '' }}</span>
        </h1>
        <p class="mt-1 text-sm text-gray-500">Surveillance et anomalies en temps réel</p>
      </div>
      <div class="flex items-center gap-3">
         <button class="btn-white text-gray-600">
            <svg class="w-4 h-4 mr-2" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M10.325 4.317c.426-1.756 2.924-1.756 3.35 0a1.724 1.724 0 002.573 1.066c1.543-.94 3.31.826 2.37 2.37a1.724 1.724 0 001.065 2.572c1.756.426 1.756 2.924 0 3.35a1.724 1.724 0 00-1.066 2.573c.94 1.543-.826 3.31-2.37 2.37a1.724 1.724 0 00-2.572 1.065c-.426 1.756-2.924 1.756-3.35 0a1.724 1.724 0 00-2.573-1.066c-1.543.94-3.31-.826-2.37-2.37a1.724 1.724 0 00-1.065-2.572c-1.756-.426-1.756-2.924 0-3.35a1.724 1.724 0 001.066-2.573c-.94-1.543.826-3.31 2.37-2.37.996.608 2.296.07 2.572-1.065z"></path><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15 12a3 3 0 11-6 0 3 3 0 016 0z"></path></svg>
            Paramètres d'alertes
         </button>
         <button class="btn-primary">
            <svg class="w-4 h-4 mr-2" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M5 13l4 4L19 7"></path></svg>
            Tout acquitter
         </button>
      </div>
    </div>

    <!-- Summary Cards -->
    <div class="grid grid-cols-1 md:grid-cols-4 gap-4">
       <!-- Critical -->
       <div class="bg-white p-4 rounded-xl shadow-sm border-l-4 border-red-500 relative overflow-hidden group">
          <div class="absolute right-0 top-0 p-4 opacity-10 group-hover:opacity-20 transition-opacity">
             <svg class="w-16 h-16 text-red-600" fill="currentColor" viewBox="0 0 20 20"><path fill-rule="evenodd" d="M18 10a8 8 0 11-16 0 8 8 0 0116 0zm-7 4a1 1 0 11-2 0 1 1 0 012 0zm-1-9a1 1 0 00-1 1v4a1 1 0 102 0V6a1 1 0 00-1-1z" clip-rule="evenodd"></path></svg>
          </div>
          <p class="text-xs font-bold text-gray-500 uppercase tracking-wider">CRITIQUES</p>
          <p class="text-3xl font-extrabold text-red-600 mt-1">{{ criticalCount }}</p>
          <p class="text-xs text-red-400 mt-2 font-medium">Attention requise immédiate</p>
       </div>

       <!-- Warning -->
       <div class="bg-white p-4 rounded-xl shadow-sm border-l-4 border-orange-400 relative overflow-hidden group">
          <div class="absolute right-0 top-0 p-4 opacity-10 group-hover:opacity-20 transition-opacity">
             <svg class="w-16 h-16 text-orange-400" fill="currentColor" viewBox="0 0 20 20"><path fill-rule="evenodd" d="M8.257 3.099c.765-1.36 2.722-1.36 3.486 0l5.58 9.92c.75 1.334-.213 2.98-1.742 2.98H4.42c-1.53 0-2.493-1.646-1.743-2.98l5.58-9.92zM11 13a1 1 0 11-2 0 1 1 0 012 0zm-1-8a1 1 0 00-1 1v3a1 1 0 002 0V6a1 1 0 00-1-1z" clip-rule="evenodd"></path></svg>
          </div>
          <p class="text-xs font-bold text-gray-500 uppercase tracking-wider">AVERTISSEMENTS</p>
          <p class="text-3xl font-extrabold text-orange-500 mt-1">{{ warningCount }}</p>
          <p class="text-xs text-orange-400 mt-2 font-medium">À surveiller</p>
       </div>

       <!-- Info -->
       <div class="bg-white p-4 rounded-xl shadow-sm border-l-4 border-blue-400 relative overflow-hidden group">
          <div class="absolute right-0 top-0 p-4 opacity-10 group-hover:opacity-20 transition-opacity">
             <svg class="w-16 h-16 text-blue-400" fill="currentColor" viewBox="0 0 20 20"><path fill-rule="evenodd" d="M18 10a8 8 0 11-16 0 8 8 0 0116 0zm-7-4a1 1 0 11-2 0 1 1 0 012 0zM9 9a1 1 0 000 2v3a1 1 0 001 1h1a1 1 0 100-2v-3a1 1 0 00-1-1H9z" clip-rule="evenodd"></path></svg>
          </div>
          <p class="text-xs font-bold text-gray-500 uppercase tracking-wider">INFORMATION</p>
          <p class="text-3xl font-extrabold text-blue-500 mt-1">{{ infoCount }}</p>
          <p class="text-xs text-blue-400 mt-2 font-medium">Notifications système</p>
       </div>

       <!-- Success -->
       <div class="bg-white p-4 rounded-xl shadow-sm border-l-4 border-emerald-500 relative overflow-hidden group">
          <div class="absolute right-0 top-0 p-4 opacity-10 group-hover:opacity-20 transition-opacity">
             <svg class="w-16 h-16 text-emerald-500" fill="currentColor" viewBox="0 0 20 20"><path fill-rule="evenodd" d="M10 18a8 8 0 100-16 8 8 0 000 16zm3.707-9.293a1 1 0 00-1.414-1.414L9 10.586 7.707 9.293a1 1 0 00-1.414 1.414l2 2a1 1 0 001.414 0l4-4z" clip-rule="evenodd"></path></svg>
          </div>
          <p class="text-xs font-bold text-gray-500 uppercase tracking-wider">RÉSOLUES (24h)</p>
          <p class="text-3xl font-extrabold text-emerald-600 mt-1">{{ resolvedRate }}</p>
          <p class="text-xs text-emerald-500 mt-2 font-medium">Taux de résolution</p>
       </div>
    </div>

    <!-- Filter Bar -->
    <div class="bg-white p-4 rounded-xl shadow-sm border border-gray-100 flex flex-col md:flex-row gap-4 items-center justify-between">
       <div class="flex items-center gap-4 w-full md:w-auto">
          <div class="relative w-full md:w-64">
             <span class="absolute inset-y-0 left-0 pl-3 flex items-center text-gray-400">
                <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M21 21l-6-6m2-5a7 7 0 11-14 0 7 7 0 0114 0z"></path></svg>
             </span>
             <input type="text" placeholder="Rechercher une alerte..." class="w-full pl-10 pr-4 py-2 border border-gray-200 rounded-lg text-sm focus:ring-2 focus:ring-nera-500 focus:border-transparent">
          </div>
          
          <select class="border border-gray-200 rounded-lg text-sm py-2 px-3 focus:outline-none focus:ring-2 focus:ring-nera-500 text-gray-600">
             <option>Toutes les sévérités</option>
             <option>Critique</option>
             <option>Avertissement</option>
             <option>Info</option>
          </select>
          
           <select class="border border-gray-200 rounded-lg text-sm py-2 px-3 focus:outline-none focus:ring-2 focus:ring-nera-500 text-gray-600">
             <option>Tous les statuts</option>
             <option>Actif</option>
             <option>Acquitté</option>
             <option>Résolu</option>
          </select>
       </div>
       
        <div class="text-sm text-gray-500">
           <strong>{{ alerts.length }}</strong> alerte{{ alerts.length > 1 ? 's' : '' }} au total
        </div>
    </div>

    <!-- Alerts List -->
    <div class="space-y-3">
       
       <div v-if="alerts.length === 0" class="text-center py-20 bg-white rounded-2xl border-2 border-dashed border-gray-100">
          <div class="text-4xl mb-4">🎉</div>
          <h3 class="text-lg font-bold text-gray-900">Aucune alerte active</h3>
          <p class="text-gray-500">Tout semble fonctionner parfaitement pour le moment.</p>
       </div>

       <div v-for="alert in alerts" :key="alert.id" 
            class="bg-white rounded-xl shadow-sm border border-gray-100 p-4 flex flex-col md:flex-row items-start md:items-center gap-4 hover:shadow-md transition-all relative overflow-hidden"
            :class="alert.status === 'RESOLVED' ? 'opacity-60' : ''">
          <div class="absolute left-0 top-0 bottom-0 w-1" 
               :class="alert.severity === 'CRITICAL' ? 'bg-red-500' : (alert.severity === 'WARNING' ? 'bg-orange-400' : 'bg-blue-400')"></div>
          
          <div class="flex-shrink-0 p-3 rounded-full"
               :class="alert.severity === 'CRITICAL' ? 'bg-red-50 text-red-600' : (alert.severity === 'WARNING' ? 'bg-orange-50 text-orange-500' : 'bg-blue-50 text-blue-500')">
             <svg class="w-6 h-6" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path v-if="alert.severity === 'CRITICAL'" stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M13 10V3L4 14h7v7l9-11h-7z"></path>
                <path v-else-if="alert.severity === 'WARNING'" stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 9v2m0 4h.01m-6.938 4h13.856c1.54 0 2.502-1.667 1.732-3L13.732 4c-.77-1.333-2.694-1.333-3.464 0L3.34 16c-.77 1.333.192 3 1.732 3z"></path>
                <path v-else stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M13 16h-1v-4h-1m1-4h.01M21 12a9 9 0 11-18 0 9 9 0 0118 0z"></path>
             </svg>
          </div>
          
          <div class="flex-1 min-w-0">
             <div class="flex items-center gap-2 mb-1">
                <h3 class="text-sm font-bold text-gray-900">{{ alert.message }}</h3>
                <span class="text-[10px] font-bold px-2 py-0.5 rounded-full uppercase tracking-wide"
                      :class="alert.severity === 'CRITICAL' ? 'bg-red-100 text-red-700' : (alert.severity === 'WARNING' ? 'bg-orange-100 text-orange-700' : 'bg-blue-100 text-blue-700')">
                  {{ alert.severity }}
                </span>
                <span class="text-xs text-gray-400">• {{ new Date(alert.createdAt).toLocaleString() }}</span>
             </div>
             <p class="text-sm text-gray-600 mb-1" v-if="alert.deviceId">Dispositif: <span class="font-medium text-gray-900">{{ alert.deviceId }}</span></p>
             <div class="flex items-center gap-4 text-xs text-gray-400">
                <span class="flex items-center gap-1"><svg class="w-3 h-3" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 12l2 2 4-4m6 2a9 9 0 11-18 0 9 9 0 0118 0z"></path></svg> Status: {{ alert.status }}</span>
             </div>
          </div>
          
          <div class="flex items-center gap-2 w-full md:w-auto mt-2 md:mt-0" v-if="alert.status !== 'RESOLVED'">
             <button v-if="alert.status === 'ACTIVE'" @click="acknowledge(alert.id)" class="btn-outline text-xs py-1.5">Acquitter</button>
             <button @click="resolve(alert.id)" class="btn-primary text-xs py-1.5">Résoudre</button>
          </div>
          <div v-else class="text-xs text-gray-400 italic">
             Résolu
          </div>
       </div>

    </div>
  </div>
</template>

<script setup>
import { ref, onMounted, computed } from 'vue'
import alertingService from '@/services/alertingService'

const alerts = ref([])
const loading = ref(true)

const fetchAlerts = async () => {
  loading.value = true
  try {
    const data = await alertingService.getAlerts()
    alerts.value = data
  } catch (err) {
    console.error('Failed to fetch alerts:', err)
  } finally {
    loading.value = false
  }
}

const criticalCount = computed(() => alerts.value.filter(a => a.severity === 'CRITICAL').length)
const warningCount = computed(() => alerts.value.filter(a => a.severity === 'WARNING').length)
const infoCount = computed(() => alerts.value.filter(a => a.severity === 'INFO').length)
const resolvedRate = ref('85%') // Mock or derived from history if available

const acknowledge = async (id) => {
  try {
    await alertingService.acknowledgeAlert(id)
    await fetchAlerts()
  } catch (err) {
    console.error('Failed to acknowledge alert:', err)
  }
}

const resolve = async (id) => {
  try {
    await alertingService.resolveAlert(id)
    await fetchAlerts()
  } catch (err) {
    console.error('Failed to resolve alert:', err)
  }
}

onMounted(fetchAlerts)
</script>

