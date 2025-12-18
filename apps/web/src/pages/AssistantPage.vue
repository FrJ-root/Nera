<template>
  <div class="space-y-6 animate-fade-in">
    <!-- Header Moderne -->
    <div class="relative overflow-hidden rounded-2xl bg-gradient-to-br from-[#0A1628] via-[#0F2A44] to-[#1A365D] p-8 shadow-2xl border border-cyan-500/20">
      <!-- Neural Network Background -->
      <div class="absolute inset-0 opacity-10">
        <svg class="w-full h-full" xmlns="http://www.w3.org/2000/svg">
          <defs>
            <linearGradient id="headerGradient" x1="0%" y1="0%" x2="100%" y2="100%">
              <stop offset="0%" style="stop-color:#06b6d4;stop-opacity:0.3" />
              <stop offset="100%" style="stop-color:#4A90E2;stop-opacity:0.5" />
            </linearGradient>
          </defs>
          <circle cx="50" cy="30" r="2" fill="#06b6d4" opacity="0.6" class="animate-pulse" />
          <circle cx="150" cy="50" r="2" fill="#4A90E2" opacity="0.6" class="animate-pulse" style="animation-delay: 0.5s" />
          <circle cx="250" cy="40" r="2" fill="#10b981" opacity="0.6" class="animate-pulse" style="animation-delay: 1s" />
          <line x1="50" y1="30" x2="150" y2="50" stroke="url(#headerGradient)" stroke-width="1" class="animate-pulse" />
          <line x1="150" y1="50" x2="250" y2="40" stroke="url(#headerGradient)" stroke-width="1" class="animate-pulse" style="animation-delay: 0.5s" />
        </svg>
      </div>

      <div class="relative flex items-center justify-between">
        <div class="flex items-center gap-4">
          <!-- AI Logo Animé -->
          <div class="relative">
            <div class="w-16 h-16 rounded-2xl bg-gradient-to-br from-cyan-400 via-blue-500 to-purple-600 flex items-center justify-center shadow-2xl shadow-cyan-500/50 animate-glow">
              <svg class="w-8 h-8 text-white animate-pulse" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9.663 17h4.673M12 3v1m6.364 1.636l-.707.707M21 12h-1M4 12H3m3.343-5.657l-.707-.707m2.828 9.9a5 5 0 117.072 0l-.548.547A3.374 3.374 0 0014 18.469V19a2 2 0 11-4 0v-.531c0-.895-.356-1.754-.988-2.386l-.548-.547z"></path>
              </svg>
            </div>
            <div class="absolute -top-1 -right-1 w-5 h-5 bg-green-400 rounded-full border-2 border-[#0F2A44] animate-pulse flex items-center justify-center">
              <span class="w-2 h-2 bg-white rounded-full"></span>
            </div>
          </div>

          <div>
            <h1 class="text-3xl font-black text-transparent bg-clip-text bg-gradient-to-r from-cyan-400 via-blue-400 to-purple-400">
              Assistant NERA
            </h1>
            <p class="text-cyan-300/70 text-sm font-medium mt-1">
              Powered by Advanced AI • Version 2.0
            </p>
          </div>
        </div>

        <!-- Stats -->
        <div class="hidden md:flex gap-6">
          <div class="text-center">
            <div class="text-2xl font-bold text-cyan-400">24/7</div>
            <div class="text-xs text-cyan-300/60">Disponible</div>
          </div>
          <div class="text-center">
            <div class="text-2xl font-bold text-blue-400">99.9%</div>
            <div class="text-xs text-cyan-300/60">Précision</div>
          </div>
          <div class="text-center">
            <div class="text-2xl font-bold text-purple-400">1.2s</div>
            <div class="text-xs text-cyan-300/60">Réponse moy.</div>
          </div>
        </div>
      </div>
    </div>

    <!-- Chat Container (Ancien Design) -->
    <div class="flex flex-col h-[calc(100vh-20rem)] bg-white rounded-2xl shadow-sm border border-gray-100 overflow-hidden">
      <!-- Chat Header -->
      <div class="bg-white border-b border-gray-100 p-4 flex justify-between items-center">
        <div class="flex items-center gap-3">
          <div class="w-10 h-10 rounded-full bg-gradient-to-br from-nera-500 to-emerald-600 flex items-center justify-center text-white shadow-lg">
            <svg class="w-6 h-6" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9.75 17L9 20l-1 1h8l-1-1-.75-3M3 13h18M5 17h14a2 2 0 002-2V5a2 2 0 00-2-2H5a2 2 0 00-2 2v10a2 2 0 002 2z"></path></svg>
          </div>
          <div>
            <h2 class="text-lg font-bold text-gray-900">Assistant NERA</h2>
            <p class="text-xs text-green-600 flex items-center gap-1 font-medium">
              <span class="w-2 h-2 bg-green-500 rounded-full animate-pulse"></span>
              En ligne
            </p>
          </div>
        </div>
        <div class="flex gap-2">
          <button class="p-2 text-gray-400 hover:text-gray-600 hover:bg-gray-50 rounded-lg transition-colors">
            <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M18 12H6"></path></svg>
          </button>
          <button class="p-2 text-gray-400 hover:text-gray-600 hover:bg-gray-50 rounded-lg transition-colors">
            <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4 8V4m0 0h4M4 4l5 5m11-1V4m0 0h-4m4 0l-5 5M4 16v4m0 0h4m-4 0l5-5m11 5l-5-5m5 5v-4m0 4h-4"></path></svg>
          </button>
          <button class="p-2 text-gray-400 hover:text-red-500 hover:bg-red-50 rounded-lg transition-colors">
            <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M6 18L18 6M6 6l12 12"></path></svg>
          </button>
        </div>
      </div>

      <!-- Chat Messages Area -->
      <div class="flex-1 overflow-y-auto p-6 space-y-6 bg-gray-50/50 scroll-smooth" ref="messagesContainer">
        <div v-for="(msg, index) in messages" :key="index" :class="['flex', msg.sender === 'user' ? 'justify-end' : 'justify-start']">
          
          <!-- Bot Avatar -->
          <div v-if="msg.sender === 'bot'" class="w-8 h-8 rounded-full bg-gradient-to-br from-nera-500 to-emerald-600 flex-shrink-0 flex items-center justify-center text-white text-xs mr-3 mt-1 shadow-sm">
            🤖
          </div>

          <!-- Message Bubble -->
          <div :class="['max-w-[80%] rounded-2xl p-4 shadow-sm text-sm', msg.sender === 'user' ? 'bg-nera-600 text-white rounded-br-none' : 'bg-white text-gray-800 border border-gray-100 rounded-bl-none']">
            
            <!-- Text Content -->
            <div v-if="msg.text" class="whitespace-pre-line leading-relaxed">{{ msg.text }}</div>

            <!-- Rich Content: Table -->
            <div v-if="msg.table" class="mt-4 overflow-hidden rounded-xl border border-gray-200">
              <table class="min-w-full text-xs">
                <thead class="bg-gray-50">
                  <tr>
                    <th v-for="header in msg.table.headers" :key="header" class="px-4 py-2 text-left font-semibold text-gray-500">{{ header }}</th>
                  </tr>
                </thead>
                <tbody class="divide-y divide-gray-100 bg-white">
                  <tr v-for="(row, i) in msg.table.rows" :key="i">
                    <td v-for="(cell, j) in row" :key="j" class="px-4 py-2" :class="{'text-red-600 font-bold': cell.includes('⚠️') || cell.includes('+'), 'font-medium text-gray-900': j === 0}">{{ cell }}</td>
                  </tr>
                </tbody>
              </table>
            </div>

            <!-- Rich Content: Suggestions List -->
            <div v-if="msg.suggestions" class="mt-4 space-y-2">
              <p class="font-bold text-gray-900 mb-2">🔍 Causes probables :</p>
              <ul class="list-none space-y-2">
                <li v-for="(item, i) in msg.suggestions" :key="i" class="flex gap-2 items-start">
                  <span class="text-nera-500 font-bold">{{ i + 1 }}.</span>
                  <span class="text-gray-600">{{ item }}</span>
                </li>
              </ul>
            </div>

            <!-- Rich Content: Recommendations List -->
            <div v-if="msg.recommendations" class="mt-4 bg-emerald-50 rounded-xl p-3 border border-emerald-100">
              <p class="font-bold text-emerald-800 mb-2 flex items-center gap-2">💡 Recommandations :</p>
              <ul class="space-y-1">
                <li v-for="(rec, i) in msg.recommendations" :key="i" class="flex items-center gap-2 text-emerald-700">
                  <span class="w-1.5 h-1.5 rounded-full bg-emerald-500"></span>
                  {{ rec }}
                </li>
              </ul>
            </div>

            <!-- Rich Content: Actions -->
            <div v-if="msg.actions" class="mt-4 flex flex-wrap gap-2">
              <button v-for="action in msg.actions" :key="action.label" @click="handleAction(action)" class="btn-outline text-xs py-1.5 px-3 bg-white hover:bg-gray-50 flex items-center gap-2">
                {{ action.label }}
              </button>
            </div>
          </div>
        </div>
        
        <!-- Typing Indicator -->
        <div v-if="isTyping" class="flex justify-start">
          <div class="w-8 h-8 rounded-full bg-gradient-to-br from-nera-500 to-emerald-600 flex-shrink-0 flex items-center justify-center text-white text-xs mr-3 mt-1 shadow-sm">🤖</div>
          <div class="bg-white rounded-2xl rounded-bl-none p-4 shadow-sm border border-gray-100 flex gap-1">
            <span class="w-2 h-2 bg-gray-400 rounded-full animate-bounce"></span>
            <span class="w-2 h-2 bg-gray-400 rounded-full animate-bounce delay-100"></span>
            <span class="w-2 h-2 bg-gray-400 rounded-full animate-bounce delay-200"></span>
          </div>
        </div>
      </div>

      <!-- Input Area -->
      <div class="bg-white border-t border-gray-100 p-4">
        <div class="flex items-center gap-2 bg-gray-50 rounded-xl p-2 border border-gray-200 focus-within:ring-2 focus-within:ring-nera-500/20 focus-within:border-nera-500 transition-all">
          <button class="p-2 text-gray-400 hover:text-gray-600 transition-colors">
            <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15.172 7l-6.586 6.586a2 2 0 102.828 2.828l6.414-6.586a4 4 0 00-5.656-5.656l-6.415 6.585a6 6 0 108.486 8.486L20.5 13"></path></svg>
          </button>
          <input 
            v-model="inputMessage" 
            @keyup.enter="sendMessage"
            type="text" 
            placeholder="Posez votre question sur votre empreinte énergétique..." 
            class="flex-1 bg-transparent border-none focus:ring-0 text-sm py-2 px-2 text-gray-900 placeholder-gray-400"
          >
          <button @click="sendMessage" :disabled="!inputMessage.trim()" class="p-2 bg-nera-600 text-white rounded-lg hover:bg-nera-700 disabled:opacity-50 disabled:cursor-not-allowed transition-colors shadow-sm">
            <svg class="w-5 h-5 transform rotate-90" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 19l9 2-9-18-9 18 9-2zm0 0v-8"></path></svg>
          </button>
        </div>
        <div class="mt-2 text-center text-xs text-gray-400">
          NERA AI peut faire des erreurs. Vérifiez les informations importantes.
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted, nextTick } from 'vue'

const messagesContainer = ref(null)
const inputMessage = ref('')
const isTyping = ref(false)

const messages = ref([
  {
    sender: 'bot',
    text: 'Bonjour Sophie ! Je suis votre assistant NERA.\nComment puis-je vous aider à optimiser votre empreinte énergétique ?',
    actions: [
      { label: 'Analyser les alertes', value: 'analyze_alerts' },
      { label: 'Rapport du mois', value: 'monthly_report' },
      { label: 'Optimisations possibles', value: 'optimizations' }
    ]
  }
])

const scrollToBottom = async () => {
  await nextTick()
  if (messagesContainer.value) {
    messagesContainer.value.scrollTop = messagesContainer.value.scrollHeight
  }
}

const handleAction = (action) => {
  if (action.value === 'analyze_alerts') {
    inputMessage.value = 'Pourquoi le PC-DEV-042 consomme autant ?'
    sendMessage()
  } else {
    inputMessage.value = action.label
    sendMessage()
  }
}

const sendMessage = async () => {
  if (!inputMessage.value.trim()) return

  // User Message
  messages.value.push({
    sender: 'user',
    text: inputMessage.value
  })
  
  const userText = inputMessage.value.toLowerCase()
  inputMessage.value = ''
  scrollToBottom()

  // Simulate Bot Response
  isTyping.value = true
  setTimeout(async () => {
    isTyping.value = false
    
    if (userText.includes('pc-dev-042') || userText.includes('consomme autant')) {
      messages.value.push({
        sender: 'bot',
        text: "J'ai analysé le PC-DEV-042 (utilisateur: Alex C.). Voici mes findings:",
        table: {
          headers: ['Métrique', 'Actuel', 'Attendu', 'Écart'],
          rows: [
            ['Consommation', '180W', '65W', '+177% ⚠️'],
            ['CPU moyen', '92%', '40%', '+130%'],
            ['GPU', '85%', '20%', '+325%'],
            ['Heures actives', '14h/j', '8h/j', '+75%']
          ]
        },
        suggestions: [
          'Processus GPU intensif en continu (Rendu 3D ou Mining)',
          'PC jamais éteint (allumé 24/7 depuis 5 jours)',
          'Ventilateurs à 100% (possible problème thermique)'
        ],
        recommendations: [
          'Vérifier les processus avec l\'IT',
          'Planifier un redémarrage',
          'Envisager un nettoyage du système de refroidissement'
        ],
        text_after: 'Voulez-vous que je crée un ticket IT automatiquement ?',
        actions: [
          { label: '✅ Oui, créer ticket', value: 'create_ticket' },
          { label: 'Non merci', value: 'no_ticket' }
        ]
      })
    } else if (userText.includes('ticket') || userText.includes('oui')) {
      messages.value.push({
        sender: 'bot',
        text: "✅ Ticket IT #2025-1247 créé et assigné à l'équipe infrastructure.\n\n📊 Prévision facture Décembre 2025:",
        table: {
          headers: ['', 'Valeur'],
          rows: [
            ['Conso prévue', '892 kWh'],
            ['Coût estimé', '178 € (0.20€/kWh)'],
            ['vs Novembre', '+8% (+15 €)'],
            ['vs Objectif', '+12% au-dessus ⚠️']
          ]
        },
        recommendations: [
          'Économie possible: 89 kWh = 18 €',
          'Nouveau total: 803 kWh = 160 €'
        ],
        actions: [
          { label: '📥 Télécharger PDF', value: 'download_pdf' },
          { label: '📧 Envoyer par email', value: 'email_report' }
        ]
      })
    } else {
      messages.value.push({
        sender: 'bot',
        text: "Je n'ai pas compris votre demande. Essayez 'Pourquoi le PC-DEV-042 consomme autant ?' pour tester la démo."
      })
    }
    scrollToBottom()
  }, 1500)
}
</script>

<style scoped>
@keyframes glow {
  0%, 100% {
    box-shadow: 0 0 20px rgba(6, 182, 212, 0.5);
  }
  50% {
    box-shadow: 0 0 30px rgba(6, 182, 212, 0.8);
  }
}

.animate-glow {
  animation: glow 2s ease-in-out infinite;
}
</style>