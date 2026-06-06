<script setup>
import { ref, watch } from 'vue'

const props = defineProps({
  mostrar: Boolean,
  editando: Boolean,
  datosIniciales: Object
})

const emit = defineEmits(['cerrar', 'guardar'])

const formulario = ref({ ...props.datosIniciales })

// Sincroniza el formulario interno cada vez que el tablero le pasa datos nuevos
watch(() => props.datosIniciales, (nuevosDatos) => {
  formulario.value = { ...nuevosDatos }
}, { deep: true })

const guardar = () => {
  emit('guardar', formulario.value)
}
</script>

<template>
  <div v-if="mostrar" class="fixed inset-0 z-50 flex items-center justify-center bg-black/70 backdrop-blur-sm transition-opacity">
    <div class="animate__animated animate__zoomIn w-full max-w-md rounded-2xl border border-slate-700 bg-slate-900 p-6 shadow-2xl">
      <h2 class="mb-5 text-xl font-black tracking-wide text-transparent bg-clip-text bg-gradient-to-r from-purple-400 to-indigo-400">
        {{ editando ? 'EDITAR TICKET' : 'CREAR NUEVO TICKET' }}
      </h2>

      <div class="space-y-4">
        <div>
          <label class="mb-1 block text-xs font-bold text-slate-400 uppercase tracking-wider">Título del Reporte</label>
          <input v-model="formulario.titulo" type="text" placeholder="Ej: Falla en servidor..." class="w-full rounded-lg border border-slate-700 bg-slate-950 p-3 text-slate-200 focus:border-purple-500 focus:outline-none focus:ring-1 focus:ring-purple-500" />
        </div>
        <div>
          <label class="mb-1 block text-xs font-bold text-slate-400 uppercase tracking-wider">Cliente / Área</label>
          <input v-model="formulario.cliente" type="text" placeholder="Ej: Recursos Humanos" class="w-full rounded-lg border border-slate-700 bg-slate-950 p-3 text-slate-200 focus:border-purple-500 focus:outline-none focus:ring-1 focus:ring-purple-500" />
        </div>
        <div>
          <label class="mb-1 block text-xs font-bold text-slate-400 uppercase tracking-wider">Prioridad</label>
          <select v-model="formulario.prioridad" class="w-full rounded-lg border border-slate-700 bg-slate-950 p-3 text-slate-200 focus:border-purple-500 focus:outline-none focus:ring-1 focus:ring-purple-500">
            <option value="Baja">Baja (Verde)</option>
            <option value="Media">Media (Amarillo)</option>
            <option value="Alta">Alta (Rojo)</option>
          </select>
        </div>
        <div>
          <label class="mb-1 block text-xs font-bold text-slate-400 uppercase tracking-wider">Descripción detallada</label>
          <textarea v-model="formulario.descripcion" rows="3" placeholder="Describe el problema..." class="w-full rounded-lg border border-slate-700 bg-slate-950 p-3 text-slate-200 focus:border-purple-500 focus:outline-none focus:ring-1 focus:ring-purple-500"></textarea>
        </div>
      </div>

      <div class="mt-6 flex justify-end space-x-3">
        <button @click="emit('cerrar')" class="rounded-lg px-4 py-2 text-sm font-bold text-slate-400 transition-colors hover:bg-slate-800 hover:text-white">Cancelar</button>
        <button @click="guardar" class="rounded-lg bg-gradient-to-r from-purple-600 to-indigo-600 px-6 py-2 text-sm font-bold text-white transition-all hover:scale-105 hover:from-purple-500 hover:to-indigo-500 shadow-lg shadow-purple-900/30">
          {{ editando ? 'Guardar Cambios' : 'Guardar Ticket' }}
        </button>
      </div>
    </div>
  </div>
</template>