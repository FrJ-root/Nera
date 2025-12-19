<template>
  <div class="space-y-8">
    <!-- Header with Actions -->
    <div class="flex flex-col md:flex-row md:items-center justify-between gap-4">
      <div>
        <h1 class="text-2xl font-bold text-gray-900 flex items-center gap-3">
          📄 Génération de Rapports
        </h1>
      </div>
      <button class="btn-primary flex items-center gap-2">
        <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 4v16m8-8H4"></path></svg>
        Nouveau Rapport
      </button>
    </div>

    <!-- Tabs -->
    <div class="border-b border-gray-200">
       <nav class="-mb-px flex space-x-8">
          <a href="#" class="border-nera-500 text-nera-600 whitespace-nowrap py-4 px-1 border-b-2 font-medium text-sm">Rapports Rapides</a>
          <a href="#" class="border-transparent text-gray-500 hover:text-gray-700 hover:border-gray-300 whitespace-nowrap py-4 px-1 border-b-2 font-medium text-sm">Planifiés</a>
          <a href="#" class="border-transparent text-gray-500 hover:text-gray-700 hover:border-gray-300 whitespace-nowrap py-4 px-1 border-b-2 font-medium text-sm">Modèles</a>
          <a href="#" class="border-transparent text-gray-500 hover:text-gray-700 hover:border-gray-300 whitespace-nowrap py-4 px-1 border-b-2 font-medium text-sm">Historique</a>
       </nav>
    </div>

    <!-- Quick Reports Section -->
    <div class="space-y-4">
       <h2 class="text-sm font-bold text-gray-500 uppercase tracking-wider flex items-center gap-2">
          🚀 RAPPORTS RAPIDES
       </h2>
       
       <div class="grid grid-cols-1 md:grid-cols-3 gap-6">
          <!-- Monthly Report Card -->
          <div class="bg-white p-6 rounded-2xl border border-gray-100 shadow-sm hover:shadow-md transition-shadow group">
             <div class="flex items-start justify-between mb-4">
                <div class="bg-blue-50 p-3 rounded-xl group-hover:bg-blue-100 transition-colors">
                   <svg class="w-6 h-6 text-blue-600" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 19v-6a2 2 0 00-2-2H5a2 2 0 00-2 2v6a2 2 0 002 2h2a2 2 0 002-2zm0 0V9a2 2 0 012-2h2a2 2 0 012 2v10m-6 0a2 2 0 002 2h2a2 2 0 002-2m0 0V5a2 2 0 012-2h2a2 2 0 012 2v14a2 2 0 01-2 2h-2a2 2 0 01-2-2z"></path></svg>
                </div>
             </div>
             <h3 class="font-bold text-gray-900 mb-2">📊 Rapport Mensuel</h3>
             <p class="text-sm text-gray-500 mb-6 h-10">Synthèse conso, scores, CO2, tendances</p>
             <div class="flex flex-col gap-2">
                <button class="btn-outline w-full text-xs justify-center">Générer PDF</button>
                <button class="text-xs text-gray-400 hover:text-gray-600 font-medium text-center">Générer Excel</button>
             </div>
          </div>

          <!-- ESG Report Card -->
          <div class="bg-white p-6 rounded-2xl border border-gray-100 shadow-sm hover:shadow-md transition-shadow group">
             <div class="flex items-start justify-between mb-4">
                <div class="bg-green-50 p-3 rounded-xl group-hover:bg-green-100 transition-colors">
                   <svg class="w-6 h-6 text-green-600" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M3.055 11H5a2 2 0 012 2v1a2 2 0 002 2 2 2 0 012 2v2.945M8 3.935V5.5A2.5 2.5 0 0010.5 8h.5a2 2 0 012 2 2 2 0 104 0 2 2 0 012-2h1.064M15 20.488V18a2 2 0 012-2h3.064M21 12a9 9 0 11-18 0 9 9 0 0118 0z"></path></svg>
                </div>
             </div>
             <h3 class="font-bold text-gray-900 mb-2">🌍 Rapport ESG / RSE</h3>
             <p class="text-sm text-gray-500 mb-6 h-10">Conformité GRI, indicateurs env., actions RSE</p>
             <div class="flex flex-col gap-2">
                <button class="btn-outline w-full text-xs justify-center">Générer PDF</button>
                <button class="text-xs text-gray-400 hover:text-gray-600 font-medium text-center">Générer Excel</button>
             </div>
          </div>

          <!-- Tech Report Card -->
          <div class="bg-white p-6 rounded-2xl border border-gray-100 shadow-sm hover:shadow-md transition-shadow group">
             <div class="flex items-start justify-between mb-4">
                <div class="bg-gray-50 p-3 rounded-xl group-hover:bg-gray-100 transition-colors">
                   <svg class="w-6 h-6 text-gray-600" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M10.325 4.317c.426-1.756 2.924-1.756 3.35 0a1.724 1.724 0 002.573 1.066c1.543-.94 3.31.826 2.37 2.37a1.724 1.724 0 001.065 2.572c1.756.426 1.756 2.924 0 3.35a1.724 1.724 0 00-1.066 2.573c.94 1.543-.826 3.31-2.37 2.37a1.724 1.724 0 00-2.572 1.065c-.426 1.756-2.924 1.756-3.35 0a1.724 1.724 0 00-2.573-1.066c-1.543.94-3.31-.826-2.37-2.37a1.724 1.724 0 00-1.065-2.572c-1.756-.426-1.756-2.924 0-3.35a1.724 1.724 0 001.066-2.573c-.94-1.543.826-3.31 2.37-2.37.996.608 2.296.07 2.572-1.065z"></path><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15 12a3 3 0 11-6 0 3 3 0 016 0z"></path></svg>
                </div>
             </div>
             <h3 class="font-bold text-gray-900 mb-2">🔧 Rapport Technique IT</h3>
             <p class="text-sm text-gray-500 mb-6 h-10">État du parc, anomalies, recommandations</p>
             <div class="flex flex-col gap-2">
                <button class="btn-outline w-full text-xs justify-center">Générer PDF</button>
                <button class="text-xs text-gray-400 hover:text-gray-600 font-medium text-center">Générer Excel</button>
             </div>
          </div>
       </div>

        <div class="grid grid-cols-1 md:grid-cols-3 gap-6">
          <div class="bg-gray-50 p-4 rounded-xl border border-gray-200 border-dashed flex items-center gap-4 hover:border-gray-300 transition-colors cursor-pointer">
              <div class="bg-white p-2 rounded-lg shadow-sm"><span class="text-xl">🏢</span></div>
              <div>
                  <h4 class="font-bold text-gray-900 text-sm">Rapport Département</h4>
                  <p class="text-xs text-gray-500">Détail par service</p>
              </div>
          </div>
           <div class="bg-gray-50 p-4 rounded-xl border border-gray-200 border-dashed flex items-center gap-4 hover:border-gray-300 transition-colors cursor-pointer">
              <div class="bg-white p-2 rounded-lg shadow-sm"><span class="text-xl">👤</span></div>
              <div>
                  <h4 class="font-bold text-gray-900 text-sm">Rapport Individuel</h4>
                  <p class="text-xs text-gray-500">Performance employé</p>
              </div>
          </div>
           <div class="bg-gray-50 p-4 rounded-xl border border-gray-200 border-dashed flex items-center gap-4 hover:border-gray-300 transition-colors cursor-pointer">
              <div class="bg-white p-2 rounded-lg shadow-sm"><span class="text-xl">📈</span></div>
              <div>
                  <h4 class="font-bold text-gray-900 text-sm">Rapport Comparatif</h4>
                  <p class="text-xs text-gray-500">Benchmark vs secteur</p>
              </div>
          </div>
        </div>
    </div>

    <!-- Scheduled Reports -->
    <div class="space-y-4">
       <div class="flex justify-between items-center">
         <h2 class="text-sm font-bold text-gray-500 uppercase tracking-wider flex items-center gap-2">
            📅 RAPPORTS PLANIFIÉS
         </h2>
         <button class="text-xs font-bold text-nera-600 hover:text-nera-700 flex items-center gap-1">
            + Nouvelle planif.
         </button>
       </div>
       
       <div class="bg-white rounded-xl shadow-sm border border-gray-100 overflow-hidden">
          <table class="min-w-full text-sm">
             <thead class="bg-gray-50">
                <tr>
                   <th class="px-6 py-3 text-left font-medium text-gray-500">Nom</th>
                   <th class="px-6 py-3 text-left font-medium text-gray-500">Type</th>
                   <th class="px-6 py-3 text-left font-medium text-gray-500">Fréquence</th>
                   <th class="px-6 py-3 text-left font-medium text-gray-500">Destinataires</th>
                   <th class="px-6 py-3 text-left font-medium text-gray-500">Prochain</th>
                </tr>
             </thead>
             <tbody class="divide-y divide-gray-100">
                <tr class="hover:bg-gray-50">
                   <td class="px-6 py-4 font-medium text-gray-900">Synthèse Mensuelle</td>
                   <td class="px-6 py-4 text-gray-500"><span class="bg-blue-50 text-blue-700 px-2 py-0.5 rounded text-xs font-bold">Mensuel</span></td>
                   <td class="px-6 py-4 text-gray-500">1er du mois</td>
                   <td class="px-6 py-4 text-gray-500">Direction</td>
                   <td class="px-6 py-4 text-gray-900 font-mono">01/01/2026</td>
                </tr>
                 <tr class="hover:bg-gray-50">
                   <td class="px-6 py-4 font-medium text-gray-900">Rapport RSE Q4</td>
                   <td class="px-6 py-4 text-gray-500"><span class="bg-green-50 text-green-700 px-2 py-0.5 rounded text-xs font-bold">ESG</span></td>
                   <td class="px-6 py-4 text-gray-500">Trimestriel</td>
                   <td class="px-6 py-4 text-gray-500">RSE, Direction</td>
                   <td class="px-6 py-4 text-gray-900 font-mono">01/01/2026</td>
                </tr>
                <tr class="hover:bg-gray-50">
                   <td class="px-6 py-4 font-medium text-gray-900">État Parc IT</td>
                   <td class="px-6 py-4 text-gray-500"><span class="bg-gray-100 text-gray-700 px-2 py-0.5 rounded text-xs font-bold">Technique</span></td>
                   <td class="px-6 py-4 text-gray-500">Hebdo</td>
                   <td class="px-6 py-4 text-gray-500">IT</td>
                   <td class="px-6 py-4 text-gray-900 font-mono">16/12/2025</td>
                </tr>
             </tbody>
          </table>
       </div>
    </div>

     <!-- History -->
    <div class="space-y-4">
       <h2 class="text-sm font-bold text-gray-500 uppercase tracking-wider flex items-center gap-2">
          📚 HISTORIQUE DES RAPPORTS
       </h2>
       
       <div class="bg-white rounded-xl shadow-sm border border-gray-100 overflow-hidden">
          <table class="min-w-full text-sm">
             <thead class="bg-gray-50">
                <tr>
                   <th class="px-6 py-3 text-left font-medium text-gray-500">Date</th>
                   <th class="px-6 py-3 text-left font-medium text-gray-500">Nom</th>
                   <th class="px-6 py-3 text-left font-medium text-gray-500">Type</th>
                   <th class="px-6 py-3 text-left font-medium text-gray-500">Format</th>
                   <th class="px-6 py-3 text-left font-medium text-gray-500">Taille</th>
                   <th class="px-6 py-3 text-right font-medium text-gray-500">Actions</th>
                </tr>
             </thead>
              <tbody class="divide-y divide-gray-100">
                <tr v-if="reports.length === 0" class="text-center py-12">
                   <td colspan="6" class="px-6 py-12 text-sm text-gray-500 italic">
                      Aucun rapport généré pour le moment.
                   </td>
                </tr>
                <tr v-for="report in reports" :key="report.id" class="hover:bg-gray-50">
                   <td class="px-6 py-4 text-gray-500 font-mono">{{ new Date(report.createdAt).toLocaleDateString() }}</td>
                   <td class="px-6 py-4 font-medium text-gray-900">{{ report.type }}</td>
                   <td class="px-6 py-4 text-gray-500">{{ report.type }}</td>
                   <td class="px-6 py-4">
                      <span class="px-2 py-0.5 rounded text-xs font-bold border"
                            :class="report.format === 'PDF' ? 'bg-red-50 text-red-600 border-red-100' : 'bg-green-50 text-green-600 border-green-100'">
                         {{ report.format }}
                      </span>
                   </td>
                   <td class="px-6 py-4 text-gray-500">--</td>
                   <td class="px-6 py-4 text-right space-x-2">
                      <button @click="download(report.id, report.id + '.' + report.format.toLowerCase())" class="text-gray-400 hover:text-nera-600" title="Télécharger">📥</button>
                      <button class="text-gray-400 hover:text-blue-600" title="Voir">👁️</button>
                      <button class="text-gray-400 hover:text-red-600" title="Supprimer">🗑️</button>
                   </td>
                </tr>
              </tbody>
          </table>
          
             <!-- Pagination -->
          <div class="px-6 py-4 bg-gray-50 border-t border-gray-200 flex items-center justify-between">
            <div class="text-sm text-gray-700">
              Affichage <span class="font-medium">1</span> à <span class="font-medium">10</span> sur <span class="font-medium">24</span> rapports
            </div>
            <div class="flex space-x-2">
              <button class="px-3 py-1 border border-gray-300 rounded-md text-sm font-medium text-gray-700 hover:bg-gray-100 disabled:opacity-50" disabled>
                 ◀ Précédent
              </button>
              <button class="px-3 py-1 border border-gray-300 rounded-md text-sm font-medium text-gray-700 hover:bg-gray-100">
                 Suivant ▶
              </button>
            </div>
          </div>
       </div>
    </div>

  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useAuthStore } from '@/stores/authStore'
import reportingService from '@/services/reportingService'

const authStore = useAuthStore()
const reports = ref([])
const loading = ref(true)

const fetchReports = async () => {
  loading.value = true
  try {
    const data = await reportingService.listReports(authStore.user?.companyId)
    reports.value = data.reports || []
  } catch (err) {
    console.error('Failed to fetch reports:', err)
  } finally {
    loading.value = false
  }
}

const generateReport = async (type) => {
  if (!authStore.user?.companyId) return
  
  try {
    await reportingService.generateReport({
      companyId: authStore.user.companyId,
      userId: authStore.user.id,
      type: type,
      format: 'PDF'
    })
    await fetchReports()
  } catch (err) {
    console.error('Failed to generate report:', err)
  }
}

const download = async (id, fileName) => {
  try {
    const blob = await reportingService.downloadReport(id)
    const url = window.URL.createObjectURL(blob)
    const link = document.createElement('a')
    link.href = url
    link.setAttribute('download', fileName)
    document.body.appendChild(link)
    link.click()
    document.body.removeChild(link)
  } catch (err) {
    console.error('Failed to download report:', err)
  }
}

onMounted(fetchReports)
</script>

