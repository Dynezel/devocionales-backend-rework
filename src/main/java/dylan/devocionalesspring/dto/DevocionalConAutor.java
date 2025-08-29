package dylan.devocionalesspring.dto;

import dylan.devocionalesspring.entidades.Comentario;
import dylan.devocionalesspring.entidades.Devocional;
import dylan.devocionalesspring.entidades.MeGusta;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public record DevocionalConAutor(Long id,
                                 String titulo,
                                 String contenido,
                                 LocalDateTime fechaCreacion,
                                 int vistas,
                                 UsuarioDTO autor,
                                 List<MeGusta> meGustas,
                                 List<ComentarioSinDevocional> comentarios) {
    public DevocionalConAutor(Devocional devocional) {
        this(
                devocional.getId(), devocional.getTitulo(), devocional.getContenido(), devocional.getFechaCreacion(), devocional.getVistas(),
                devocional.hacerAutorDTO(devocional.getAutor()), devocional.getMeGustas(), devocional.hacerComentarioSinDevocional(devocional.getComentarios())
        );
    }
    public DevocionalConAutor(Optional<Devocional> devocional) {
        this(
                devocional.get().getId(), devocional.get().getTitulo(), devocional.get().getContenido(), devocional.get().getFechaCreacion(), devocional.get().getVistas(),
                devocional.get().hacerAutorDTO(devocional.get().getAutor()), devocional.get().getMeGustas(), devocional.get().hacerComentarioSinDevocional(devocional.get().getComentarios())
        );
    }
}
