<script setup>
import { computed } from 'vue'

const props = defineProps({
  ticket: Object
})

const emit = defineEmits(['editar', 'eliminar', 'arrastrar'])

const dragStart = (event) => {
  emit('arrastrar', event, props.ticket)
}

// Pasamos los estilos de Tailwind directamente a través de la propiedad 
const clasePorEstado = computed(() => {
  if (props.ticket.estado === 'POR_HACER') {
    return 'animate__animated animate__fadeInUp group relative rounded-xl border border-slate-800 bg-slate-900 p-4 shadow-md transition-all hover:border-purple-500/50 hover:bg-slate-850 cursor-grab active:cursor-grabbing'
  }
  if (props.ticket.estado === 'EN_PROGRESO') {
    return 'animate__animated animate__fadeInUp rounded-xl border border-indigo-900/30 bg-slate-900 p-4 shadow-md transition-all hover:border-indigo-500/50 cursor-grab active:cursor-grabbing'
  }
  if (props.ticket.estado === 'COMPLETADO') {
    return 'animate__animated animate__fadeInUp rounded-xl border border-slate-800 bg-slate-900 p-4 shadow-md opacity-60 transition-all hover:opacity-100 hover:border-emerald-500/50 cursor-grab active:cursor-grabbing'
  }
  return 'animate__animated animate__fadeInUp group relative rounded-xl border border-slate-800 bg-slate-900 p-4 shadow-md transition-all hover:border-purple-500/50 hover:bg-slate-850 cursor-grab active:cursor-grabbing'
})
</script>

<template>
  <div draggable="true" @dragstart="dragStart" :class="clasePorEstado">
    <div class="flex items-center justify-between mb-2">
      <span class="text-xs font-semibold text-slate-500">#{{ ticket.id }}</span>
      <span class="rounded px-2 py-0.5 text-[10px] font-extrabold uppercase tracking-wide" 
            :class="ticket.prioridad === 'Alta' ? 'bg-red-500/10 text-red-400' : (ticket.prioridad === 'Media' ? 'bg-yellow-500/10 text-yellow-400' : 'bg-green-500/10 text-green-400')">
        {{ ticket.prioridad }}
      </span>
    </div>
    
    <h3 class="font-bold text-slate-200 group-hover:text-purple-300 transition-colors"
        :class="{'line-through text-slate-400': ticket.estado === 'COMPLETADO'}">
      {{ ticket.titulo }}
    </h3>
    <p class="mt-2 text-xs text-slate-400">Cliente: <span class="text-slate-300 font-medium">{{ ticket.cliente }}</span></p>
    
    <div class="flex justify-end space-x-3 mt-4 pt-2 border-t border-slate-800/50">
      <button @click="emit('editar', ticket)" class="text-blue-500 hover:text-blue-400 text-xs font-medium transition-colors">✏️ Editar</button>
      <button @click="emit('eliminar', ticket.id)" class="text-red-500 hover:text-red-400 text-xs font-medium transition-colors">🗑️ Eliminar</button>
    </div>
  </div>
</template>