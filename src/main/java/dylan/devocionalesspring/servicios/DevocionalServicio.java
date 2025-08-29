package dylan.devocionalesspring.servicios;

import dylan.devocionalesspring.dto.DetallesDevocionalConAutor;
import dylan.devocionalesspring.dto.DevocionalConAutor;
import dylan.devocionalesspring.dto.DevocionalParaLista;
import dylan.devocionalesspring.entidades.*;
import dylan.devocionalesspring.repositorios.*;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class DevocionalServicio {

    @Autowired
    private DevocionalRepositorio devocionalRepositorio;
    @Autowired
    private NotificacionRepositorio notificacionRepositorio;
    @Autowired
    private UsuarioRepositorio usuarioRepositorio;
    @Autowired
    private ComentarioRepositorio comentarioRepositorio;

    @Autowired
    private AmistadRepositorio amistadRepositorio;
    @Autowired
    private ComentarioServicio comentarioServicio;

    @Transactional
    public DevocionalConAutor crearDevocional(String titulo, String contenido, LocalDateTime fechaCreacion, String email) {
        Devocional devocional = new Devocional();
        devocional.setTitulo(titulo);
        devocional.setContenido(contenido);
        devocional.setFechaCreacion(fechaCreacion);
        Usuario usuario = usuarioRepositorio.buscarPorEmail(email);
        usuario.addDevocional(devocional);
        usuarioRepositorio.save(usuario);
        return new DevocionalConAutor(devocional);
    }

    @Transactional
    public void incrementarVistas(Long devocionalId) {
        devocionalRepositorio.incrementarVistas(devocionalId);
    }

    @Transactional
    public boolean modificarDevocional(Long id, String titulo, String contenido) {
        Optional<Devocional> respuesta = devocionalRepositorio.findById(id);
        if (respuesta.isPresent()) {
            Devocional devocional = respuesta.get();
            devocional.setTitulo(titulo);
            devocional.setContenido(contenido);

            devocionalRepositorio.save(devocional);
            return true;
        } else {
            return false;
        }
    }

    public List<Devocional> obtenerTodosDevocionales() {
        return devocionalRepositorio.findAll();
    }

    public DetallesDevocionalConAutor obtenerDevocionalPorId(Long id) {
        return devocionalRepositorio.findById(id)
                .map(DetallesDevocionalConAutor::new) // crea el DTO si existe
                .orElseThrow(() -> new EntityNotFoundException("Devocional con id " + id + " no encontrado"));
    }
    public Devocional obtenerPorId(Long id) {
        return devocionalRepositorio.findById(id).orElseThrow(() -> new RuntimeException("Devocional no encontrado"));
    }

    public Usuario obtenerUsuarioPorId(Long idUsuario) {
        return usuarioRepositorio.findById(idUsuario).orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
    }

    public List<DevocionalParaLista> obtenerDevocionalesPorFecha() {
        return devocionalRepositorio.findAllByOrderByFechaCreacionDesc();
    }

    @Transactional
    public void eliminarDevocional(Long id) throws Exception {
        Optional<Devocional> devocionalOpt = devocionalRepositorio.findById(id);
        if (devocionalOpt.isPresent()) {
            Devocional devocional = devocionalOpt.get();

            // Elimina los comentarios asociados utilizando el servicio de Comentario
            for (Comentario comentario : devocional.getComentarios()) {
                comentarioServicio.eliminarComentario(comentario.getId());
            }

            // Elimina el devocional
            devocionalRepositorio.delete(devocional);
        } else {
            throw new Exception("Devocional no encontrado");
        }
    }
}