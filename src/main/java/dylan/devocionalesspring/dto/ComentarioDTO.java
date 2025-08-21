package dylan.devocionalesspring.dto;

import dylan.devocionalesspring.entidades.Comentario;
import dylan.devocionalesspring.entidades.Devocional;
import dylan.devocionalesspring.entidades.Usuario;
import jakarta.persistence.Lob;

import java.time.LocalDate;
import java.util.List;

public record ComentarioDTO(Long id,
        String texto,
        LocalDate fechaCreacion,
        UsuarioDTO usuario,
        DevocionalDTO devocional) {

    public ComentarioDTO(Comentario comentario) {
        this(comentario.getId(), comentario.getTexto(), comentario.getFechaCreacion(),
             comentario.transformarAUsuarioDTO(comentario.getAutor()),
             comentario.transformarADevocionalDTO(comentario.getDevocional()));
    }
}
