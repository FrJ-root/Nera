<template>
  <div class="space-y-6 animate-fade-in">
    <!-- Header Section avec Glassmorphism -->
    <div class="relative overflow-hidden rounded-2xl bg-gradient-to-br from-nera-950 via-nera-900 to-nera-800 p-8 shadow-2xl">
      <!-- Animated Background -->
      <div class="absolute inset-0 overflow-hidden opacity-20">
        <div class="absolute w-96 h-96 bg-nera-600 rounded-full blur-3xl -top-48 -left-48 animate-float"></div>
        <div class="absolute w-96 h-96 bg-accent-cyan rounded-full blur-3xl -bottom-48 -right-48 animate-float" style="animation-delay: 1s;"></div>
      </div>

      <div class="relative flex flex-col md:flex-row md:items-center justify-between gap-4">
        <div class="space-y-2">
          <h1 class="text-3xl font-bold text-white flex items-center gap-3">
            Bonjour {{ authStore.user?.firstName }} ! 
            <span class="inline-block animate-float">👋</span>
          </h1>
          <p class="text-nera-200">
            Voici le résumé de <span class="font-semibold text-white">{{ authStore.user?.companyName }}</span> pour 
            <span class="font-semibold text-accent-cyan">{{ currentMonthYear }}</span>
          </p>
        </div>
        <div class="flex items-center gap-3">
          <button class="group relative px-6 py-3 bg-white/10 backdrop-blur-sm hover:bg-white/20 text-white rounded-xl transition-all duration-300 flex items-center gap-2 border border-white/20 hover:border-white/40 hover:scale-105">
            <svg class="w-5 h-5 group-hover:translate-y-1 transition-transform duration-300" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4 16v1a3 3 0 003 3h10a3 3 0 003-3v-1m-4-4l-4 4m0 0l-4-4m4 4V4"></path>
            </svg>
            <span class="font-medium">Exporter</span>
          </button>
        </div>
      </div>
    </div>

    <!-- KPI Cards avec animations -->
    <div class="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-6">
      <!-- Eco-Score Card -->
      <div class="group relative bg-white rounded-2xl p-6 shadow-lg border border-gray-100 hover:shadow-2xl hover:scale-105 transition-all duration-500 overflow-hidden animate-scale-in">
        <!-- Gradient Background on Hover -->
        <div class="absolute inset-0 bg-gradient-to-br from-nera-600/0 to-nera-600/0 group-hover:from-nera-600/10 group-hover:to-accent-cyan/10 transition-all duration-500"></div>
        
        <!-- Icon Background -->
        <div class="absolute top-0 right-0 p-4 opacity-5 group-hover:opacity-10 transition-opacity duration-500">
          <svg class="w-24 h-24 text-nera-600" fill="currentColor" viewBox="0 0 24 24">
            <path d="M12 2L2 7l10 5 10-5-10-5zm0 9l2.5-1.25L12 8.5l-2.5 1.25L12 11zm0 2.5l-5-2.5-5 2.5L12 22l10-8.5-5-2.5-5 2.5z"/>
          </svg>
        </div>

        <div class="relative">
          <div class="flex items-center gap-2 mb-4">
            <div class="w-10 h-10 bg-gradient-to-br from-nera-600 to-accent-cyan rounded-xl flex items-center justify-center group-hover:scale-110 group-hover:rotate-12 transition-all duration-500">
              <svg class="w-5 h-5 text-white" fill="currentColor" viewBox="0 0 24 24">
                <path d="M12 2L2 7l10 5 10-5-10-5z"/>
              </svg>
            </div>
            <h3 class="text-sm font-bold text-gray-500 uppercase tracking-wider">Eco-Score</h3>
          </div>
          
          <div class="flex items-baseline gap-3 mb-4">
            <span class="text-5xl font-bold bg-gradient-to-r from-nera-800 to-nera-600 bg-clip-text text-transparent">B+</span>
            <span class="text-lg font-medium text-gray-400">(76/100)</span>
          </div>
          
          <div class="flex items-center gap-2 text-sm font-medium text-green-600 bg-green-50 w-fit px-3 py-1.5 rounded-full group-hover:scale-105 transition-transform duration-300">
            <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M13 7h8m0 0v8m0-8l-8 8-4-4-6 6"></path>
            </svg>
            <span>+5 pts</span>
          </div>
        </div>
      </div>

      <!-- Consommation Card -->
      <div class="group relative bg-white rounded-2xl p-6 shadow-lg border border-gray-100 hover:shadow-2xl hover:scale-105 transition-all duration-500 animate-scale-in" style="animation-delay: 0.1s;">
        <div class="absolute inset-0 bg-gradient-to-br from-blue-600/0 to-blue-600/0 group-hover:from-blue-600/10 group-hover:to-blue-400/10 transition-all duration-500"></div>
        
        <div class="relative">
          <div class="flex items-center gap-2 mb-4">
            <div class="w-10 h-10 bg-gradient-to-br from-blue-600 to-blue-400 rounded-xl flex items-center justify-center group-hover:scale-110 group-hover:rotate-12 transition-all duration-500">
              <svg class="w-5 h-5 text-white" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M13 10V3L4 14h7v7l9-11h-7z"></path>
              </svg>
            </div>
            <h3 class="text-sm font-bold text-gray-500 uppercase tracking-wider">Consommation</h3>
          </div>
          
          <div class="mb-4">
            <span class="text-4xl font-bold text-gray-900">847</span>
            <span class="text-xl font-medium text-gray-500 ml-1">kWh</span>
            <p class="text-xs text-gray-400 mt-1">ce mois</p>
          </div>
          
          <div class="flex items-center gap-2 text-sm font-medium text-green-600 bg-green-50 w-fit px-3 py-1.5 rounded-full group-hover:scale-105 transition-transform duration-300">
            <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M13 17h8m0 0V9m0 8l-8-8-4 4-6-6"></path>
            </svg>
            <span>-12%</span>
          </div>
        </div>
      </div>

      <!-- Émissions CO2 Card -->
      <div class="group relative bg-white rounded-2xl p-6 shadow-lg border border-gray-100 hover:shadow-2xl hover:scale-105 transition-all duration-500 animate-scale-in" style="animation-delay: 0.2s;">
        <div class="absolute inset-0 bg-gradient-to-br from-green-600/0 to-green-600/0 group-hover:from-green-600/10 group-hover:to-emerald-400/10 transition-all duration-500"></div>
        
        <div class="relative">
          <div class="flex items-center gap-2 mb-4">
            <div class="w-10 h-10 bg-gradient-to-br from-green-600 to-emerald-400 rounded-xl flex items-center justify-center group-hover:scale-110 group-hover:rotate-12 transition-all duration-500">
              <svg class="w-5 h-5 text-white" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M3.055 11H5a2 2 0 012 2v1a2 2 0 002 2 2 2 0 012 2v2.945M8 3.935V5.5A2.5 2.5 0 0010.5 8h.5a2 2 0 012 2 2 2 0 104 0 2 2 0 012-2h1.064M15 20.488V18a2 2 0 012-2h3.064M21 12a9 9 0 11-18 0 9 9 0 0118 0z"></path>
              </svg>
            </div>
            <h3 class="text-sm font-bold text-gray-500 uppercase tracking-wider">Émissions CO2</h3>
          </div>
          
          <div class="mb-4">
            <span class="text-4xl font-bold text-gray-900">44</span>
            <span class="text-xl font-medium text-gray-500 ml-1">kg</span>
            <p class="text-xs text-gray-400 mt-1">ce mois</p>
          </div>
          
          <div class="flex items-center gap-2 text-sm font-medium text-green-600 bg-green-50 w-fit px-3 py-1.5 rounded-full group-hover:scale-105 transition-transform duration-300">
            <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M13 17h8m0 0V9m0 8l-8-8-4 4-6-6"></path>
            </svg>
            <span>-12%</span>
          </div>
        </div>
      </div>

      <!-- Économies Card -->
      <div class="group relative bg-gradient-to-br from-accent-emerald to-green-600 rounded-2xl p-6 shadow-lg hover:shadow-2xl hover:scale-105 transition-all duration-500 overflow-hidden animate-scale-in" style="animation-delay: 0.3s;">
        <div class="absolute inset-0 bg-white/0 group-hover:bg-white/10 transition-all duration-500"></div>
        
        <div class="relative">
          <div class="flex items-center gap-2 mb-4">
            <div class="w-10 h-10 bg-white/20 backdrop-blur-sm rounded-xl flex items-center justify-center group-hover:scale-110 group-hover:rotate-12 transition-all duration-500">
              <svg class="w-5 h-5 text-white" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 8c-1.657 0-3 .895-3 2s1.343 2 3 2 3 .895 3 2-1.343 2-3 2m0-8c1.11 0 2.08.402 2.599 1M12 8V7m0 1v8m0 0v1m0-1c-1.11 0-2.08-.402-2.599-1M21 12a9 9 0 11-18 0 9 9 0 0118 0z"></path>
              </svg>
            </div>
            <h3 class="text-sm font-bold text-white/90 uppercase tracking-wider">Économies</h3>
          </div>
          
          <div class="mb-4">
            <span class="text-4xl font-bold text-white">234 €</span>
            <p class="text-sm text-white/80 mt-1">estimées ce mois</p>
          </div>
          
          <div class="flex items-center gap-2 text-sm font-medium text-white bg-white/20 backdrop-blur-sm w-fit px-3 py-1.5 rounded-full">
            <span>vs baseline</span>
          </div>
        </div>
      </div>
    </div>

    <!-- Chart & Top Performers Section -->
    <div class="grid grid-cols-1 lg:grid-cols-3 gap-6">
      <!-- Chart Section -->
      <div class="lg:col-span-2 bg-white rounded-2xl shadow-lg border border-gray-100 p-6 hover:shadow-xl transition-shadow duration-300">
        <div class="flex items-center justify-between mb-6">
          <h2 class="text-xl font-bold text-gray-900 flex items-center gap-3">
            <div class="w-10 h-10 bg-gradient-to-br from-nera-600 to-accent-cyan rounded-xl flex items-center justify-center">
              <svg class="w-5 h-5 text-white" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 19v-6a2 2 0 00-2-2H5a2 2 0 00-2 2v6a2 2 0 002 2h2a2 2 0 002-2zm0 0V9a2 2 0 012-2h2a2 2 0 012 2v10m-6 0a2 2 0 002 2h2a2 2 0 002-2m0 0V5a2 2 0 012-2h2a2 2 0 012 2v14a2 2 0 01-2 2h-2a2 2 0 01-2-2z"></path>
              </svg>
            </div>
            Consommation (30 derniers jours)
          </h2>
          <select class="px-4 py-2 text-sm border-gray-200 rounded-xl focus:ring-2 focus:ring-nera-600 focus:border-nera-600 bg-gray-50 hover:bg-gray-100 transition-colors cursor-pointer">
            <option>Cette semaine</option>
            <option>Ce mois</option>
            <option>Cette année</option>
          </select>
        </div>
        
        <!-- Animated Chart -->
        <div class="h-72 flex items-end justify-between gap-2 px-2">
          <div v-for="(height, i) in chartData" :key="i" 
               class="group relative w-full rounded-t-lg transition-all duration-500 cursor-pointer"
               :class="height > 70 ? 'bg-gradient-to-t from-nera-600 to-nera-400' : 'bg-gradient-to-t from-nera-200 to-nera-100'"
               :style="{ 
                 height: `${height}%`,
                 animationDelay: `${i * 50}ms`,
                 transform: 'scaleY(0)',
                 animation: 'scaleY 0.5s ease-out forwards'
               }"
               @mouseenter="hoveredBar = i"
               @mouseleave="hoveredBar = null"
          >
            <!-- Tooltip -->
            <div v-if="hoveredBar === i" 
                 class="absolute -top-12 left-1/2 -translate-x-1/2 bg-nera-950 text-white text-xs py-2 px-3 rounded-lg shadow-xl whitespace-nowrap animate-scale-in z-10">
              <div class="font-bold">{{ Math.floor(height * 0.6) }} kWh</div>
              <div class="text-nera-300 text-[10px]">{{ i + 1 }} Déc</div>
              <div class="absolute bottom-0 left-1/2 -translate-x-1/2 translate-y-1/2 w-2 h-2 bg-nera-950 rotate-45"></div>
            </div>
          </div>
        </div>
        
        <div class="flex justify-between mt-4 text-xs text-gray-400 px-2">
          <span>1 Déc</span>
          <span>5 Déc</span>
          <span>10 Déc</span>
          <span>15 Déc</span>
          <span>20 Déc</span>
          <span>25 Déc</span>
          <span>30 Déc</span>
        </div>
      </div>

      <!-- Top Performers -->
      <div class="bg-white rounded-2xl shadow-lg border border-gray-100 p-6 hover:shadow-xl transition-shadow duration-300">
        <h2 class="text-xl font-bold text-gray-900 mb-6 flex items-center gap-3">
          <div class="w-10 h-10 bg-gradient-to-br from-yellow-500 to-orange-500 rounded-xl flex items-center justify-center animate-float">
            <svg class="w-5 h-5 text-white" fill="currentColor" viewBox="0 0 24 24">
              <path d="M12 2l3.09 6.26L22 9.27l-5 4.87 1.18 6.88L12 17.77l-6.18 3.25L7 14.14 2 9.27l6.91-1.01L12 2z"/>
            </svg>
          </div>
          Top 5 Eco-Performers
        </h2>
        
        <div class="space-y-3">
          <div v-if="topPerformers.length === 0" class="text-center py-8 text-gray-500 text-sm italic">
            Chargement du classement...
          </div>
          <div v-for="(performer, index) in topPerformers" :key="index"
               class="group flex items-center justify-between p-4 rounded-xl transition-all duration-300 cursor-pointer hover:scale-105"
               :class="index === 0 ? 'bg-gradient-to-r from-yellow-50 to-orange-50 border-2 border-yellow-200 shadow-lg' : 'bg-gray-50 hover:bg-gray-100'"
               :style="{ animationDelay: `${index * 100}ms` }">
            <div class="flex items-center gap-3">
              <span class="text-2xl group-hover:scale-125 transition-transform duration-300">
                {{ index === 0 ? '🥇' : (index === 1 ? '🥈' : (index === 2 ? '🥉' : '👤')) }}
              </span>
              <div>
                <p class="text-sm font-bold text-gray-900">{{ performer.appName || 'Application' }}</p>
                <p class="text-xs text-gray-500">Conso: {{ performer.energyConsumptionKwh?.toFixed(1) }} kWh</p>
              </div>
            </div>
            <div class="text-right">
              <span class="block text-lg font-bold bg-gradient-to-r from-nera-800 to-nera-600 bg-clip-text text-transparent">
                {{ performer.percentageOfTotal?.toFixed(1) }}%
              </span>
              <span class="block text-xs font-medium text-nera-600">
                Position #{{ performer.rank || index + 1 }}
              </span>
            </div>
          </div>
          
          <button class="w-full text-center text-sm text-nera-600 font-medium hover:text-nera-700 mt-4 py-2 hover:bg-nera-50 rounded-xl transition-all duration-300 flex items-center justify-center gap-2 group">
            Voir le classement complet 
            <svg class="w-4 h-4 group-hover:translate-x-1 transition-transform" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 5l7 7-7 7"></path>
            </svg>
          </button>
        </div>
      </div>
    </div>

    <!-- Alerts & Recommendations -->
    <div class="grid grid-cols-1 lg:grid-cols-2 gap-6">
      <!-- Active Alerts -->
      <div class="bg-white rounded-2xl shadow-lg border border-gray-100 p-6 hover:shadow-xl transition-shadow duration-300">
        <div class="flex items-center justify-between mb-6">
          <h2 class="text-xl font-bold text-gray-900 flex items-center gap-3">
            <div class="w-10 h-10 bg-gradient-to-br from-red-600 to-orange-600 rounded-xl flex items-center justify-center animate-pulse">
              <svg class="w-5 h-5 text-white" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 9v2m0 4h.01m-6.938 4h13.856c1.54 0 2.502-1.667 1.732-3L13.732 4c-.77-1.333-2.694-1.333-3.464 0L3.34 16c-.77 1.333.192 3 1.732 3z"></path>
              </svg>
            </div>
            Alertes Actives
            <span class="bg-red-500 text-white text-xs px-2.5 py-1 rounded-full font-bold animate-pulse">3</span>
          </h2>
        </div>

        <div class="space-y-4">
          <div v-for="(alert, index) in alerts" :key="index"
               class="group border-l-4 pl-4 py-3 rounded-r-xl hover:bg-gray-50 transition-all duration-300 cursor-pointer hover:translate-x-2"
               :class="alert.borderColor"
               :style="{ animationDelay: `${index * 100}ms` }">
            <div class="flex justify-between items-start gap-4">
              <div class="flex-1">
                <p class="text-xs font-bold uppercase tracking-wider mb-1" :class="alert.textColor">{{ alert.level }}</p>
                <p class="text-gray-900 font-medium">{{ alert.message }}</p>
                <p class="text-xs text-gray-500 mt-1">{{ alert.time }}</p>
              </div>
              <div class="flex gap-2 opacity-0 group-hover:opacity-100 transition-opacity">
                <button class="text-xs bg-gray-100 hover:bg-gray-200 text-gray-700 px-3 py-1.5 rounded-lg transition-colors font-medium">Voir</button>
                <button class="text-xs px-3 py-1.5 rounded-lg transition-colors font-medium"
                        :class="alert.buttonClass">
                  Acquitter
                </button>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- AI Recommendations -->
      <div class="relative overflow-hidden bg-gradient-to-br from-nera-50 via-white to-nera-50 rounded-2xl shadow-lg border border-nera-200 p-6 hover:shadow-xl transition-all duration-300">
        <!-- Animated Background -->
        <div class="absolute top-0 right-0 w-64 h-64 bg-gradient-to-br from-nera-600/5 to-accent-cyan/5 rounded-full blur-3xl animate-float"></div>
        
        <div class="relative">
          <div class="flex items-center justify-between mb-6">
            <h2 class="text-xl font-bold text-gray-900 flex items-center gap-3">
              <div class="w-10 h-10 bg-gradient-to-br from-nera-600 to-accent-cyan rounded-xl flex items-center justify-center animate-glow">
                <svg class="w-5 h-5 text-white" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9.663 17h4.673M12 3v1m6.364 1.636l-.707.707M21 12h-1M4 12H3m3.343-5.657l-.707-.707m2.828 9.9a5 5 0 117.072 0l-.548.547A3.374 3.374 0 0014 18.469V19a2 2 0 11-4 0v-.531c0-.895-.356-1.754-.988-2.386l-.548-.547z"></path>
                </svg>
              </div>
              Recommandations IA
            </h2>
          </div>

          <div class="space-y-4">
            <div v-for="(rec, index) in recommendations" :key="index"
                 class="group bg-white p-5 rounded-xl shadow-sm border border-gray-100 hover:border-nera-300 hover:shadow-lg transition-all duration-300 cursor-pointer hover:scale-105"
                 :style="{ animationDelay: `${index * 100}ms` }">
              <div class="flex justify-between items-start gap-4 mb-2">
                <h4 class="font-bold text-gray-900 flex-1 group-hover:text-nera-700 transition-colors">{{ rec.title }}</h4>
                <span class="text-sm font-bold text-green-600 bg-green-50 px-3 py-1.5 rounded-lg whitespace-nowrap group-hover:scale-110 transition-transform">
                  {{ rec.savings }}
                </span>
              </div>
              <p class="text-sm text-gray-600">{{ rec.description }}</p>
            </div>
            
            <button class="w-full py-3 bg-gradient-to-r from-nera-800 to-nera-600 hover:from-nera-700 hover:to-nera-500 text-white text-sm font-bold rounded-xl transition-all duration-300 shadow-lg shadow-nera-600/30 hover:shadow-nera-600/50 hover:scale-105 flex items-center justify-center gap-2 group">
              <svg class="w-5 h-5 group-hover:rotate-90 transition-transform duration-300" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M13 10V3L4 14h7v7l9-11h-7z"></path>
              </svg>
              Appliquer toutes les recommandations
            </button>
          </div>
        </div>
      </div>
    </div>
    
    <!-- Floating AI Assistant -->
    <div class="fixed bottom-8 right-8 z-50 animate-float">
      <button class="group flex items-center gap-3 bg-gradient-to-r from-nera-950 to-nera-800 hover:from-nera-900 hover:to-nera-700 text-white px-6 py-4 rounded-2xl shadow-2xl transition-all hover:scale-110 hover:shadow-nera-950/50 border border-nera-700">
        <span class="relative flex h-3 w-3">
          <span class="animate-ping absolute inline-flex h-full w-full rounded-full bg-green-400 opacity-75"></span>
          <span class="relative inline-flex rounded-full h-3 w-3 bg-green-500"></span>
        </span>
        <span class="font-bold">Assistant IA</span>
        <span class="bg-nera-700 text-xs px-2.5 py-1 rounded-lg font-bold group-hover:bg-accent-cyan group-hover:scale-110 transition-all">
          3 news
        </span>
      </button>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted, computed } from 'vue'
import { useAuthStore } from '@/stores/authStore'
import analyticsService from '@/services/analyticsService'
import alertingService from '@/services/alertingService'

const authStore = useAuthStore()
const hoveredBar = ref(null)
const chartData = ref([])
const carbonData = ref({ totalKgCO2: 0, totalKwh: 0, period: '', vsLastMonth: 'N/A' })

const topPerformers = ref([])

const alerts = ref([
  { 
    level: 'Critique', 
    message: 'PC-DEV-042 consomme 180% du normal',
    time: 'Depuis: 2h',
    borderColor: 'border-red-500',
    textColor: 'text-red-500',
    buttonClass: 'bg-red-50 hover:bg-red-100 text-red-600'
  },
  { 
    level: 'Warning', 
    message: '5 PCs allumés ce weekend',
    time: 'Depuis: 48h',
    borderColor: 'border-orange-400',
    textColor: 'text-orange-500',
    buttonClass: 'bg-orange-50 hover:bg-orange-100 text-orange-600'
  },
  { 
    level: 'Info', 
    message: 'Serveur backup programmé à 14h',
    time: 'Suggestion: déplacer à 22h',
    borderColor: 'border-blue-400',
    textColor: 'text-blue-500',
    buttonClass: 'bg-blue-50 hover:bg-blue-100 text-blue-600'
  },
])

const recommendations = ref([])

onMounted(async () => {
  // Fetch real Eco-Score history for a generic device (for demo)
  try {
    const scores = await analyticsService.getDeviceScores('550e8400-e29b-41d4-a716-446655440000')
    chartData.value = scores.slice(0, 30).map(s => s.score).reverse()
    
    // Fetch Carbon Footprint if user has a companyId
    if (authStore.user?.companyId) {
      const footprint = await analyticsService.getCarbonFootprint(authStore.user.companyId)
      carbonData.value = footprint
    }

    // Fetch Ranking
    const ranking = await analyticsService.getRanking(authStore.user?.companyId)
    topPerformers.value = ranking.slice(0, 5)

    // Fetch recommendations
    const recommendationsData = await analyticsService.getRecommendations(authStore.user?.companyId)
    if (recommendationsData && recommendationsData.length > 0) {
      recommendations.value = recommendationsData
    }

    // Fetch Active Alerts (Real API)
    const activeAlerts = await alertingService.getAlerts()
    if (activeAlerts && activeAlerts.length > 0) {
      alerts.value = activeAlerts.slice(0, 3).map(a => ({
        id: a.id,
        level: a.severity || 'INFO',
        message: a.message,
        time: a.createdAt ? new Date(a.createdAt).toLocaleTimeString([], {hour: '2-digit', minute:'2-digit'}) : 'À l\'instant',
        borderColor: a.severity === 'CRITICAL' ? 'border-red-500' : (a.severity === 'WARNING' ? 'border-orange-400' : 'border-blue-400'),
        textColor: a.severity === 'CRITICAL' ? 'text-red-500' : (a.severity === 'WARNING' ? 'text-orange-500' : 'text-blue-500'),
        buttonClass: a.severity === 'CRITICAL' ? 'bg-red-50 hover:bg-red-100 text-red-600' : (a.severity === 'WARNING' ? 'bg-orange-50 hover:bg-orange-100 text-orange-600' : 'bg-blue-50 hover:bg-blue-100 text-blue-600')
      }))
    }
  } catch (err) {
    console.error('Failed to fetch dashboard data:', err)
  }
})

const currentMonthYear = computed(() => {
  const date = new Date()
  return date.toLocaleDateString('fr-FR', { month: 'long', year: 'numeric' })
})
</script>