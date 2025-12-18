<template>
  <div class="flex items-center gap-3 group cursor-pointer">
    <!-- Logo Icon with Animation -->
    <div class="relative">
      <div class="w-10 h-10 bg-gradient-to-br from-nera-600 to-accent-cyan rounded-xl flex items-center justify-center shadow-lg shadow-nera-600/50 group-hover:scale-110 group-hover:rotate-6 transition-all duration-300">
        <!-- Lightning Bolt Icon -->
        <svg class="w-6 h-6 text-white" fill="currentColor" viewBox="0 0 24 24">
          <path d="M13 10V3L4 14h7v7l9-11h-7z"/>
        </svg>
      </div>
      
      <!-- Animated Ring -->
      <div class="absolute inset-0 rounded-xl border-2 border-nera-600 opacity-0 group-hover:opacity-100 group-hover:scale-125 transition-all duration-500"></div>
    </div>
    
    <!-- Logo Text -->
    <div>
      <h1 class="text-xl font-bold bg-gradient-to-r from-nera-950 to-nera-600 bg-clip-text text-transparent tracking-tight group-hover:tracking-wide transition-all duration-300">
        NERA
      </h1>
      <p class="text-xs text-nera-400 font-medium group-hover:text-nera-600 transition-colors duration-300">
        Green IT Platform
      </p>
    </div>
  </div>
</template>

<script setup>
// Logo component - no props needed
</script>

<style scoped>
/* Additional logo-specific animations */
@keyframes pulse-ring {
  0% {
    transform: scale(1);
    opacity: 1;
  }
  100% {
    transform: scale(1.3);
    opacity: 0;
  }
}

.group:hover .pulse-ring {
  animation: pulse-ring 1.5s ease-out infinite;
}
</style>