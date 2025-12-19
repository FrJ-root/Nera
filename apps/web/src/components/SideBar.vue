<template>
  <aside 
    class="fixed inset-y-0 left-0 w-20 hover:w-64 group/sidebar bg-gradient-to-b from-[#0A1628] via-[#0F2A44] to-[#0A1628] transition-all duration-500 z-50 border-r border-cyan-500/10 shadow-2xl shadow-cyan-500/5"
    @mouseenter="$emit('sidebar-expand')"
    @mouseleave="$emit('sidebar-collapse')"
  >
    <!-- Animated Neural Network Background -->
    <div class="absolute inset-0 overflow-hidden pointer-events-none opacity-30">
      <div class="absolute w-full h-full">
        <!-- Animated lines -->
        <svg class="w-full h-full" xmlns="http://www.w3.org/2000/svg">
          <defs>
            <linearGradient id="lineGradient" x1="0%" y1="0%" x2="100%" y2="100%">
              <stop offset="0%" style="stop-color:#4A90E2;stop-opacity:0.2" />
              <stop offset="100%" style="stop-color:#06b6d4;stop-opacity:0.5" />
            </linearGradient>
          </defs>
          <line x1="10" y1="50" x2="50" y2="100" stroke="url(#lineGradient)" stroke-width="1" class="animate-pulse" />
          <line x1="30" y1="150" x2="60" y2="200" stroke="url(#lineGradient)" stroke-width="1" class="animate-pulse" style="animation-delay: 0.5s" />
          <line x1="15" y1="300" x2="45" y2="350" stroke="url(#lineGradient)" stroke-width="1" class="animate-pulse" style="animation-delay: 1s" />
          <circle cx="30" cy="75" r="3" fill="#4A90E2" opacity="0.5" class="animate-ping" style="animation-duration: 3s" />
          <circle cx="45" cy="175" r="3" fill="#06b6d4" opacity="0.5" class="animate-ping" style="animation-duration: 4s; animation-delay: 1s" />
          <circle cx="20" cy="325" r="3" fill="#10b981" opacity="0.5" class="animate-ping" style="animation-duration: 5s; animation-delay: 2s" />
        </svg>
      </div>
    </div>

    <!-- Logo Section -->
    <div class="relative h-24 flex items-center justify-center border-b border-cyan-500/10">
      <div class="relative">
        <!-- Rotating Ring -->
        <div class="absolute inset-0 w-12 h-12 rounded-full border-2 border-transparent border-t-cyan-400 border-r-cyan-400 animate-spin" style="animation-duration: 3s;"></div>
        
        <!-- Logo Core -->
        <div class="relative w-12 h-12 bg-gradient-to-br from-cyan-400 via-blue-500 to-purple-600 rounded-xl flex items-center justify-center shadow-lg shadow-cyan-500/50 group-hover/sidebar:shadow-cyan-500/80 transition-all duration-500 group-hover/sidebar:scale-110 group-hover/sidebar:rotate-12">
          <svg class="w-7 h-7 text-white" fill="currentColor" viewBox="0 0 24 24">
            <path d="M12 2L2 7l10 5 10-5-10-5zm0 9l2.5-1.25L12 8.5l-2.5 1.25L12 11zm0 2.5l-5-2.5-5 2.5L12 22l10-8.5-5-2.5-5 2.5z"/>
          </svg>
        </div>

        <!-- Glow Pulse -->
        <div class="absolute inset-0 w-12 h-12 bg-cyan-400/20 rounded-xl blur-xl animate-pulse"></div>
      </div>

      <!-- Expanded Brand Name -->
      <div class="ml-4 overflow-hidden opacity-0 group-hover/sidebar:opacity-100 transition-all duration-500 w-0 group-hover/sidebar:w-auto">
        <h1 class="text-2xl font-black text-transparent bg-clip-text bg-gradient-to-r from-cyan-400 via-blue-400 to-purple-400 whitespace-nowrap tracking-tight">
          NERA
        </h1>
        <p class="text-[10px] text-cyan-300/60 font-medium tracking-widest uppercase whitespace-nowrap">
          AI Platform
        </p>
      </div>
    </div>

    <!-- AI Status Indicator -->
    <div class="relative px-4 py-3 border-b border-cyan-500/10">
      <div class="flex items-center gap-3 p-2 rounded-lg bg-gradient-to-r from-cyan-500/10 to-purple-500/10 border border-cyan-500/20">
        <!-- Animated AI Icon -->
        <div class="relative flex-shrink-0">
          <div class="w-8 h-8 rounded-lg bg-gradient-to-br from-cyan-500 to-purple-600 flex items-center justify-center animate-glow">
            <svg class="w-4 h-4 text-white animate-pulse" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M13 10V3L4 14h7v7l9-11h-7z"></path>
            </svg>
          </div>
          <div class="absolute -top-1 -right-1 w-3 h-3 bg-green-400 rounded-full border-2 border-[#0F2A44] animate-pulse"></div>
        </div>
        
        <!-- AI Status Text -->
        <div class="overflow-hidden opacity-0 group-hover/sidebar:opacity-100 transition-all duration-500 w-0 group-hover/sidebar:w-auto">
          <p class="text-xs font-bold text-cyan-300 whitespace-nowrap">AI Active</p>
          <p class="text-[10px] text-cyan-400/60 whitespace-nowrap">Ready to assist</p>
        </div>
      </div>
    </div>

    <!-- Navigation -->
    <nav class="flex-1 py-6 px-2 overflow-y-auto overflow-x-hidden">
      <div class="space-y-2">
        <router-link 
          v-for="(item, index) in menuItems" 
          :key="item.path" 
          :to="item.path"
          class="relative flex items-center h-12 rounded-xl transition-all duration-500 group/item"
          :class="[
            isActive(item.path) 
              ? 'bg-gradient-to-r from-cyan-500/20 via-blue-500/20 to-purple-500/20 border border-cyan-400/30 shadow-lg shadow-cyan-500/20' 
              : 'hover:bg-white/5 border border-transparent hover:border-cyan-500/20'
          ]"
          :style="{ transitionDelay: `${index * 50}ms` }"
        >
          <!-- Glow Effect on Active -->
          <div 
            v-if="isActive(item.path)"
            class="absolute inset-0 rounded-xl bg-gradient-to-r from-cyan-500/10 to-purple-500/10 blur-sm"
          ></div>

          <!-- Active Indicator Dot -->
          <div 
            v-if="isActive(item.path)"
            class="absolute left-0 top-1/2 -translate-y-1/2 w-1 h-8 bg-gradient-to-b from-cyan-400 to-purple-600 rounded-r-full shadow-lg shadow-cyan-400/50"
          ></div>

          <!-- Icon Container -->
          <div class="relative flex items-center justify-center w-16 flex-shrink-0">
            <div 
              class="relative w-10 h-10 flex items-center justify-center rounded-lg transition-all duration-500"
              :class="isActive(item.path) 
                ? 'bg-gradient-to-br from-cyan-500/30 to-purple-500/30 scale-110' 
                : 'bg-white/5 group-hover/item:bg-white/10 group-hover/item:scale-110'"
            >
              <component 
                :is="getIconSVG(item.icon)" 
                class="w-5 h-5 transition-all duration-300"
                :class="isActive(item.path) ? 'text-cyan-300' : 'text-gray-400 group-hover/item:text-cyan-400'"
              />
              
              <!-- Badge -->
              <span 
                v-if="item.badge"
                class="absolute -top-1 -right-1 min-w-[16px] h-4 bg-gradient-to-r from-red-500 to-pink-500 text-white text-[9px] font-bold rounded-full flex items-center justify-center px-1 shadow-lg shadow-red-500/50 animate-pulse"
              >
                {{ item.badge }}
              </span>
            </div>
          </div>

          <!-- Label -->
          <div class="relative flex-1 overflow-hidden">
            <span 
              class="block text-sm font-semibold whitespace-nowrap transition-all duration-500"
              :class="[
                isActive(item.path) ? 'text-white' : 'text-gray-400 group-hover/item:text-white',
                'opacity-0 group-hover/sidebar:opacity-100 -translate-x-4 group-hover/sidebar:translate-x-0'
              ]"
            >
              {{ item.name }}
            </span>
          </div>

          <!-- Hover Arrow -->
          <div class="pr-4 opacity-0 group-hover/sidebar:opacity-100 transition-all duration-500">
            <svg 
              class="w-4 h-4 text-cyan-400 opacity-0 group-hover/item:opacity-100 -translate-x-2 group-hover/item:translate-x-0 transition-all duration-300"
              fill="none" 
              stroke="currentColor" 
              viewBox="0 0 24 24"
            >
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 5l7 7-7 7"></path>
            </svg>
          </div>

          <!-- Particle effect on hover -->
          <div 
            class="absolute inset-0 rounded-xl overflow-hidden pointer-events-none opacity-0 group-hover/item:opacity-100 transition-opacity duration-500"
          >
            <div class="absolute inset-0 bg-gradient-to-r from-transparent via-cyan-400/10 to-transparent translate-x-[-100%] group-hover/item:translate-x-[100%] transition-transform duration-1000"></div>
          </div>
        </router-link>
      </div>
    </nav>

    <!-- User Profile Section -->
    <div class="border-t border-cyan-500/10 p-3">
      <!-- User Card -->
      <div class="relative group/user cursor-pointer">
        <!-- Profile Container -->
        <div class="flex items-center gap-3 p-2 rounded-xl bg-gradient-to-r from-white/5 to-white/10 hover:from-white/10 hover:to-white/15 border border-white/10 hover:border-cyan-400/30 transition-all duration-500">
          <!-- Avatar -->
          <div class="relative flex-shrink-0">
            <div class="w-10 h-10 rounded-full bg-gradient-to-br from-cyan-400 via-blue-500 to-purple-600 p-[2px] group-hover/user:scale-110 transition-transform duration-300">
              <div class="w-full h-full rounded-full bg-[#0F2A44] flex items-center justify-center">
                <span class="text-white font-bold text-sm">{{ authStore.user?.firstName?.[0] }}{{ authStore.user?.lastName?.[0] }}</span>
              </div>
            </div>
            <!-- Online Status -->
            <div class="absolute -bottom-0.5 -right-0.5 w-3.5 h-3.5 bg-green-400 rounded-full border-2 border-[#0F2A44] animate-pulse"></div>
          </div>

          <!-- User Info -->
          <div class="flex-1 overflow-hidden opacity-0 group-hover/sidebar:opacity-100 transition-all duration-500 w-0 group-hover/sidebar:w-auto">
            <p class="text-sm font-bold text-white truncate whitespace-nowrap">{{ authStore.user?.fullName }}</p>
            <p class="text-[10px] text-cyan-400/60 truncate whitespace-nowrap">{{ authStore.user?.role }}</p>
          </div>

          <!-- Settings Icon -->
          <div class="opacity-0 group-hover/sidebar:opacity-100 transition-all duration-500">
            <svg class="w-4 h-4 text-gray-400 group-hover/user:text-cyan-400 group-hover/user:rotate-90 transition-all duration-300" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M10.325 4.317c.426-1.756 2.924-1.756 3.35 0a1.724 1.724 0 002.573 1.066c1.543-.94 3.31.826 2.37 2.37a1.724 1.724 0 001.065 2.572c1.756.426 1.756 2.924 0 3.35a1.724 1.724 0 00-1.066 2.573c.94 1.543-.826 3.31-2.37 2.37a1.724 1.724 0 00-2.572 1.065c-.426 1.756-2.924 1.756-3.35 0a1.724 1.724 0 00-2.573-1.066c-1.543.94-3.31-.826-2.37-2.37a1.724 1.724 0 00-1.065-2.572c-1.756-.426-1.756-2.924 0-3.35a1.724 1.724 0 001.066-2.573c-.94-1.543.826-3.31 2.37-2.37.996.608 2.296.07 2.572-1.065z"></path>
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15 12a3 3 0 11-6 0 3 3 0 016 0z"></path>
            </svg>
          </div>
        </div>
      </div>

      <!-- Logout Button -->
      <button 
        @click="$emit('logout')"
        class="mt-2 w-full flex items-center justify-center gap-2 p-2 rounded-xl bg-red-500/10 hover:bg-red-500/20 border border-red-500/20 hover:border-red-500/40 text-red-400 hover:text-red-300 transition-all duration-300 group/logout"
      >
        <svg class="w-4 h-4 group-hover/logout:-translate-x-1 transition-transform duration-300" fill="none" stroke="currentColor" viewBox="0 0 24 24">
          <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M17 16l4-4m0 0l-4-4m4 4H7m6 4v1a3 3 0 01-3 3H6a3 3 0 01-3-3V7a3 3 0 013-3h4a3 3 0 013 3v1"></path>
        </svg>
        <span class="text-xs font-semibold opacity-0 group-hover/sidebar:opacity-100 transition-all duration-500 w-0 group-hover/sidebar:w-auto whitespace-nowrap">
          Logout
        </span>
      </button>
    </div>
  </aside>
</template>

<script setup>
import { h, computed } from 'vue'
import { useRoute } from 'vue-router'
import { useAuthStore } from '@/stores/authStore'

const route = useRoute()
const authStore = useAuthStore()

const menuItems = computed(() => {
  const role = authStore.user?.role

  if (role === 'ADMIN') {
    return [
      { name: 'Admin', path: '/admin', icon: 'settings', badge: null },
      { name: 'Dashboard', path: '/', icon: 'home', badge: null }
    ]
  }

  if (role === 'EMPLOYEE') {
    return [
      { name: 'Dashboard', path: '/employee', icon: 'home', badge: null },
      { name: 'Assistant IA', path: '/employee/assistant', icon: 'sparkles', badge: 3 },
      { name: 'Alerts', path: '/alerts', icon: 'bell', badge: 5 }
    ]
  }

  // DEFAULT (MANAGER)
  return [
    { name: 'Dashboard', path: '/', icon: 'home', badge: null },
    { name: 'Devices', path: '/devices', icon: 'chip', badge: null },
    { name: 'AI Assistant', path: '/assistant', icon: 'sparkles', badge: 3 },
    { name: 'Analytics', path: '/analytics', icon: 'chart', badge: null },
    { name: 'Alerts', path: '/alerts', icon: 'bell', badge: 5 },
    { name: 'Reports', path: '/reports', icon: 'file', badge: null },
  ]
})

const isActive = (path) => {
  if (path === '/' && route.path !== '/') return false
  return route.path.startsWith(path)
}

const getIconSVG = (iconName) => {
  const icons = {
    home: () => h('svg', { fill: 'none', stroke: 'currentColor', viewBox: '0 0 24 24', class: 'w-5 h-5' }, [
      h('path', { 'stroke-linecap': 'round', 'stroke-linejoin': 'round', 'stroke-width': '2', d: 'M3 12l2-2m0 0l7-7 7 7M5 10v10a1 1 0 001 1h3m10-11l2 2m-2-2v10a1 1 0 01-1 1h-3m-6 0a1 1 0 001-1v-4a1 1 0 011-1h2a1 1 0 011 1v4a1 1 0 001 1m-6 0h6' })
    ]),
    chip: () => h('svg', { fill: 'none', stroke: 'currentColor', viewBox: '0 0 24 24', class: 'w-5 h-5' }, [
      h('path', { 'stroke-linecap': 'round', 'stroke-linejoin': 'round', 'stroke-width': '2', d: 'M9 3v2m6-2v2M9 19v2m6-2v2M5 9H3m2 6H3m18-6h-2m2 6h-2M7 19h10a2 2 0 002-2V7a2 2 0 00-2-2H7a2 2 0 00-2 2v10a2 2 0 002 2zM9 9h6v6H9V9z' })
    ]),
    chart: () => h('svg', { fill: 'none', stroke: 'currentColor', viewBox: '0 0 24 24', class: 'w-5 h-5' }, [
      h('path', { 'stroke-linecap': 'round', 'stroke-linejoin': 'round', 'stroke-width': '2', d: 'M9 19v-6a2 2 0 00-2-2H5a2 2 0 00-2 2v6a2 2 0 002 2h2a2 2 0 002-2zm0 0V9a2 2 0 012-2h2a2 2 0 012 2v10m-6 0a2 2 0 002 2h2a2 2 0 002-2m0 0V5a2 2 0 012-2h2a2 2 0 012 2v14a2 2 0 01-2 2h-2a2 2 0 01-2-2z' })
    ]),
    bell: () => h('svg', { fill: 'none', stroke: 'currentColor', viewBox: '0 0 24 24', class: 'w-5 h-5' }, [
      h('path', { 'stroke-linecap': 'round', 'stroke-linejoin': 'round', 'stroke-width': '2', d: 'M15 17h5l-1.405-1.405A2.032 2.032 0 0118 14.158V11a6.002 6.002 0 00-4-5.659V5a2 2 0 10-4 0v.341C7.67 6.165 6 8.388 6 11v3.159c0 .538-.214 1.055-.595 1.436L4 17h5m6 0v1a3 3 0 11-6 0v-1m6 0H9' })
    ]),
    file: () => h('svg', { fill: 'none', stroke: 'currentColor', viewBox: '0 0 24 24', class: 'w-5 h-5' }, [
      h('path', { 'stroke-linecap': 'round', 'stroke-linejoin': 'round', 'stroke-width': '2', d: 'M9 12h6m-6 4h6m2 5H7a2 2 0 01-2-2V5a2 2 0 012-2h5.586a1 1 0 01.707.293l5.414 5.414a1 1 0 01.293.707V19a2 2 0 01-2 2z' })
    ]),
    sparkles: () => h('svg', { fill: 'none', stroke: 'currentColor', viewBox: '0 0 24 24', class: 'w-5 h-5' }, [
      h('path', { 'stroke-linecap': 'round', 'stroke-linejoin': 'round', 'stroke-width': '2', d: 'M5 3v4M3 5h4M6 17v4m-2-2h4m5-16l2.286 6.857L21 12l-5.714 2.143L13 21l-2.286-6.857L5 12l5.714-2.143L13 3z' })
    ]),
    settings: () => h('svg', { fill: 'none', stroke: 'currentColor', viewBox: '0 0 24 24', class: 'w-5 h-5' }, [
      h('path', { 'stroke-linecap': 'round', 'stroke-linejoin': 'round', 'stroke-width': '2', d: 'M10.325 4.317c.426-1.756 2.924-1.756 3.35 0a1.724 1.724 0 002.573 1.066c1.543-.94 3.31.826 2.37 2.37a1.724 1.724 0 001.065 2.572c1.756.426 1.756 2.924 0 3.35a1.724 1.724 0 00-1.066 2.573c.94 1.543-.826 3.31-2.37 2.37a1.724 1.724 0 00-2.572 1.065c-.426 1.756-2.924 1.756-3.35 0a1.724 1.724 0 00-2.573-1.066c-1.543.94-3.31-.826-2.37-2.37a1.724 1.724 0 00-1.065-2.572c-1.756-.426-1.756-2.924 0-3.35a1.724 1.724 0 001.066-2.573c-.94-1.543.826-3.31 2.37-2.37.996.608 2.296.07 2.572-1.065z' }),
      h('path', { 'stroke-linecap': 'round', 'stroke-linejoin': 'round', 'stroke-width': '2', d: 'M15 12a3 3 0 11-6 0 3 3 0 016 0z' })
    ]),
  }
  return icons[iconName] || icons.home
}
</script>

<style scoped>
/* Smooth scrollbar */
nav::-webkit-scrollbar {
  width: 3px;
}

nav::-webkit-scrollbar-track {
  background: transparent;
}

nav::-webkit-scrollbar-thumb {
  background: rgba(6, 182, 212, 0.3);
  border-radius: 3px;
}

nav::-webkit-scrollbar-thumb:hover {
  background: rgba(6, 182, 212, 0.5);
}

/* Custom glow animation */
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