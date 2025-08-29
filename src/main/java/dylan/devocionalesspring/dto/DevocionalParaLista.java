package dylan.devocionalesspring.dto;

import dylan.devocionalesspring.entidades.Comentario;
import dylan.devocionalesspring.entidades.Devocional;
import dylan.devocionalesspring.entidades.MeGusta;

import java.time.LocalDateTime;
import java.util.List;

public record DevocionalParaLista(
        Long id,
        String titulo,
        LocalDateTime fechaCreacion,
        Long idUsuario) {
    public DevocionalParaLista(Devocional devocional) {
        this(
                devocional.getId(), devocional.getTitulo(), devocional.getFechaCreacion(), devocional.getAutor().getIdUsuario()
        );
    }
}

