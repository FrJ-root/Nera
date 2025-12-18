<template>
  <LoadingScreen :is-loading="isLoading" />
  <router-view />
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import LoadingScreen from '@/components/LoadingScreen.vue'

const isLoading = ref(false)
const router = useRouter()

router.beforeEach((to, from, next) => {
  isLoading.value = true
  next()
})

router.afterEach(() => {
  // Petit délai pour admirer l'animation (facultatif)
  setTimeout(() => {
    isLoading.value = false
  }, 800)
})
</script>
