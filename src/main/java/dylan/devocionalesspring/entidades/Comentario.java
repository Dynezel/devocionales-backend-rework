package dylan.devocionalesspring.entidades;

import dylan.devocionalesspring.dto.DevocionalDTO;
import dylan.devocionalesspring.dto.MeGustaDTO;
import dylan.devocionalesspring.dto.UsuarioDTO;
import dylan.devocionalesspring.dto.UsuarioParaComentario;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
public class Comentario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Lob
    private String texto;

    private LocalDate fechaCreacion;

    @ManyToOne
    @JoinColumn(name = "autor_id_usuario")
    private Usuario autor;

    @ManyToOne
    @JoinColumn(name = "devocional_id")
    private Devocional devocional;

    public UsuarioDTO transformarAUsuarioDTO(Usuario autor) {
        return new UsuarioDTO(autor.getIdUsuario(),
                autor.getNombre(),
                autor.getEmail(),
                autor.getEmail(),
                autor.getNombreUsuario(),
                autor.getBiografia(),
                autor.getCelular(),
                autor.getContrasenia(),
                autor.getFotoPerfil(),
                autor.getBannerPerfil(),
                autor.getRol());
    }
    public UsuarioParaComentario transformarAUsuarioParaComentario(Usuario autor) {
        return new UsuarioParaComentario(autor.getIdUsuario(),
                autor.getNombre(),
                autor.getEmail(),
                autor.getFotoPerfil(),
                autor.getRol());
    }

    public DevocionalDTO transformarADevocionalDTO(Devocional devocional) {
        return new DevocionalDTO(
                devocional.getId(), devocional.getTitulo(), devocional.getContenido(),
                devocional.getFechaCreacion(), devocional.getVistas(),
                devocional.getMeGustas().stream().map(MeGustaDTO::new).toList(), devocional.hacerComentarioSinDevocional(devocional.getComentarios())
        );
    }
}
