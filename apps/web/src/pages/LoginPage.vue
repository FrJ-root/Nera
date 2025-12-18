<template>
  <div class="min-h-screen flex items-center justify-center relative overflow-hidden bg-white">
    <!-- Abstract Background Shapes -->
    <div class="absolute inset-0 z-0">
        <div class="absolute top-[-10%] left-[-10%] w-[50%] h-[50%] bg-nera-200 rounded-full blur-[100px] opacity-40 animate-pulse"></div>
        <div class="absolute bottom-[-10%] right-[-10%] w-[50%] h-[50%] bg-blue-200 rounded-full blur-[100px] opacity-40 animate-pulse" style="animation-delay: 2s;"></div>
    </div>

    <div class="relative z-10 w-full max-w-md p-6">
      <!-- Glass Card -->
      <div class="bg-white/70 backdrop-blur-xl rounded-2xl shadow-[0_8px_30px_rgb(0,0,0,0.04)] border border-white/50 p-8 sm:p-10">
        
        <div class="text-center mb-8">
            <div class="inline-flex justify-center mb-6 scale-125">
               <AppLogo :show-text="false" />
            </div>
          <h2 class="text-3xl font-bold text-gray-900 tracking-tight">Bienvenue sur NERA</h2>
          <p class="mt-2 text-sm text-gray-500 font-medium">Connectez-vous pour piloter votre impact carbone.</p>
        </div>
        
        <form @submit.prevent="handleLogin" class="space-y-6">
          <div class="space-y-5">
            <div>
              <label for="email" class="block text-sm font-semibold text-gray-700 mb-1">Adresse Email</label>
              <input
                id="email"
                v-model="email"
                type="email"
                required
                class="block w-full px-4 py-3 bg-white/50 border border-gray-200 rounded-xl text-gray-900 shadow-sm focus:ring-2 focus:ring-nera-500 focus:border-transparent transition-all placeholder-gray-400"
                placeholder="nom@entreprise.com"
              />
            </div>
            
            <div>
              <div class="flex items-center justify-between mb-1">
                 <label for="password" class="block text-sm font-semibold text-gray-700">Mot de passe</label>
                 <a href="#" class="text-xs font-semibold text-nera-600 hover:text-nera-700">Oublié ?</a>
              </div>
              <input
                id="password"
                v-model="password"
                type="password"
                required
                class="block w-full px-4 py-3 bg-white/50 border border-gray-200 rounded-xl text-gray-900 shadow-sm focus:ring-2 focus:ring-nera-500 focus:border-transparent transition-all placeholder-gray-400"
                placeholder="••••••••"
              />
            </div>
          </div>

          <div v-if="error" class="flex items-center p-4 text-sm text-red-800 rounded-xl bg-red-50 border border-red-100" role="alert">
            <svg class="flex-shrink-0 inline w-4 h-4 mr-3" fill="currentColor" viewBox="0 0 20 20"><path fill-rule="evenodd" d="M18 10a8 8 0 11-16 0 8 8 0 0116 0zm-7-4a1 1 0 11-2 0 1 1 0 012 0zM9 9a1 1 0 000 2v3a1 1 0 001 1h1a1 1 0 100-2v-3a1 1 0 00-1-1H9z" clip-rule="evenodd"></path></svg>
            <span class="font-medium">{{ error }}</span>
          </div>

          <button
            type="submit"
            :disabled="loading"
            class="w-full flex justify-center py-3.5 px-4 border border-transparent rounded-xl shadow-lg shadow-nera-500/30 text-sm font-bold text-white bg-gradient-to-r from-nera-600 to-nera-500 hover:from-nera-700 hover:to-nera-600 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-nera-500 transition-all transform hover:scale-[1.02] disabled:opacity-70 disabled:cursor-not-allowed"
          >
            <svg v-if="loading" class="animate-spin -ml-1 mr-3 h-5 w-5 text-white" fill="none" viewBox="0 0 24 24"><circle class="opacity-25" cx="12" cy="12" r="10" stroke="currentColor" stroke-width="4"></circle><path class="opacity-75" fill="currentColor" d="M4 12a8 8 0 018-8V0C5.373 0 0 5.373 0 12h4zm2 5.291A7.962 7.962 0 014 12H0c0 3.042 1.135 5.824 3 7.938l3-2.647z"></path></svg>
            {{ loading ? 'Connexion en cours...' : 'Se connecter' }}
          </button>

          <div class="text-center mt-6">
            <p class="text-sm text-gray-500">
              Pas encore de compte ? 
              <router-link to="/register" class="font-bold text-nera-600 hover:text-nera-700 transition-colors">
                Créer un compte
              </router-link>
            </p>
          </div>
        </form>
      </div>
      
      <p class="text-center text-xs text-gray-400 mt-8">
        &copy; 2024 NERA Platform. All rights reserved.
      </p>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import { useAuthStore } from '@/stores/authStore'
import AppLogo from '@/components/AppLogo.vue'

const router = useRouter()
const authStore = useAuthStore()

const email = ref('')
const password = ref('')
const loading = ref(false)
const error = ref('')

const handleLogin = async () => {
  loading.value = true
  error.value = ''
  
  // Simulation de délai pour l'effet "Premium"
  await new Promise(r => setTimeout(r, 800))
  
  const result = await authStore.login(email.value, password.value)
  
  if (result.success) {
    router.push('/')
  } else {
    error.value = result.error || 'Identifiants incorrects'
  }
  
  loading.value = false
}
</script>
