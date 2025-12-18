<template>
  <div class="space-y-8">
    <!-- Header with Actions -->
    <div class="flex flex-col md:flex-row md:items-center justify-between gap-4">
      <div>
        <h1 class="text-2xl font-bold text-gray-900 flex items-center gap-3">
          🔔 Centre d'Alertes
          <span class="bg-red-100 text-red-600 text-xs font-bold px-2 py-1 rounded-full border border-red-200 animate-pulse">3 Critiques</span>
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
          <p class="text-3xl font-extrabold text-red-600 mt-1">3</p>
          <p class="text-xs text-red-400 mt-2 font-medium">Attention requise immédiate</p>
       </div>

       <!-- Warning -->
       <div class="bg-white p-4 rounded-xl shadow-sm border-l-4 border-orange-400 relative overflow-hidden group">
          <div class="absolute right-0 top-0 p-4 opacity-10 group-hover:opacity-20 transition-opacity">
             <svg class="w-16 h-16 text-orange-400" fill="currentColor" viewBox="0 0 20 20"><path fill-rule="evenodd" d="M8.257 3.099c.765-1.36 2.722-1.36 3.486 0l5.58 9.92c.75 1.334-.213 2.98-1.742 2.98H4.42c-1.53 0-2.493-1.646-1.743-2.98l5.58-9.92zM11 13a1 1 0 11-2 0 1 1 0 012 0zm-1-8a1 1 0 00-1 1v3a1 1 0 002 0V6a1 1 0 00-1-1z" clip-rule="evenodd"></path></svg>
          </div>
          <p class="text-xs font-bold text-gray-500 uppercase tracking-wider">AVERTISSEMENTS</p>
          <p class="text-3xl font-extrabold text-orange-500 mt-1">12</p>
          <p class="text-xs text-orange-400 mt-2 font-medium">À surveiller</p>
       </div>

       <!-- Info -->
       <div class="bg-white p-4 rounded-xl shadow-sm border-l-4 border-blue-400 relative overflow-hidden group">
          <div class="absolute right-0 top-0 p-4 opacity-10 group-hover:opacity-20 transition-opacity">
             <svg class="w-16 h-16 text-blue-400" fill="currentColor" viewBox="0 0 20 20"><path fill-rule="evenodd" d="M18 10a8 8 0 11-16 0 8 8 0 0116 0zm-7-4a1 1 0 11-2 0 1 1 0 012 0zM9 9a1 1 0 000 2v3a1 1 0 001 1h1a1 1 0 100-2v-3a1 1 0 00-1-1H9z" clip-rule="evenodd"></path></svg>
          </div>
          <p class="text-xs font-bold text-gray-500 uppercase tracking-wider">INFORMATION</p>
          <p class="text-3xl font-extrabold text-blue-500 mt-1">28</p>
          <p class="text-xs text-blue-400 mt-2 font-medium">Notifications système</p>
       </div>

       <!-- Success -->
       <div class="bg-white p-4 rounded-xl shadow-sm border-l-4 border-emerald-500 relative overflow-hidden group">
          <div class="absolute right-0 top-0 p-4 opacity-10 group-hover:opacity-20 transition-opacity">
             <svg class="w-16 h-16 text-emerald-500" fill="currentColor" viewBox="0 0 20 20"><path fill-rule="evenodd" d="M10 18a8 8 0 100-16 8 8 0 000 16zm3.707-9.293a1 1 0 00-1.414-1.414L9 10.586 7.707 9.293a1 1 0 00-1.414 1.414l2 2a1 1 0 001.414 0l4-4z" clip-rule="evenodd"></path></svg>
          </div>
          <p class="text-xs font-bold text-gray-500 uppercase tracking-wider">RÉSOLUES (24h)</p>
          <p class="text-3xl font-extrabold text-emerald-600 mt-1">85%</p>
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
          <strong>43</strong> alertes au total
       </div>
    </div>

    <!-- Alerts List -->
    <div class="space-y-3">
       
       <!-- Alert Item: Critical -->
       <div class="bg-white rounded-xl shadow-sm border border-gray-100 p-4 flex flex-col md:flex-row items-start md:items-center gap-4 hover:shadow-md transition-shadow relative overflow-hidden">
          <div class="absolute left-0 top-0 bottom-0 w-1 bg-red-500"></div>
          
          <div class="flex-shrink-0 bg-red-50 p-3 rounded-full text-red-600">
             <svg class="w-6 h-6" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M13 10V3L4 14h7v7l9-11h-7z"></path></svg>
          </div>
          
          <div class="flex-1 min-w-0">
             <div class="flex items-center gap-2 mb-1">
                <h3 class="text-sm font-bold text-gray-900">Surconsommation Critique GPU</h3>
                <span class="bg-red-100 text-red-700 text-[10px] font-bold px-2 py-0.5 rounded-full uppercase tracking-wide">Critique</span>
                <span class="text-xs text-gray-400">• Il y a 20 min</span>
             </div>
             <p class="text-sm text-gray-600 mb-1">Le dispositif <span class="font-medium text-gray-900">PC-DEV-042</span> consomme 180W (+177% vs moyenne) depuis 2h.</p>
             <div class="flex items-center gap-4 text-xs text-gray-400">
                <span class="flex items-center gap-1"><svg class="w-3 h-3" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 21V5a2 2 0 00-2-2H7a2 2 0 00-2 2v16m14 0h2m-2 0h-5m-9 0H3m2 0h5M9 7h1m-1 4h1m4-4h1m-1 4h1m-5 10v-5a1 1 0 011-1h2a1 1 0 011 1v5m-4 0h4"></path></svg> Dept: Tech</span>
                <span class="flex items-center gap-1"><svg class="w-3 h-3" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M16 7a4 4 0 11-8 0 4 4 0 018 0zM12 14a7 7 0 00-7 7h14a7 7 0 00-7-7z"></path></svg> User: Alex C.</span>
             </div>
          </div>
          
          <div class="flex items-center gap-2 w-full md:w-auto mt-2 md:mt-0">
             <button class="btn-primary text-xs py-1.5">Résoudre</button>
             <button class="btn-outline text-xs py-1.5">Détail</button>
             <button class="text-gray-400 hover:text-gray-600 p-2"><svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 7l-.867 12.142A2 2 0 0116.138 21H7.862a2 2 0 01-1.995-1.858L5 7m5 4v6m4-6v6m1-10V4a1 1 0 00-1-1h-4a1 1 0 00-1 1v3M4 7h16"></path></svg></button>
          </div>
       </div>

       <!-- Alert Item: Warning -->
       <div v-for="i in 3" :key="i" class="bg-white rounded-xl shadow-sm border border-gray-100 p-4 flex flex-col md:flex-row items-start md:items-center gap-4 hover:shadow-md transition-shadow relative overflow-hidden">
          <div class="absolute left-0 top-0 bottom-0 w-1 bg-orange-400"></div>
          
          <div class="flex-shrink-0 bg-orange-50 p-3 rounded-full text-orange-500">
             <svg class="w-6 h-6" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 9v2m0 4h.01m-6.938 4h13.856c1.54 0 2.502-1.667 1.732-3L13.732 4c-.77-1.333-2.694-1.333-3.464 0L3.34 16c-.77 1.333.192 3 1.732 3z"></path></svg>
          </div>
          
          <div class="flex-1 min-w-0">
             <div class="flex items-center gap-2 mb-1">
                <h3 class="text-sm font-bold text-gray-900">Score Éco en baisse</h3>
                <span class="bg-orange-100 text-orange-700 text-[10px] font-bold px-2 py-0.5 rounded-full uppercase tracking-wide">Warning</span>
                <span class="text-xs text-gray-400">• Il y a {{ i + 1 }}h</span>
             </div>
             <p class="text-sm text-gray-600 mb-1">Le score du département <span class="font-medium text-gray-900">Finance</span> a chuté de 5 points suite à des PC restés allumés.</p>
             <div class="flex items-center gap-4 text-xs text-gray-400">
                <span class="flex items-center gap-1"><svg class="w-3 h-3" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 8c-1.657 0-3 .895-3 2s1.343 2 3 2 3 .895 3 2-1.343 2-3 2m0-8c1.11 0 2.08.402 2.599 1M12 8V7m0 1v8m0 0v1m0-1c-1.11 0-2.08-.402-2.599-1M21 12a9 9 0 11-18 0 9 9 0 0118 0z"></path></svg> Impact: Moyen</span>
             </div>
          </div>
          
          <div class="flex items-center gap-2 w-full md:w-auto mt-2 md:mt-0">
             <button class="btn-outline text-xs py-1.5">Acquitter</button>
          </div>
       </div>

         <!-- Alert Item: Info -->
       <div class="bg-white rounded-xl shadow-sm border border-gray-100 p-4 flex flex-col md:flex-row items-start md:items-center gap-4 hover:shadow-md transition-shadow relative overflow-hidden opacity-75">
          <div class="absolute left-0 top-0 bottom-0 w-1 bg-blue-400"></div>
          
          <div class="flex-shrink-0 bg-blue-50 p-3 rounded-full text-blue-500">
             <svg class="w-6 h-6" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M13 16h-1v-4h-1m1-4h.01M21 12a9 9 0 11-18 0 9 9 0 0118 0z"></path></svg>
          </div>
          
          <div class="flex-1 min-w-0">
             <div class="flex items-center gap-2 mb-1">
                <h3 class="text-sm font-bold text-gray-900">Mise à jour planifiée</h3>
                <span class="bg-blue-100 text-blue-700 text-[10px] font-bold px-2 py-0.5 rounded-full uppercase tracking-wide">Info</span>
                <span class="text-xs text-gray-400">• Hier</span>
             </div>
             <p class="text-sm text-gray-600 mb-1">Maintenance des serveurs de backup prévue ce soir à 22h00.</p>
          </div>
          
          <div class="flex items-center gap-2 w-full md:w-auto mt-2 md:mt-0">
              <span class="text-xs text-gray-400">Lu par Admin</span>
          </div>
       </div>

    </div>
  </div>
</template>

<script setup>
// Mock data implementation for Alerts
</script>

