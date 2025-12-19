<template>
  <div class="space-y-6 animate-fade-in">
    <!-- Premium Header -->
    <div class="relative overflow-hidden rounded-2xl bg-gradient-to-br from-[#0A1628] via-[#0F2A44] to-[#1A365D] p-8 shadow-2xl border border-cyan-500/20">
      <div class="absolute inset-0 opacity-10">
        <svg class="w-full h-full" xmlns="http://www.w3.org/2000/svg">
          <circle cx="50" cy="30" r="2" fill="#06b6d4" opacity="0.6" class="animate-pulse" />
          <line x1="50" y1="30" x2="150" y2="50" stroke="#06b6d4" stroke-width="1" class="animate-pulse" />
        </svg>
      </div>

      <div class="relative flex items-center justify-between">
        <div class="flex items-center gap-4">
          <div class="w-16 h-16 rounded-2xl bg-gradient-to-br from-green-400 via-emerald-500 to-teal-600 flex items-center justify-center shadow-2xl shadow-emerald-500/50 animate-glow">
            <svg class="w-8 h-8 text-white animate-pulse" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M13 10V3L4 14h7v7l9-11h-7z"></path>
            </svg>
          </div>
          <div>
            <h1 class="text-3xl font-black text-transparent bg-clip-text bg-gradient-to-r from-green-400 via-emerald-400 to-teal-400">
              Assistant Personnel Eco
            </h1>
            <p class="text-emerald-300/70 text-sm font-medium mt-1">
              Votre coach personnel pour une informatique durable
            </p>
          </div>
        </div>
      </div>
    </div>

    <!-- Chat Container -->
    <div class="flex flex-col h-[600px] bg-white rounded-2xl shadow-sm border border-gray-100 overflow-hidden">
      <div class="bg-white border-b border-gray-100 p-4 flex items-center gap-3">
        <div class="w-10 h-10 rounded-full bg-emerald-100 flex items-center justify-center text-emerald-600">
          <svg class="w-6 h-6" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M8 10h.01M12 10h.01M16 10h.01M9 16H5a2 2 0 01-2-2V6a2 2 0 012-2h14a2 2 0 012 2v8a2 2 0 01-2 2h-5l-5 5v-5z"></path></svg>
        </div>
        <div>
          <h2 class="text-lg font-bold text-gray-900">NERA Assistant</h2>
          <p class="text-xs text-green-500 font-medium">Connecté à votre équipement</p>
        </div>
      </div>

      <div class="flex-1 overflow-y-auto p-6 space-y-4" ref="messagesContainer">
        <div v-for="(msg, index) in messages" :key="index" :class="['flex', msg.sender === 'user' ? 'justify-end' : 'justify-start']">
          <div :class="['max-w-[80%] rounded-2xl p-4 text-sm shadow-sm', msg.sender === 'user' ? 'bg-emerald-600 text-white' : 'bg-gray-50 text-gray-800 border border-gray-100']">
            {{ msg.text }}
            
            <div v-if="msg.actions" class="mt-4 flex flex-wrap gap-2">
              <button v-for="action in msg.actions" :key="action.label" @click="handleAction(action)" class="px-3 py-1.5 bg-white text-emerald-700 border border-emerald-100 rounded-lg text-xs font-bold hover:bg-emerald-50 transition-colors">
                {{ action.label }}
              </button>
            </div>
          </div>
        </div>
        <div v-if="isTyping" class="flex justify-start">
          <div class="bg-gray-50 rounded-2xl p-4 flex gap-1 animate-pulse">
            <span class="w-1.5 h-1.5 bg-gray-400 rounded-full"></span>
            <span class="w-1.5 h-1.5 bg-gray-400 rounded-full"></span>
            <span class="w-1.5 h-1.5 bg-gray-400 rounded-full"></span>
          </div>
        </div>
      </div>

      <div class="p-4 border-t border-gray-100">
        <div class="flex gap-2">
          <input 
            v-model="inputMessage" 
            @keyup.enter="sendMessage"
            type="text" 
            placeholder="Demandez un conseil, vérifiez vos XP..." 
            class="flex-1 px-4 py-2 bg-gray-50 border border-gray-200 rounded-xl focus:ring-2 focus:ring-emerald-500 focus:border-transparent outline-none text-sm"
          >
          <button @click="sendMessage" class="p-2 bg-emerald-600 text-white rounded-xl hover:bg-emerald-700 transition-colors">
            <svg class="w-5 h-5 transform rotate-90" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 19l9 2-9-18-9 18 9-2zm0 0v-8"></path></svg>
          </button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted, nextTick } from 'vue'
import { useAuthStore } from '@/stores/authStore'
import aiService from '@/services/aiService'

const authStore = useAuthStore()
const messagesContainer = ref(null)
const inputMessage = ref('')
const isTyping = ref(false)
const conversationId = ref(null)

const messages = ref([
  {
    sender: 'bot',
    text: `Bonjour ${authStore.user?.firstName || ''} ! Je suis là pour vous aider à optimiser votre consommation énergétique et booster vos scores.`,
    actions: [
      { label: 'Comment gagner plus de XP ?', value: 'xp' },
      { label: 'État de mon PC', value: 'stats' },
      { label: 'Quêtes disponibles', value: 'quests' }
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
  inputMessage.value = action.label
  sendMessage()
}

const sendMessage = async () => {
  if (!inputMessage.value.trim()) return
  
  const text = inputMessage.value
  messages.value.push({ sender: 'user', text })
  inputMessage.value = ''
  scrollToBottom()
  
  isTyping.value = true
  
  try {
    const response = await aiService.chat(text, conversationId.value)
    isTyping.value = false
    
    const botMessage = { sender: 'bot', text: response.response }
    
    if (response.suggestedActions && response.suggestedActions.length > 0) {
      botMessage.actions = response.suggestedActions.map(action => ({
        label: action,
        value: action.toLowerCase().replace(/\s+/g, '_')
      }))
    }
    
    messages.value.push(botMessage)
  } catch (error) {
    isTyping.value = false
    console.error('AI Service Error:', error)
    messages.value.push({ 
      sender: 'bot', 
      text: '❌ Service AI temporairement indisponible. Réessayez plus tard.' 
    })
  }
  
  scrollToBottom()
}
</script>

<style scoped>
@keyframes glow {
  0%, 100% { box-shadow: 0 0 20px rgba(16, 185, 129, 0.4); }
  50% { box-shadow: 0 0 30px rgba(16, 185, 129, 0.6); }
}
.animate-glow { animation: glow 2s ease-in-out infinite; }
</style>
