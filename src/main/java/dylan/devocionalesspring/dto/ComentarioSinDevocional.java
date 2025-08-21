package dylan.devocionalesspring.dto;

import dylan.devocionalesspring.entidades.Comentario;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

public record ComentarioSinDevocional(Long id,
                                      String texto,
                                      LocalDate fechaCreacion,
                                      UsuarioParaComentario usuario) {

    public ComentarioSinDevocional(Comentario comentario) {
        this(comentario.getId(), comentario.getTexto(), comentario.getFechaCreacion(),
                comentario.transformarAUsuarioParaComentario(comentario.getAutor()));
    }

    public List<ComentarioSinDevocional> convertirLista(List<Comentario> comentarios) {
        return comentarios.stream()
                .map(ComentarioSinDevocional::new) // usa el constructor que recibe Comentario
                .collect(Collectors.toList());
    }
}
