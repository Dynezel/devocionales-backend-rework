package dylan.devocionalesspring.dto;

import dylan.devocionalesspring.entidades.Imagen;

import java.time.LocalDateTime;

public record NotificacionDTO(
        Long id,
        String tipo,
        String mensaje,
        Long usuarioReceptorId,
        Long usuarioEmisorId,
        String nombreEmisor,
        Imagen imagenEmisor,
        String url,
        boolean visto,
        LocalDateTime timestamp
) {}