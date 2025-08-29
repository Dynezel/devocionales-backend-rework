package dylan.devocionalesspring.dto;
import dylan.devocionalesspring.entidades.Comentario;
import dylan.devocionalesspring.entidades.Devocional;
import dylan.devocionalesspring.entidades.MeGusta;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
public record DetallesDevocionalConAutor(
        Long id, String titulo, String contenido, LocalDateTime fechaCreacion,
        int vistas, UsuarioSinDetalles autor, List<MeGustaDTO> meGustas, List<ComentarioSinDevocional> comentarios
) {
    public DetallesDevocionalConAutor(Devocional devocional) {
        this(devocional.getId(), devocional.getTitulo(),
            devocional.getContenido(), devocional.getFechaCreacion(), devocional.getVistas(),
            devocional.hacerAutorDTOSinDetalles(devocional.getAutor()),
            devocional.getMeGustas().stream().map(MeGustaDTO::new).toList(),
            devocional.hacerComentarioSinDevocional(devocional.getComentarios()));
    }
    public DetallesDevocionalConAutor(Optional<Devocional> devocional) {
        this(devocional.get().getId(), devocional.get().getTitulo(), devocional.get().getContenido(),
                devocional.get().getFechaCreacion(), devocional.get().getVistas(),
                devocional.get().hacerAutorDTOSinDetalles(devocional.get().getAutor()),
                devocional.get().getMeGustas().stream().map(MeGustaDTO::new).toList(), devocional.get().hacerComentarioSinDevocional(devocional.get().getComentarios())
        );
    } }