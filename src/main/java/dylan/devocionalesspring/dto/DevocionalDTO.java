package dylan.devocionalesspring.dto;

import dylan.devocionalesspring.entidades.Comentario;
import dylan.devocionalesspring.entidades.Devocional;
import dylan.devocionalesspring.entidades.MeGusta;

import java.time.LocalDateTime;
import java.util.List;

public record DevocionalDTO(Long id,
                            String titulo,
                            String contenido,
                            LocalDateTime fechaCreacion,
                            int vistas,
                            List<MeGustaDTO> meGustas,
                            List<ComentarioSinDevocional> comentarios) {
    public DevocionalDTO(Devocional devocional) {
        this(
                devocional.getId(), devocional.getTitulo(), devocional.getContenido(),
                devocional.getFechaCreacion(), devocional.getVistas(),
                devocional.getMeGustas().stream().map(MeGustaDTO::new).toList(), devocional.hacerComentarioSinDevocional(devocional.getComentarios())
        );
    }

}