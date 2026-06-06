<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import axios from 'axios'
import TicketCard from './TicketCard.vue'
import TicketModal from './TicketModal.vue'

const router = useRouter()

const ticketsPorHacer = ref([])
const ticketsEnProgreso = ref([])
const ticketsCompletados = ref([])

const mostrarModal = ref(false)
const editando = ref(false)
const ticketSeleccionadoId = ref(null)

const formulario = ref({
  titulo: '', descripcion: '', cliente: '', prioridad: 'Media', estado: 'POR_HACER', orden: 1
})

const cargarTickets = async () => {
  try {
    const respuesta = await axios.get('http://localhost:8080/api/tickets')
    const todosLosTickets = respuesta.data
    ticketsPorHacer.value = todosLosTickets.filter(t => t.estado === 'POR_HACER')
    ticketsEnProgreso.value = todosLosTickets.filter(t => t.estado === 'EN_PROGRESO')
    ticketsCompletados.value = todosLosTickets.filter(t => t.estado === 'COMPLETADO')
  } catch (error) {
    console.error('Error al conectar con el backend:', error)
  }
}

const abrirParaCrear = () => {
  editando.value = false
  ticketSeleccionadoId.value = null
  formulario.value = { titulo: '', descripcion: '', cliente: '', prioridad: 'Media', estado: 'POR_HACER', orden: 1 }
  mostrarModal.value = true
}

const prepararEdicion = (ticket) => {
  editando.value = true
  ticketSeleccionadoId.value = ticket.id
  formulario.value = { ...ticket }
  mostrarModal.value = true
}

const eliminarTicket = async (id) => {
  if (confirm('¿Estás seguro de que deseas eliminar este ticket?')) {
    try {
      await axios.delete(`http://localhost:8080/api/tickets/${id}`)
      cargarTickets()
    } catch (error) {
      console.error('Error al eliminar:', error)
    }
  }
}

const guardarTicket = async (datosDesdeElModal) => {
  try {
    if (editando.value) {
      await axios.put(`http://localhost:8080/api/tickets/${ticketSeleccionadoId.value}`, datosDesdeElModal)
    } else {
      await axios.post('http://localhost:8080/api/tickets', datosDesdeElModal)
    }
    mostrarModal.value = false
    cargarTickets()
  } catch (error) {
    console.error('Error al guardar:', error)
  }
}

const iniciarArrastre = (event, ticket) => {
  event.dataTransfer.setData('ticketId', ticket.id)
  event.dataTransfer.effectAllowed = 'move'
}

const soltarTicket = async (event, nuevoEstado) => {
  const ticketId = event.dataTransfer.getData('ticketId')
  const todosLosTickets = [...ticketsPorHacer.value, ...ticketsEnProgreso.value, ...ticketsCompletados.value]
  const ticketMovido = todosLosTickets.find(t => t.id == ticketId)

  if (ticketMovido && ticketMovido.estado !== nuevoEstado) {
    ticketMovido.estado = nuevoEstado
    try {
      await axios.put(`http://localhost:8080/api/tickets/${ticketId}`, ticketMovido)
      cargarTickets()
    } catch (error) {
      console.error('Error al actualizar posición:', error)
    }
  }
}

onMounted(() => cargarTickets())

const handleLogout = () => router.push('/')
</script>

<template>
  <div class="min-h-screen bg-slate-900 text-slate-100">
    <header class="flex items-center justify-between border-b border-slate-800 bg-slate-900/50 px-8 py-4 backdrop-blur-md">
      <div class="flex items-center space-x-3">
        <span class="text-3xl">🆘</span>
        <h1 class="text-2xl font-black tracking-wider text-transparent bg-clip-text bg-gradient-to-r from-purple-400 to-indigo-400">TICKERIA</h1>
      </div>
      <div class="flex items-center space-x-4">
        <span class="text-sm text-slate-400 font-medium">Operador: <strong class="text-purple-300">Admin</strong></span>
        <button @click="handleLogout" class="rounded-lg bg-slate-800 px-4 py-2 text-xs font-bold uppercase tracking-wider text-red-400 transition-colors hover:bg-red-500/10">Cerrar Sesión</button>
      </div>
    </header>

    <main class="p-8">
      <div class="mb-8 flex items-center justify-between">
        <div>
          <h2 class="text-xl font-bold text-white">Tablero de Control</h2>
          <p class="text-sm text-slate-400">Gestiona y supervisa el estado de los reportes activos</p>
        </div>
        <button @click="abrirParaCrear" class="transform rounded-xl bg-gradient-to-r from-purple-600 to-indigo-600 px-5 py-3 text-sm font-bold uppercase tracking-wider text-white shadow-lg shadow-purple-900/20 transition-all hover:scale-105 hover:from-purple-500 hover:to-indigo-500">+ Nuevo Ticket</button>
      </div>

      <div class="grid grid-cols-1 gap-6 md:grid-cols-3">
        <div @dragover.prevent @drop="soltarTicket($event, 'POR_HACER')" class="rounded-2xl border border-slate-800 bg-slate-950/40 p-4 backdrop-blur-sm transition-colors hover:bg-slate-900/50">
          <div class="mb-4 flex items-center justify-between px-2">
            <span class="text-sm font-bold uppercase tracking-widest text-slate-400">⏳ Por Hacer</span>
            <span class="rounded-full px-2.5 py-0.5 text-xs font-bold bg-slate-800 text-slate-300">{{ ticketsPorHacer.length }}</span>
          </div>
          <div class="space-y-3">
            <TicketCard v-for="ticket in ticketsPorHacer" :key="ticket.id" :ticket="ticket" 
              @editar="prepararEdicion" @eliminar="eliminarTicket" @arrastrar="iniciarArrastre" />
          </div>
        </div>

        <div @dragover.prevent @drop="soltarTicket($event, 'EN_PROGRESO')" class="rounded-2xl border border-slate-800 bg-slate-950/40 p-4 backdrop-blur-sm transition-colors hover:bg-slate-900/50">
          <div class="mb-4 flex items-center justify-between px-2">
            <span class="text-sm font-bold uppercase tracking-widest text-indigo-400">⚡ En Progreso</span>
            <span class="rounded-full px-2.5 py-0.5 text-xs font-bold bg-indigo-950 text-indigo-300">{{ ticketsEnProgreso.length }}</span>
          </div>
          <div class="space-y-3">
            <TicketCard v-for="ticket in ticketsEnProgreso" :key="ticket.id" :ticket="ticket" 
              @editar="prepararEdicion" @eliminar="eliminarTicket" @arrastrar="iniciarArrastre" />
          </div>
        </div>

        <div @dragover.prevent @drop="soltarTicket($event, 'COMPLETADO')" class="rounded-2xl border border-slate-800 bg-slate-950/40 p-4 backdrop-blur-sm transition-colors hover:bg-slate-900/50">
          <div class="mb-4 flex items-center justify-between px-2">
            <span class="text-sm font-bold uppercase tracking-widest text-emerald-400">✅ Completados</span>
            <span class="rounded-full px-2.5 py-0.5 text-xs font-bold bg-emerald-950 text-emerald-300">{{ ticketsCompletados.length }}</span>
          </div>
          <div class="space-y-3">
            <TicketCard v-for="ticket in ticketsCompletados" :key="ticket.id" :ticket="ticket" 
              @editar="prepararEdicion" @eliminar="eliminarTicket" @arrastrar="iniciarArrastre" />
          </div>
        </div>
      </div>
    </main>

    <TicketModal 
      :mostrar="mostrarModal" 
      :editando="editando" 
      :datosIniciales="formulario" 
      @cerrar="mostrarModal = false" 
      @guardar="guardarTicket" 
    />
  </div>
</template>