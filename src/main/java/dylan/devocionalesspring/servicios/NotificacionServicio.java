package dylan.devocionalesspring.servicios;

import dylan.devocionalesspring.dto.NotificacionDTO;
import dylan.devocionalesspring.entidades.Notificacion;
import dylan.devocionalesspring.entidades.Usuario;
import dylan.devocionalesspring.repositorios.NotificacionRepositorio;
import dylan.devocionalesspring.repositorios.UsuarioRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class NotificacionServicio {

    @Autowired
    private NotificacionRepositorio notificacionRepositorio;

    @Autowired
    private UsuarioRepositorio usuarioRepositorio;

    @Autowired
    private SimpMessagingTemplate messagingTemplate;

    public List<NotificacionDTO> obtenerNotificaciones(Long usuarioId) {
        List<Notificacion> notificaciones = notificacionRepositorio.findByUsuarioReceptorId(usuarioId);
        return notificaciones.stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    public List<NotificacionDTO> obtenerNotificacionesNoLeidas(Long usuarioId) {
        List<Notificacion> notificaciones = notificacionRepositorio.findByUsuarioReceptorIdAndVistoFalse(usuarioId);
        return notificaciones.stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    private NotificacionDTO mapToDTO(Notificacion n) {
        Usuario emisor = usuarioRepositorio.findById(n.getUsuarioEmisorId())
                .orElseThrow(() -> new RuntimeException("Usuario emisor no encontrado"));

        return new NotificacionDTO(
                n.getId(),
                n.getTipo(),
                n.getMensaje(),
                n.getUsuarioReceptorId(),
                n.getUsuarioEmisorId(),
                emisor.getNombre(),
                emisor.getFotoPerfil(),
                n.getUrl(),
                n.isVisto(),
                n.getTimestamp()
        );
    }

    public Notificacion crearNotificacion(String tipo, String mensaje, Long usuarioReceptorId, Long usuarioEmisorId, String url) {
        Notificacion notificacion = new Notificacion();
        notificacion.setTipo(tipo);
        notificacion.setMensaje(mensaje);
        notificacion.setUsuarioReceptorId(usuarioReceptorId);
        notificacion.setUsuarioEmisorId(usuarioEmisorId);
        notificacion.setUrl(url);
        notificacion.setVisto(false);
        notificacion.setTimestamp(LocalDateTime.now());

        Notificacion guardada = notificacionRepositorio.save(notificacion);

        // Enviar notificación por WebSocket
        messagingTemplate.convertAndSendToUser(
                usuarioReceptorId.toString(),
                "/queue/notificaciones",
                mapToDTO(guardada)
        );

        return guardada;
    }

    public Notificacion marcarComoLeida(Long notificacionId) {
        Optional<Notificacion> notificacionOpt = notificacionRepositorio.findById(notificacionId);
        if (notificacionOpt.isPresent()) {
            Notificacion notificacion = notificacionOpt.get();
            notificacion.setVisto(true);
            return notificacionRepositorio.save(notificacion);
        } else {
            throw new RuntimeException("Notificación no encontrada");
        }
    }

    public void eliminarNotificacion(Long id) {
        notificacionRepositorio.deleteById(id);
    }
}
