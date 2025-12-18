<template>
  <transition name="fade">
    <div v-if="isLoading" class="fixed inset-0 z-[9999] flex flex-col items-center justify-center bg-nera-950/90 backdrop-blur-md">
      <!-- Logo Animation -->
      <div class="relative w-24 h-24 mb-8">
        <div class="absolute inset-0 rounded-2xl border-4 border-t-nera-500 border-r-transparent border-b-accent-cyan border-l-transparent animate-spin"></div>
        <div class="absolute inset-2 rounded-xl bg-gradient-to-br from-nera-800 to-nera-600 flex items-center justify-center shadow-2xl shadow-accent-cyan/20 animate-pulse-slow">
            <svg class="w-10 h-10 text-white animate-bounce-subtle" fill="currentColor" viewBox="0 0 24 24">
                <path d="M13 10V3L4 14h7v7l9-11h-7z"/>
            </svg>
        </div>
      </div>

      <!-- Text -->
      <h2 class="text-2xl font-bold text-white mb-2 tracking-tight">NERA Platform</h2>
      <p class="text-accent-cyan font-medium animate-pulse text-sm uppercase tracking-widest">Chargement en cours...</p>
      
      <!-- Progress Bar (Optional decoration) -->
      <div class="w-48 h-1 bg-nera-800 rounded-full mt-8 overflow-hidden">
        <div class="h-full bg-gradient-to-r from-nera-500 to-accent-cyan animate-loading-bar"></div>
      </div>
    </div>
  </transition>
</template>

<script setup>
defineProps({
  isLoading: {
    type: Boolean,
    default: false
  }
})
</script>

<style scoped>
.fade-enter-active,
.fade-leave-active {
  transition: opacity 0.5s ease;
}

.fade-enter-from,
.fade-leave-to {
  opacity: 0;
}

@keyframes loading-bar {
  0% { width: 0%; transform: translateX(-100%); }
  50% { width: 50%; }
  100% { width: 100%; transform: translateX(100%); }
}

.animate-loading-bar {
  animation: loading-bar 1.5s infinite ease-in-out;
}

.animate-pulse-slow {
    animation: pulse 3s cubic-bezier(0.4, 0, 0.6, 1) infinite;
}
</style>
