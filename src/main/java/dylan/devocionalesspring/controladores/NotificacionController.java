package dylan.devocionalesspring.controladores;

import dylan.devocionalesspring.dto.NotificacionDTO;
import dylan.devocionalesspring.entidades.Notificacion;
import dylan.devocionalesspring.servicios.NotificacionServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/notificaciones")
public class NotificacionController {

    @Autowired
    private NotificacionServicio notificacionServicio;

    @GetMapping("/{usuarioReceptorId}")
    public List<NotificacionDTO> obtenerNotificaciones(@PathVariable Long usuarioReceptorId) {
        return notificacionServicio.obtenerNotificaciones(usuarioReceptorId);
    }

    @GetMapping("/no-leidas/{usuarioReceptorId}")
    public List<NotificacionDTO> obtenerNotificacionesNoLeidas(@PathVariable Long usuarioReceptorId) {
        return notificacionServicio.obtenerNotificacionesNoLeidas(usuarioReceptorId);
    }

    @PutMapping("/marcar-como-leida/{id}")
    public ResponseEntity<Notificacion> marcarComoLeida(@PathVariable Long id) {
        Notificacion notificacion = notificacionServicio.marcarComoLeida(id);
        return new ResponseEntity<>(notificacion, HttpStatus.OK);
    }

    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<Void> eliminarNotificacion(@PathVariable Long id) {
        notificacionServicio.eliminarNotificacion(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
