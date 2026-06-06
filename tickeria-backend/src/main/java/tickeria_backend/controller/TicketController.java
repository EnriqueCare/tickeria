/**
 * TECNOLOGÍA: Spring Web (REST Controller) / CORS
 * PROPÓSITO: Capa intermedia que expone las URLs endpoints (/api/tickets) para recibir peticiones HTTP.
 * Habilita @CrossOrigin para autorizar de manera segura la comunicación con el puerto del Frontend (Vue).
 */

package tickeria_backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity; // IMPORTANTE: Agregamos esto para responder al Eliminar
import org.springframework.web.bind.annotation.*;
import tickeria_backend.model.Ticket;
import tickeria_backend.repository.TicketRepository;

import java.util.List;

@RestController
@RequestMapping("/api/tickets")  // Pal los datos json
@CrossOrigin(origins = "http://localhost:5173") // Pa que me acepte los datos del vue
public class TicketController {

    @Autowired
    private TicketRepository ticketRepository; 

    // 1. Obtener el tablero completo (todas las columnas juntas)
    @GetMapping
    public List<Ticket> listarTickets() {
        return ticketRepository.findAllByOrderByOrdenAsc();
    }

    // 2. EndPoint para entrar a las pestañas individuales (Por hacer, En progreso, Completadas)
    // Ejemplo: http://localhost:8080/api/tickets/estado/POR_HACER
    // Separa cada lista por estado, convierte en mayúsculas para evitar errores.
    @GetMapping("/estado/{estado}")
    public List<Ticket> listarPorEstado(@PathVariable String estado) {
        return ticketRepository.findByEstadoOrderByOrdenAsc(estado.toUpperCase());
    }

    // 3. Crear un ticket nuevo
    // Ejecuta un comando INSERT INTO en MySQL 
    // Guarda el ticket nuevo. Devuelve el ticket recién creado (ahora con un ID asignado por la base de datos).
    @PostMapping
    public Ticket crearTicket(@RequestBody Ticket ticket) {
        return ticketRepository.save(ticket);
    }

    // 4. ACTUALIZADO: Actualizar ticket (Sirve para Drag & Drop y para la ventana de Editar)
    // Checa las actualizaciones por el ID, mete los nuevos datos y avienta un update
    @PutMapping("/{id}")
    public Ticket actualizarTicket(@PathVariable Long id, @RequestBody Ticket datosNuevos) {
        return ticketRepository.findById(id)
                .map(ticket -> {
                    // Actualiza posición y estado (Para el Drag & Drop)
                    ticket.setEstado(datosNuevos.getEstado());
                    ticket.setOrden(datosNuevos.getOrden());
                    
                    // Actualiza contenido (Para cuando edites el texto del ticket)
                    ticket.setPrioridad(datosNuevos.getPrioridad());
                    ticket.setTitulo(datosNuevos.getTitulo());
                    ticket.setDescripcion(datosNuevos.getDescripcion());
                    ticket.setCliente(datosNuevos.getCliente());
                    
                    return ticketRepository.save(ticket);
                }).orElseThrow(() -> new RuntimeException("No se encontró el ticket con ID: " + id));
    }

    // 5. NUEVO: Endpoint para Eliminar un ticket
    // Busca por el ID, si lo encuentra lanza un DELETE a MySQL, si no, devuelve un error 404
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarTicket(@PathVariable Long id) {
        if (!ticketRepository.existsById(id)) {
            return ResponseEntity.notFound().build(); // Devuelve 404 si alguien intenta borrar un ID que no existe
        }
        
        ticketRepository.deleteById(id);
        return ResponseEntity.noContent().build(); // Devuelve 204 (Éxito, borrado sin contenido de respuesta)
    }
}