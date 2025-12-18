<template>
  <div class="space-y-6">
    <!-- Header with Actions -->
    <div class="flex flex-col md:flex-row md:items-center justify-between gap-4">
      <div>
        <h1 class="text-2xl font-bold text-gray-900 flex items-center gap-3">
          📊 Analytics & Insights
        </h1>
      </div>
      <div class="flex items-center gap-3">
         <div class="relative">
            <select class="appearance-none bg-white border border-gray-200 text-gray-700 py-2 pl-4 pr-8 rounded-xl text-sm font-medium focus:outline-none focus:ring-2 focus:ring-nera-500/20 focus:border-nera-500">
               <option>Décembre 2025</option>
               <option>Novembre 2025</option>
               <option>Octobre 2025</option>
            </select>
            <div class="pointer-events-none absolute inset-y-0 right-0 flex items-center px-2 text-gray-500">
               <svg class="h-4 w-4" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 9l-7 7-7-7"></path></svg>
            </div>
         </div>
         <button class="btn-outline flex items-center gap-2">
            <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4 16v1a3 3 0 003 3h10a3 3 0 003-3v-1m-4-4l-4 4m0 0l-4-4m4 4V4"></path></svg>
            Exporter
         </button>
      </div>
    </div>

    <!-- Tabs -->
    <div class="border-b border-gray-200">
       <nav class="-mb-px flex space-x-8">
          <a href="#" class="border-nera-500 text-nera-600 whitespace-nowrap py-4 px-1 border-b-2 font-medium text-sm">Vue Globale</a>
          <a href="#" class="border-transparent text-gray-500 hover:text-gray-700 hover:border-gray-300 whitespace-nowrap py-4 px-1 border-b-2 font-medium text-sm">Tendances</a>
          <a href="#" class="border-transparent text-gray-500 hover:text-gray-700 hover:border-gray-300 whitespace-nowrap py-4 px-1 border-b-2 font-medium text-sm">Comparaison</a>
          <a href="#" class="border-transparent text-gray-500 hover:text-gray-700 hover:border-gray-300 whitespace-nowrap py-4 px-1 border-b-2 font-medium text-sm">Prédictions</a>
       </nav>
    </div>

    <!-- Evolution Chart (Mock using standard HTML/CSS for visual representation) -->
    <div class="bg-white rounded-2xl p-6 shadow-sm border border-gray-100">
       <div class="flex justify-between items-center mb-6">
          <h2 class="text-sm font-bold text-gray-500 uppercase tracking-wider">📈 ÉVOLUTION CONSOMMATION & ECO-SCORE</h2>
          <div class="flex items-center gap-4 text-xs font-medium">
             <div class="flex items-center gap-2"><span class="w-3 h-1 bg-emerald-500 rounded-full"></span> Consommation (kWh)</div>
             <div class="flex items-center gap-2"><span class="w-3 h-1 bg-blue-500 rounded-full"></span> Eco-Score</div>
          </div>
       </div>
       
       <div class="relative h-64 w-full">
           <!-- Y-Axis Labels Left -->
           <div class="absolute left-0 top-0 bottom-6 flex flex-col justify-between text-xs text-gray-400">
              <span>1000</span>
              <span>800</span>
              <span>600</span>
              <span>400</span>
              <span>200</span>
              <span>0</span>
           </div>
           
             <!-- Y-Axis Labels Right -->
           <div class="absolute right-0 top-0 bottom-6 flex flex-col justify-between text-xs text-gray-400">
              <span>100</span>
              <span>80</span>
              <span>60</span>
              <span>40</span>
              <span>20</span>
              <span>0</span>
           </div>

           <!-- Chart Area (Simplified Visual Mock) -->
           <div class="absolute left-10 right-10 top-2 bottom-6 flex items-end justify-between px-2">
               <!-- Bars for Consumption, Points/Line for Score (Approximated with divs) -->
               <div v-for="(val, i) in [60, 65, 55, 70, 75, 45, 40, 35, 50, 65, 80, 85]" :key="i" class="w-full mx-1 bg-emerald-50 hover:bg-emerald-100 rounded-t-sm relative group h-full flex items-end">
                   <div class="w-full bg-emerald-500/20 rounded-t" :style="`height: ${val}%`"></div>
                   
                   <!-- Mock Line Point -->
                   <div class="absolute w-2 h-2 bg-blue-500 rounded-full border-2 border-white shadow-sm left-1/2 transform -translate-x-1/2 z-10" :style="`bottom: ${40 + (i * 3)}%`"></div>
               </div>
           </div>

           <!-- X-Axis Labels -->
           <div class="absolute left-10 right-10 bottom-0 flex justify-between text-xs text-gray-500 font-medium">
              <span>Jan</span><span>Fév</span><span>Mar</span><span>Avr</span><span>Mai</span><span>Jun</span>
              <span>Jul</span><span>Aoû</span><span>Sep</span><span>Oct</span><span>Nov</span><span>Déc</span>
           </div>
       </div>
    </div>

    <!-- Distribution Grids -->
    <div class="grid grid-cols-1 lg:grid-cols-2 gap-6">
       <!-- By Department -->
       <div class="bg-white rounded-2xl p-6 shadow-sm border border-gray-100">
          <h2 class="text-sm font-bold text-gray-500 uppercase tracking-wider mb-6">🏢 RÉPARTITION PAR DÉPARTEMENT</h2>
          
          <div class="space-y-4">
             <div class="group">
                <div class="flex justify-between text-sm mb-1">
                   <span class="font-medium text-gray-700">Tech</span>
                   <span class="font-bold text-gray-900">45%</span>
                </div>
                <div class="w-full bg-gray-100 rounded-full h-2.5">
                   <div class="bg-nera-600 h-2.5 rounded-full" style="width: 45%"></div>
                </div>
             </div>
             
             <div class="group">
                <div class="flex justify-between text-sm mb-1">
                   <span class="font-medium text-gray-700">Finance</span>
                   <span class="font-bold text-gray-900">22%</span>
                </div>
                <div class="w-full bg-gray-100 rounded-full h-2.5">
                   <div class="bg-nera-500 h-2.5 rounded-full" style="width: 22%"></div>
                </div>
             </div>

             <div class="group">
                <div class="flex justify-between text-sm mb-1">
                   <span class="font-medium text-gray-700">Créa</span>
                   <span class="font-bold text-gray-900">18%</span>
                </div>
                <div class="w-full bg-gray-100 rounded-full h-2.5">
                   <div class="bg-nera-400 h-2.5 rounded-full" style="width: 18%"></div>
                </div>
             </div>

              <div class="group">
                <div class="flex justify-between text-sm mb-1">
                   <span class="font-medium text-gray-700">RH</span>
                   <span class="font-bold text-gray-900">10%</span>
                </div>
                <div class="w-full bg-gray-100 rounded-full h-2.5">
                   <div class="bg-nera-300 h-2.5 rounded-full" style="width: 10%"></div>
                </div>
             </div>
             
             <div class="group">
                <div class="flex justify-between text-sm mb-1">
                   <span class="font-medium text-gray-700">Direction</span>
                   <span class="font-bold text-gray-900">5%</span>
                </div>
                <div class="w-full bg-gray-100 rounded-full h-2.5">
                   <div class="bg-nera-300 h-2.5 rounded-full" style="width: 5%"></div>
                </div>
             </div>
          </div>
          
          <button class="mt-6 text-sm text-nera-600 font-medium hover:text-nera-700">
             Voir détail par département →
          </button>
       </div>

       <!-- By Profile -->
       <div class="bg-white rounded-2xl p-6 shadow-sm border border-gray-100">
          <h2 class="text-sm font-bold text-gray-500 uppercase tracking-wider mb-6">👤 RÉPARTITION PAR PROFIL MÉTIER</h2>
          
           <div class="space-y-4">
             <div class="group">
                <div class="flex justify-between text-sm mb-1">
                   <span class="font-medium text-gray-700">Développeur</span>
                   <span class="font-bold text-gray-900">38%</span>
                </div>
                <div class="w-full bg-gray-100 rounded-full h-2.5">
                   <div class="bg-indigo-600 h-2.5 rounded-full" style="width: 38%"></div>
                </div>
             </div>
             
             <div class="group">
                <div class="flex justify-between text-sm mb-1">
                   <span class="font-medium text-gray-700">Designer</span>
                   <span class="font-bold text-gray-900">20%</span>
                </div>
                <div class="w-full bg-gray-100 rounded-full h-2.5">
                   <div class="bg-indigo-500 h-2.5 rounded-full" style="width: 20%"></div>
                </div>
             </div>

             <div class="group">
                <div class="flex justify-between text-sm mb-1">
                   <span class="font-medium text-gray-700">Comptable</span>
                   <span class="font-bold text-gray-900">17%</span>
                </div>
                <div class="w-full bg-gray-100 rounded-full h-2.5">
                   <div class="bg-indigo-400 h-2.5 rounded-full" style="width: 17%"></div>
                </div>
             </div>

              <div class="group">
                <div class="flex justify-between text-sm mb-1">
                   <span class="font-medium text-gray-700">Admin</span>
                   <span class="font-bold text-gray-900">15%</span>
                </div>
                <div class="w-full bg-gray-100 rounded-full h-2.5">
                   <div class="bg-indigo-300 h-2.5 rounded-full" style="width: 15%"></div>
                </div>
             </div>

             <div class="group">
                <div class="flex justify-between text-sm mb-1">
                   <span class="font-medium text-gray-700">Manager</span>
                   <span class="font-bold text-gray-900">10%</span>
                </div>
                <div class="w-full bg-gray-100 rounded-full h-2.5">
                   <div class="bg-indigo-300 h-2.5 rounded-full" style="width: 10%"></div>
                </div>
             </div>
          </div>
          
          <button class="mt-6 text-sm text-indigo-600 font-medium hover:text-indigo-700">
             Comparer aux benchmarks →
          </button>
       </div>
    </div>
    
     <!-- Bottom Row: Anomalies & Impact -->
    <div class="grid grid-cols-1 lg:grid-cols-2 gap-6">
       <!-- Anomalies -->
       <div class="bg-white rounded-2xl p-6 shadow-sm border border-gray-100">
           <div class="flex justify-between items-start mb-6">
             <h2 class="text-sm font-bold text-gray-500 uppercase tracking-wider">⚡ PICS DE CONSOMMATION (Anomalies)</h2>
             <span class="bg-red-50 text-red-600 text-xs font-bold px-2 py-1 rounded-full">8 détectés</span>
           </div>

           <div class="overflow-hidden rounded-xl border border-gray-100">
              <table class="min-w-full text-sm">
                 <thead class="bg-gray-50">
                    <tr>
                       <th class="px-4 py-2 text-left font-medium text-gray-500">Date</th>
                       <th class="px-4 py-2 text-left font-medium text-gray-500">Device</th>
                       <th class="px-4 py-2 text-right font-medium text-gray-500">Écart</th>
                    </tr>
                 </thead>
                 <tbody class="divide-y divide-gray-100">
                    <tr class="hover:bg-gray-50">
                       <td class="px-4 py-3 text-gray-600">05/12 14h</td>
                       <td class="px-4 py-3 font-medium text-gray-900">PC-DEV-042</td>
                       <td class="px-4 py-3 text-right text-red-600 font-bold">+180%</td>
                    </tr>
                     <tr class="hover:bg-gray-50">
                       <td class="px-4 py-3 text-gray-600">08/12 10h</td>
                       <td class="px-4 py-3 font-medium text-gray-900">SRV-BACKUP</td>
                       <td class="px-4 py-3 text-right text-red-600 font-bold">+95%</td>
                    </tr>
                     <tr class="hover:bg-gray-50">
                       <td class="px-4 py-3 text-gray-600">10/12 16h</td>
                       <td class="px-4 py-3 font-medium text-gray-900">PC-DES-01</td>
                       <td class="px-4 py-3 text-right text-red-600 font-bold">+65%</td>
                    </tr>
                 </tbody>
              </table>
           </div>
           
           <button class="w-full mt-4 btn-outline text-xs">
              Analyser toutes les anomalies
           </button>
       </div>

       <!-- Environmental Impact -->
        <div class="bg-gradient-to-br from-emerald-500 to-teal-600 rounded-2xl p-6 shadow-lg text-white">
           <h2 class="text-sm font-bold text-emerald-100 uppercase tracking-wider mb-6">🌍 IMPACT ENVIRONNEMENTAL</h2>
           
           <div class="grid grid-cols-2 gap-4 mb-6">
              <div class="bg-white/10 rounded-xl p-4 backdrop-blur-sm">
                 <p class="text-xs text-emerald-100 mb-1">CO2 émis ce mois</p>
                 <p class="text-3xl font-bold">44 kg</p>
              </div>
               <div class="bg-white/10 rounded-xl p-4 backdrop-blur-sm">
                 <p class="text-xs text-emerald-100 mb-1">CO2 évité (actions)</p>
                 <p class="text-3xl font-bold text-emerald-200">12 kg</p>
              </div>
           </div>
           
           <div class="space-y-3">
              <p class="text-sm font-medium text-emerald-100 border-b border-white/10 pb-2">Équivalents :</p>
              <div class="flex items-center gap-3">
                 <span class="text-xl">🚗</span>
                 <p class="text-sm">175 km en voiture thermique</p>
              </div>
              <div class="flex items-center gap-3">
                 <span class="text-xl">🌳</span>
                 <p class="text-sm">2 arbres/an pour compenser</p>
              </div>
               <div class="flex items-center gap-3">
                 <span class="text-xl">💡</span>
                 <p class="text-sm">880 heures d'ampoule LED</p>
              </div>
           </div>

           <div class="mt-6 pt-4 border-t border-white/20 flex justify-between items-center text-sm">
              <span class="flex items-center gap-1 font-bold text-emerald-100">
                 <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M13 7h8m0 0v8m0-8l-8 8-4-4-6 6"></path></svg>
                 6 mois de baisse consécutive !
              </span>
              <button class="text-white hover:text-emerald-100 underline decoration-white/30 hover:decoration-emerald-100 text-xs">
                 Détail empreinte
              </button>
           </div>
       </div>
    </div>
  </div>
</template>

<script setup>
// Mock data implementation for Analytics
</script>

