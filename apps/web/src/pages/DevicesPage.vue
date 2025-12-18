<template>
  <div class="space-y-6">
    <!-- Header -->
    <div class="flex justify-between items-center">
      <div>
        <h1 class="text-2xl font-bold text-gray-900 flex items-center gap-3">
          💻 Gestion des Équipements
        </h1>
      </div>
      <button class="btn-primary flex items-center gap-2">
        <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 4v16m8-8H4"></path></svg>
        Ajouter Device
      </button>
    </div>

    <!-- Filters Bar -->
    <div class="bg-white rounded-xl shadow-sm border border-gray-100 p-4">
      <div class="flex flex-wrap items-center gap-4">
        <!-- Search -->
        <div class="relative flex-1 min-w-[240px]">
          <div class="absolute inset-y-0 left-0 pl-3 flex items-center pointer-events-none">
            <svg class="h-5 w-5 text-gray-400" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M21 21l-6-6m2-5a7 7 0 11-14 0 7 7 0 0114 0z"></path></svg>
          </div>
          <input 
            type="text" 
            class="block w-full pl-10 pr-3 py-2 border border-gray-200 rounded-lg leading-5 bg-gray-50 placeholder-gray-400 focus:outline-none focus:bg-white focus:ring-1 focus:ring-nera-500 focus:border-nera-500 sm:text-sm transition-colors" 
            placeholder="Rechercher..."
          >
        </div>

        <!-- Dropdowns -->
        <div class="flex gap-4">
          <div class="flex items-center gap-2">
            <span class="text-sm font-medium text-gray-600">Département:</span>
            <select class="form-select text-sm border-gray-200 rounded-lg focus:ring-nera-500 focus:border-nera-500">
              <option>Tous</option>
              <option>Tech</option>
              <option>Finance</option>
              <option>Créa</option>
              <option>RH</option>
              <option>Direction</option>
            </select>
          </div>

          <div class="flex items-center gap-2">
            <span class="text-sm font-medium text-gray-600">Statut:</span>
             <select class="form-select text-sm border-gray-200 rounded-lg focus:ring-nera-500 focus:border-nera-500">
              <option>Tous</option>
              <option>Online</option>
              <option>Idle</option>
              <option>Offline</option>
              <option>Alert</option>
            </select>
          </div>
          
           <div class="flex items-center gap-2">
            <span class="text-sm font-medium text-gray-600">Profil:</span>
             <select class="form-select text-sm border-gray-200 rounded-lg focus:ring-nera-500 focus:border-nera-500">
              <option>Tous</option>
              <option>Dev</option>
              <option>Compta</option>
              <option>Design</option>
            </select>
          </div>

           <div class="flex items-center gap-2">
            <span class="text-sm font-medium text-gray-600">Score:</span>
             <select class="form-select text-sm border-gray-200 rounded-lg focus:ring-nera-500 focus:border-nera-500">
              <option>Tous</option>
              <option>A</option>
              <option>B</option>
              <option>C</option>
              <option>D</option>
            </select>
          </div>
        </div>
      </div>
    </div>

    <!-- Table -->
    <div class="bg-white rounded-xl shadow-sm border border-gray-100 overflow-hidden">
      <div class="overflow-x-auto">
        <table class="min-w-full divide-y divide-gray-200">
          <thead class="bg-gray-50">
            <tr>
              <th scope="col" class="px-6 py-3 text-left">
                <input type="checkbox" class="rounded border-gray-300 text-nera-600 focus:ring-nera-500">
              </th>
              <th scope="col" class="px-6 py-3 text-left text-xs font-semibold text-gray-500 uppercase tracking-wider">Device</th>
              <th scope="col" class="px-6 py-3 text-left text-xs font-semibold text-gray-500 uppercase tracking-wider">Utilisat.</th>
              <th scope="col" class="px-6 py-3 text-left text-xs font-semibold text-gray-500 uppercase tracking-wider">Département</th>
              <th scope="col" class="px-6 py-3 text-left text-xs font-semibold text-gray-500 uppercase tracking-wider">Profil</th>
              <th scope="col" class="px-6 py-3 text-left text-xs font-semibold text-gray-500 uppercase tracking-wider">Score</th>
              <th scope="col" class="px-6 py-3 text-left text-xs font-semibold text-gray-500 uppercase tracking-wider">Conso</th>
            <th scope="col" class="px-6 py-3 text-left text-xs font-semibold text-gray-500 uppercase tracking-wider">Statut</th>
              <th scope="col" class="px-6 py-3 text-right text-xs font-semibold text-gray-500 uppercase tracking-wider">Actions</th>
            </tr>
          </thead>
          <tbody class="bg-white divide-y divide-gray-200">
            <tr v-for="device in devices" :key="device.id" class="hover:bg-gray-50 transition-colors">
              <td class="px-6 py-4 whitespace-nowrap">
                <input type="checkbox" class="rounded border-gray-300 text-nera-600 focus:ring-nera-500">
              </td>
              <td class="px-6 py-4 whitespace-nowrap">
                <div class="text-sm font-medium text-gray-900">{{ device.name }}</div>
              </td>
              <td class="px-6 py-4 whitespace-nowrap">
                <div class="text-sm text-gray-700">{{ device.user }}</div>
              </td>
              <td class="px-6 py-4 whitespace-nowrap">
                 <span class="inline-flex items-center px-2.5 py-0.5 rounded-full text-xs font-medium bg-gray-100 text-gray-800">
                  {{ device.dept }}
                </span>
              </td>
              <td class="px-6 py-4 whitespace-nowrap text-sm text-gray-500">
                {{ device.profile }}
              </td>
              <td class="px-6 py-4 whitespace-nowrap">
                <div class="flex items-center">
                  <span class="text-sm font-bold w-12" :class="getScoreColor(device.scoreClass)">{{ device.score }}</span>
                  <span class="text-xs text-gray-400">({{ device.scoreVal }})</span>
                </div>
              </td>
              <td class="px-6 py-4 whitespace-nowrap text-sm text-gray-700 font-mono">
                {{ device.power }}W
              </td>
              <td class="px-6 py-4 whitespace-nowrap">
                <span class="inline-flex items-center px-2 py-1 rounded-full text-xs font-medium" :class="getStatusClass(device.status)">
                  <span class="w-2 h-2 mr-1.5 rounded-full" :class="getStatusDot(device.status)"></span>
                  {{ device.status }}
                </span>
              </td>
              <td class="px-6 py-4 whitespace-nowrap text-right text-sm font-medium">
                <router-link :to="`/devices/${device.id}`" class="text-nera-600 hover:text-nera-900 font-semibold">
                  Voir détails
                </router-link>
              </td>
            </tr>
          </tbody>
        </table>
      </div>

      <!-- Pagination -->
      <div class="px-6 py-4 bg-gray-50 border-t border-gray-200 flex items-center justify-between">
        <div class="text-sm text-gray-700">
          Affichage <span class="font-medium">1</span> à <span class="font-medium">10</span> sur <span class="font-medium">52</span> devices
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

    <!-- Footer Summary -->
    <div class="grid grid-cols-1 md:grid-cols-4 gap-4">
      <div class="bg-gray-800 rounded-xl p-4 text-white shadow-lg">
        <h3 class="text-gray-400 text-xs uppercase tracking-wider font-semibold">Total</h3>
        <p class="text-2xl font-bold mt-1">52 Devices</p>
        <p class="text-xs text-gray-400 mt-2">Total parc</p>
      </div>

       <div class="bg-white rounded-xl p-4 border border-gray-200 shadow-sm">
        <h3 class="text-gray-500 text-xs uppercase tracking-wider font-semibold">En ligne</h3>
        <div class="flex justify-between items-end">
           <p class="text-2xl font-bold text-gray-900 mt-1">45</p>
           <span class="text-green-600 bg-green-50 px-2 py-0.5 rounded text-xs font-bold">87%</span>
        </div>
      </div>

       <div class="bg-white rounded-xl p-4 border border-gray-200 shadow-sm">
        <h3 class="text-gray-500 text-xs uppercase tracking-wider font-semibold">En alerte</h3>
        <div class="flex justify-between items-end">
           <p class="text-2xl font-bold text-gray-900 mt-1">5</p>
           <span class="text-red-600 bg-red-50 px-2 py-0.5 rounded text-xs font-bold">10%</span>
        </div>
      </div>

       <div class="bg-white rounded-xl p-4 border border-gray-200 shadow-sm">
        <h3 class="text-gray-500 text-xs uppercase tracking-wider font-semibold">Score Moyen</h3>
        <div class="flex justify-between items-end">
           <p class="text-2xl font-bold text-nera-600 mt-1">B</p>
           <span class="text-gray-500 text-xs">(72/100)</span>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
const devices = [
  { id: 1, name: 'PC-DEV-001', user: 'Julie P.', dept: 'Tech', profile: 'Dev', score: 'A', scoreClass: 'A', scoreVal: 92, power: 32, status: 'On' },
  { id: 2, name: 'PC-DEV-002', user: 'Marc L.', dept: 'Tech', profile: 'Dev', score: 'B+', scoreClass: 'B+', scoreVal: 78, power: 45, status: 'On' },
  { id: 3, name: 'PC-DEV-003', user: 'Pierre K.', dept: 'Tech', profile: 'Dev', score: 'B', scoreClass: 'B', scoreVal: 71, power: 68, status: 'Idle' },
  { id: 4, name: 'PC-COMPTA-01', user: 'Sarah M.', dept: 'Finance', profile: 'Compta', score: 'B+', scoreClass: 'B+', scoreVal: 80, power: 28, status: 'On' },
  { id: 5, name: 'PC-COMPTA-02', user: 'Jean D.', dept: 'Finance', profile: 'Compta', score: 'C', scoreClass: 'C', scoreVal: 55, power: 52, status: 'Off' },
  { id: 6, name: 'PC-DESIGN-01', user: 'Emma R.', dept: 'Créa', profile: 'Design', score: 'A-', scoreClass: 'A', scoreVal: 85, power: 95, status: 'On' },
  { id: 7, name: 'PC-RH-001', user: 'Léa T.', dept: 'RH', profile: 'Admin', score: 'B+', scoreClass: 'B+', scoreVal: 82, power: 25, status: 'On' },
  { id: 8, name: 'PC-DIR-001', user: 'Sophie M.', dept: 'Direction', profile: 'Manager', score: 'B', scoreClass: 'B', scoreVal: 74, power: 35, status: 'Idle' },
  { id: 9, name: 'PC-DEV-042', user: 'Alex C.', dept: 'Tech', profile: 'Dev', score: 'D', scoreClass: 'D', scoreVal: 35, power: 180, status: 'Alrt' },
  { id: 10, name: 'SRV-BACKUP', user: '-', dept: 'IT', profile: 'Server', score: 'B-', scoreClass: 'B', scoreVal: 65, power: 250, status: 'On' },
]

const getScoreColor = (grade) => {
  if (grade.startsWith('A')) return 'text-green-600'
  if (grade.startsWith('B')) return 'text-emerald-500'
  if (grade.startsWith('C')) return 'text-yellow-500'
  if (grade.startsWith('D')) return 'text-red-500'
  return 'text-gray-500'
}

const getStatusClass = (status) => {
  if (status === 'On') return 'bg-green-50 text-green-700'
  if (status === 'Idle') return 'bg-yellow-50 text-yellow-700'
  if (status === 'Off') return 'bg-gray-100 text-gray-600'
  if (status === 'Alrt') return 'bg-red-50 text-red-700'
  return 'bg-gray-50 text-gray-700'
}

const getStatusDot = (status) => {
  if (status === 'On') return 'bg-green-500'
  if (status === 'Idle') return 'bg-yellow-500'
  if (status === 'Off') return 'bg-gray-400'
  if (status === 'Alrt') return 'bg-red-500'
  return 'bg-gray-400'
}
</script>

