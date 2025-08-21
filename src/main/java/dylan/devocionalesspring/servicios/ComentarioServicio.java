package dylan.devocionalesspring.servicios;

import com.sun.jdi.IntegerValue;
import dylan.devocionalesspring.dto.ComentarioDTO;
import dylan.devocionalesspring.dto.ComentarioSinDevocional;
import dylan.devocionalesspring.dto.UsuarioDTO;
import dylan.devocionalesspring.entidades.Comentario;
import dylan.devocionalesspring.entidades.Devocional;
import dylan.devocionalesspring.entidades.Notificacion;
import dylan.devocionalesspring.entidades.Usuario;
import dylan.devocionalesspring.repositorios.ComentarioRepositorio;
import dylan.devocionalesspring.repositorios.DevocionalRepositorio;
import dylan.devocionalesspring.repositorios.NotificacionRepositorio;
import dylan.devocionalesspring.repositorios.UsuarioRepositorio;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import static java.lang.String.valueOf;

@Service
public class ComentarioServicio {

    @Autowired
    private ComentarioRepositorio comentarioRepositorio;

    @Autowired
    private NotificacionServicio notificacionServicio;

    @Autowired
    private UsuarioRepositorio usuarioRepositorio;

    @Autowired
    private UsuarioServicio usuarioServicio;

    @Autowired
    private DevocionalRepositorio devocionalRepositorio;

    @Autowired
    private NotificacionRepositorio notificacionRepositorio;

    @Transactional
    public List<ComentarioSinDevocional> obtenerComentariosPorDevocional(int devocionalId) {
        Devocional devocional = devocionalRepositorio.findById(devocionalId)
                .orElseThrow(() -> new IllegalArgumentException("Devocional no encontrado"));

        return devocional.getComentarios()
                .stream()
                .map(ComentarioSinDevocional::new)
                .toList();
    }


    @Transactional
    public ComentarioDTO crearComentario(String email, int devocionalId, Comentario comentario, Long usuarioReceptorId) throws Exception {
        Usuario usuario = usuarioServicio.obtenerPerfilUsuario(email);

        Devocional devocional = devocionalRepositorio.findById(devocionalId)
                .orElseThrow(() -> new Exception("Devocional no encontrado"));

        comentario.setFechaCreacion(LocalDate.now());
        comentario.setAutor(usuario);
        comentario.setDevocional(devocional);

        // Primero guardamos el comentario en la base de datos
        Comentario comentarioGuardado = comentarioRepositorio.save(comentario);

        // Luego añadimos el comentario a las colecciones de usuario y devocional
        usuario.getComentarios().add(comentarioGuardado);
        devocional.getComentarios().add(comentarioGuardado);

        // Guardamos las relaciones
        usuarioRepositorio.save(usuario);
        devocionalRepositorio.save(devocional);

        if (!usuario.getIdUsuario().equals(usuarioReceptorId)) { // Evitar notificación si el usuario comenta en su propio devocional
            // URL de notificación para dirigir al devocional comentado
            String urlNotificacion = "/devocional/" + devocionalId + "?autorId=" + usuarioReceptorId;

            // Buscar si ya existe una notificación de comentario en este devocional
            Optional<Notificacion> notificacionExistente = notificacionRepositorio.findByTipoAndUsuarioEmisorIdAndUrl(
                    "comentario", usuario.getIdUsuario(), urlNotificacion
            );

            if(notificacionExistente.isEmpty()) {
                // Crear una nueva notificación si no existe una previa
                notificacionServicio.crearNotificacion(
                        "comentario",
                        usuario.getNombre() + " ha comentado en tu devocional",
                        Collections.singletonList(usuarioReceptorId),
                        usuario.getIdUsuario(),
                        urlNotificacion
                );
            }
        }

        return new ComentarioDTO(comentarioGuardado);
    }


    @Transactional
    public ComentarioDTO actualizarComentario(Comentario comentario) {
        comentario = comentarioRepositorio.findById(comentario.getId()).orElseThrow(() -> new IllegalArgumentException("Comentario no encontrado"));
        comentario.setTexto(comentario.getTexto());
        comentario.setFechaCreacion(comentario.getFechaCreacion());
        return new ComentarioDTO(comentarioRepositorio.save(comentario));
    }


    @Transactional
    public void eliminarComentario(Long comentarioId) throws Exception {
        Comentario comentario = comentarioRepositorio.findById(comentarioId)
                .orElseThrow(() -> new Exception("Comentario no encontrado"));

        // Primero, eliminamos el comentario de la lista de comentarios en el usuario
        comentario.getAutor().getComentarios().remove(comentario);
        usuarioRepositorio.save(comentario.getAutor());

        // Luego, eliminamos el comentario de la lista de comentarios en el devocional
        comentario.getDevocional().getComentarios().remove(comentario);
        devocionalRepositorio.save(comentario.getDevocional());

        // Finalmente, eliminamos el comentario de la base de datos
        comentarioRepositorio.delete(comentario);
    }

    @Transactional
    public void eliminarComentariosDeDevocional(int devocionalId) throws Exception {
        Devocional devocional = devocionalRepositorio.findById(devocionalId)
                .orElseThrow(() -> new Exception("Devocional no encontrado"));

        // Iterar sobre todos los comentarios del devocional
        for (Comentario comentario : devocional.getComentarios()) {
            eliminarComentario(comentario.getId());
        }
    }

    @Transactional
    public void eliminarComentariosPorDevocional(int devocionalId) throws Exception {
        Devocional devocional = devocionalRepositorio.findById(devocionalId)
                .orElseThrow(() -> new Exception("Devocional no encontrado"));

        // Iterar sobre los comentarios y eliminar las referencias en usuarios y devocional
        for (Comentario comentario : devocional.getComentarios()) {
            // Eliminar la referencia del comentario en la lista de comentarios del usuario
            comentario.getAutor().getComentarios().remove(comentario);
            usuarioRepositorio.save(comentario.getAutor());
        }

        // Ahora se pueden eliminar los comentarios de la base de datos
        comentarioRepositorio.deleteAll(devocional.getComentarios());

        // Limpiar la lista de comentarios en el devocional
        devocional.getComentarios().clear();
        devocionalRepositorio.save(devocional);
    }

    @Transactional
    public Comentario obtenerComentarioPorId(Long id) {
        return comentarioRepositorio.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Comentario no encontrado"));
    }

}