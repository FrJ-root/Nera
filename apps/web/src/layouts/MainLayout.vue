<template>
  <div class="min-h-screen bg-gradient-to-br from-gray-50 via-nera-50/30 to-gray-100 flex">
    <!-- Sidebar (Desktop) -->
    <SideBar 
      @logout="handleLogout" 
      @sidebar-expand="sidebarExpanded = true"
      @sidebar-collapse="sidebarExpanded = false"
    />
    
    <!-- Main Content Wrapper with Dynamic Padding -->
    <div 
      class="flex-1 flex flex-col min-w-0 transition-all duration-500"
      :class="sidebarExpanded ? 'lg:pl-64' : 'lg:pl-20'"
    >
      
      <!-- Top Header with Glassmorphism -->
      <header class="sticky top-0 z-20 backdrop-blur-xl bg-white/70 border-b border-gray-200/50 shadow-sm">
        <div class="px-4 sm:px-6 lg:px-8 h-16 flex items-center justify-between">
          
          <!-- Mobile Menu Button -->
          <button class="lg:hidden p-2 -ml-2 text-gray-500 hover:text-nera-600 hover:bg-nera-50 rounded-xl transition-all duration-300">
            <svg class="w-6 h-6" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4 6h16M4 12h16M4 18h16"></path>
            </svg>
          </button>
          
          <!-- Page Title / Breadcrumb -->
          <div class="flex items-center gap-3">
            <div class="hidden sm:flex items-center gap-2 text-sm">
              <span class="text-gray-400">NERA</span>
              <svg class="w-4 h-4 text-gray-300" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 5l7 7-7 7"></path>
              </svg>
              <span class="text-gray-700 font-semibold">{{ currentRouteName }}</span>
            </div>
            <h1 class="text-xl font-bold text-gray-800 sm:hidden">{{ currentRouteName }}</h1>
          </div>
          
          <!-- Header Actions -->
          <div class="flex items-center gap-3">
            <!-- Search Button -->
            <button class="hidden md:flex items-center gap-2 px-4 py-2 text-sm text-gray-600 bg-gray-100 hover:bg-gray-200 rounded-xl transition-all duration-300 group">
              <svg class="w-4 h-4 group-hover:scale-110 transition-transform" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M21 21l-6-6m2-5a7 7 0 11-14 0 7 7 0 0114 0z"></path>
              </svg>
              <span class="hidden lg:inline">Rechercher...</span>
              <kbd class="hidden lg:inline px-2 py-0.5 text-xs bg-white rounded border border-gray-300">⌘K</kbd>
            </button>
            
            <!-- Notifications -->
            <button class="relative p-2 text-gray-500 hover:text-nera-600 hover:bg-nera-50 rounded-xl transition-all duration-300 group">
              <span class="absolute top-1.5 right-1.5 flex h-2 w-2">
                <span class="animate-ping absolute inline-flex h-full w-full rounded-full bg-red-400 opacity-75"></span>
                <span class="relative inline-flex rounded-full h-2 w-2 bg-red-500"></span>
              </span>
              <svg class="w-5 h-5 group-hover:scale-110 transition-transform" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15 17h5l-1.405-1.405A2.032 2.032 0 0118 14.158V11a6.002 6.002 0 00-4-5.659V5a2 2 0 10-4 0v.341C7.67 6.165 6 8.388 6 11v3.159c0 .538-.214 1.055-.595 1.436L4 17h5m6 0v1a3 3 0 11-6 0v-1m6 0H9"></path>
              </svg>
            </button>
            
            <!-- Settings -->
            <button class="hidden md:block p-2 text-gray-500 hover:text-nera-600 hover:bg-nera-50 rounded-xl transition-all duration-300 group">
              <svg class="w-5 h-5 group-hover:rotate-90 transition-transform duration-300" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M10.325 4.317c.426-1.756 2.924-1.756 3.35 0a1.724 1.724 0 002.573 1.066c1.543-.94 3.31.826 2.37 2.37a1.724 1.724 0 001.065 2.572c1.756.426 1.756 2.924 0 3.35a1.724 1.724 0 00-1.066 2.573c.94 1.543-.826 3.31-2.37 2.37a1.724 1.724 0 00-2.572 1.065c-.426 1.756-2.924 1.756-3.35 0a1.724 1.724 0 00-2.573-1.066c-1.543.94-3.31-.826-2.37-2.37a1.724 1.724 0 00-1.065-2.572c-1.756-.426-1.756-2.924 0-3.35a1.724 1.724 0 001.066-2.573c-.94-1.543.826-3.31 2.37-2.37.996.608 2.296.07 2.572-1.065z"></path>
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15 12a3 3 0 11-6 0 3 3 0 016 0z"></path>
              </svg>
            </button>
            
            <!-- User Profile -->
            <div class="relative group">
              <button class="flex items-center gap-2 p-1.5 hover:bg-gray-100 rounded-xl transition-all duration-300">
                <div class="w-8 h-8 rounded-xl bg-gradient-to-br from-nera-600 to-accent-cyan flex items-center justify-center text-white font-bold text-sm shadow-lg group-hover:scale-110 transition-transform duration-300">
                  {{ authStore.user?.firstName?.[0] }}{{ authStore.user?.lastName?.[0] }}
                </div>
                <div class="hidden lg:block text-left">
                  <p class="text-sm font-semibold text-gray-700">{{ authStore.user?.fullName }}</p>
                  <p class="text-xs text-gray-500">{{ authStore.user?.role }}</p>
                </div>
                <svg class="hidden lg:block w-4 h-4 text-gray-400 group-hover:text-gray-600 transition-colors" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 9l-7 7-7-7"></path>
                </svg>
              </button>
              
              <!-- Dropdown Menu (Hidden by default) -->
              <div class="absolute right-0 mt-2 w-48 bg-white rounded-xl shadow-2xl border border-gray-200 opacity-0 invisible group-hover:opacity-100 group-hover:visible transition-all duration-300 transform origin-top-right scale-95 group-hover:scale-100">
                <div class="p-2">
                  <a href="#" class="flex items-center gap-3 px-3 py-2 text-sm text-gray-700 hover:bg-nera-50 hover:text-nera-600 rounded-lg transition-colors">
                    <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                      <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M16 7a4 4 0 11-8 0 4 4 0 018 0zM12 14a7 7 0 00-7 7h14a7 7 0 00-7-7z"></path>
                    </svg>
                    Mon Profil
                  </a>
                  <a href="#" class="flex items-center gap-3 px-3 py-2 text-sm text-gray-700 hover:bg-nera-50 hover:text-nera-600 rounded-lg transition-colors">
                    <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                      <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M10.325 4.317c.426-1.756 2.924-1.756 3.35 0a1.724 1.724 0 002.573 1.066c1.543-.94 3.31.826 2.37 2.37a1.724 1.724 0 001.065 2.572c1.756.426 1.756 2.924 0 3.35a1.724 1.724 0 00-1.066 2.573c.94 1.543-.826 3.31-2.37 2.37a1.724 1.724 0 00-2.572 1.065c-.426 1.756-2.924 1.756-3.35 0a1.724 1.724 0 00-2.573-1.066c-1.543.94-3.31-.826-2.37-2.37a1.724 1.724 0 00-1.065-2.572c-1.756-.426-1.756-2.924 0-3.35a1.724 1.724 0 001.066-2.573c-.94-1.543.826-3.31 2.37-2.37.996.608 2.296.07 2.572-1.065z"></path>
                    </svg>
                    Paramètres
                  </a>
                  <div class="border-t border-gray-100 my-2"></div>
                  <button @click="handleLogout" class="w-full flex items-center gap-3 px-3 py-2 text-sm text-red-600 hover:bg-red-50 rounded-lg transition-colors">
                    <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                      <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M17 16l4-4m0 0l-4-4m4 4H7m6 4v1a3 3 0 01-3 3H6a3 3 0 01-3-3V7a3 3 0 013-3h4a3 3 0 013 3v1"></path>
                    </svg>
                    Déconnexion
                  </button>
                </div>
              </div>
            </div>
          </div>
        </div>
        
        <!-- Progress Bar (for loading states) -->
        <div class="h-0.5 bg-gradient-to-r from-nera-600 via-accent-cyan to-nera-600 transform scale-x-0 origin-left transition-transform duration-300" :class="{ 'scale-x-100': isLoading }"></div>
      </header>
      
      <!-- Page Content with Smooth Transitions -->
      <main class="flex-1 p-4 sm:p-6 lg:p-8 overflow-x-hidden">
        <router-view v-slot="{ Component }">
          <transition
            enter-active-class="transition ease-out duration-300"
            enter-from-class="opacity-0 translate-y-4"
            enter-to-class="opacity-100 translate-y-0"
            leave-active-class="transition ease-in duration-200"
            leave-from-class="opacity-100 translate-y-0"
            leave-to-class="opacity-0 translate-y-4"
            mode="out-in"
          >
            <component :is="Component" />
          </transition>
        </router-view>
      </main>
      
      <!-- Footer (Optional) -->
      <footer class="border-t border-gray-200 bg-white/50 backdrop-blur-sm px-4 sm:px-6 lg:px-8 py-4">
        <div class="flex flex-col sm:flex-row items-center justify-between gap-4 text-sm text-gray-500">
          <div class="flex items-center gap-2">
            <span>© 2025 NERA Platform</span>
            <span class="hidden sm:inline">•</span>
            <a href="#" class="hover:text-nera-600 transition-colors">Green IT Analytics</a>
          </div>
          <div class="flex items-center gap-4">
            <a href="#" class="hover:text-nera-600 transition-colors">Documentation</a>
            <a href="#" class="hover:text-nera-600 transition-colors">Support</a>
            <a href="#" class="hover:text-nera-600 transition-colors">API</a>
          </div>
        </div>
      </footer>
    </div>
  </div>
</template>

<script setup>
import { computed, ref } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { useAuthStore } from '@/stores/authStore'
import SideBar from '@/components/SideBar.vue'

const router = useRouter()
const route = useRoute()
const authStore = useAuthStore()
const isLoading = ref(false)
const sidebarExpanded = ref(false)

const handleLogout = async () => {
  isLoading.value = true
  try {
    await authStore.logout()
    router.push('/login')
  } finally {
    isLoading.value = false
  }
}

const currentRouteName = computed(() => {
  const routeNames = {
    '/': 'Dashboard',
    '/devices': 'Gestion des Équipements',
    '/assistant': 'Assistant IA',
    '/analytics': 'Analytique & Performance',
    '/alerts': 'Centre d\'Alertes',
    '/reports': 'Rapports & Exports',
    '/admin': 'Administration NERA',
    '/employee': 'Espace Employé',
    '/employee/assistant': 'Mon Assistant Éco'
  }
  return routeNames[route.path] || 'NERA Platform'
})
</script>

<style scoped>
/* Custom animations for page transitions */
@keyframes slideIn {
  from {
    transform: translateX(-10px);
    opacity: 0;
  }
  to {
    transform: translateX(0);
    opacity: 1;
  }
}

@keyframes fadeIn {
  from {
    opacity: 0;
  }
  to {
    opacity: 1;
  }
}

@keyframes scaleIn {
  from {
    transform: scale(0.95);
    opacity: 0;
  }
  to {
    transform: scale(1);
    opacity: 1;
  }
}

/* Add scaleY animation for charts */
@keyframes scaleY {
  from {
    transform: scaleY(0);
  }
  to {
    transform: scaleY(1);
  }
}
</style>