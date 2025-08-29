package dylan.devocionalesspring.servicios;

import dylan.devocionalesspring.entidades.Amistad;
import dylan.devocionalesspring.entidades.Notificacion;
import dylan.devocionalesspring.entidades.Usuario;
import dylan.devocionalesspring.excepciones.UsuarioNoEncontradoExcepcion;
import dylan.devocionalesspring.repositorios.AmistadRepositorio;
import dylan.devocionalesspring.repositorios.NotificacionRepositorio;
import dylan.devocionalesspring.repositorios.UsuarioRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class AmistadServicio {

    @Autowired
    private AmistadRepositorio amistadRepositorio;
    @Autowired
    private UsuarioRepositorio usuarioRepositorio;

    @Autowired
    private NotificacionRepositorio notificacionRepositorio;

    @Autowired
    private NotificacionServicio notificacionServicio;


    public Amistad enviarSolicitudAmistad(Long usuarioId, Long amigoId) throws UsuarioNoEncontradoExcepcion {
        if (amistadRepositorio.findByUsuarioSolicitanteAndUsuarioAmigoAndEstado(new Usuario(usuarioId), new Usuario(amigoId), Amistad.EstadoAmistad.PENDIENTE).isPresent()) {
            throw new IllegalArgumentException("Solicitud de amistad ya enviada.");
        }
        Amistad amistad = new Amistad();
        amistad.setUsuarioSolicitante(new Usuario(usuarioId));
        amistad.setUsuarioAmigo(new Usuario(amigoId));
        amistad.setEstado(Amistad.EstadoAmistad.PENDIENTE);

        Usuario usuarioSolicitante = usuarioRepositorio.buscarPorIdUsuario(usuarioId);

        notificacionServicio.crearNotificacion(
                "solicitudamistad",
                usuarioSolicitante.getNombre() + " Te ha enviado una solicitud de amistad",
                amigoId,
                usuarioId,
                ""
        );

        return amistadRepositorio.save(amistad);
        }


    public void aceptarSolicitudAmistad(Long usuarioId, Long amigoId) {
        // usuarioId: quien recibe la solicitud
        // amigoId: quien envió la solicitud
        Amistad amistad = amistadRepositorio.findByUsuarioSolicitanteAndUsuarioAmigoAndEstado(
                new Usuario(amigoId),  // solicitante
                new Usuario(usuarioId), // receptor/amigo
                Amistad.EstadoAmistad.PENDIENTE
        ).orElseThrow(() -> new IllegalArgumentException("Solicitud de amistad no encontrada."));

        amistad.setEstado(Amistad.EstadoAmistad.ACEPTADA);
        amistadRepositorio.save(amistad);
        notificacionRepositorio.deleteByTipoAndUsuarioEmisorIdAndUrl("solicitudamistad", amigoId, "");
    }

    public void rechazarSolicitudAmistad(Long usuarioId, Long amigoId) {
        amistadRepositorio.findByUsuarioSolicitanteAndUsuarioAmigoAndEstado(new Usuario(usuarioId), new Usuario(amigoId), Amistad.EstadoAmistad.PENDIENTE)
                .ifPresent(amistadRepositorio::delete);
        notificacionRepositorio.deleteByTipoAndUsuarioEmisorIdAndUrl("solicitudamistad", amigoId, "");
    }


    public void eliminarAmistad(Long usuarioId, Long amigoId) {
        Usuario usuario = usuarioRepositorio.findById(usuarioId)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        Usuario amigo = usuarioRepositorio.findById(amigoId)
                .orElseThrow(() -> new RuntimeException("Amigo no encontrado"));

        Optional<Amistad> amistadOpt = amistadRepositorio.findAmistadAceptadaEntre(usuario, amigo, Amistad.EstadoAmistad.ACEPTADA);
        amistadOpt.ifPresent(amistadRepositorio::delete);
    }
}
