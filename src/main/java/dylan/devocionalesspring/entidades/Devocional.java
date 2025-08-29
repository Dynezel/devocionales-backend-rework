package dylan.devocionalesspring.entidades;

import dylan.devocionalesspring.dto.ComentarioSinDevocional;
import dylan.devocionalesspring.dto.UsuarioDTO;
import dylan.devocionalesspring.dto.UsuarioSinDetalles;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Entity
@Data
@NoArgsConstructor
public class Devocional {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titulo;
    private String contenido;
    private LocalDateTime fechaCreacion;

    @Column(nullable = false)
    private int vistas = 0;

    @ManyToOne
    @JoinColumn(name = "autor_id_usuario")
    private Usuario autor;

    @OneToMany(mappedBy = "devocional", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<MeGusta> meGustas = new ArrayList<>();

    @OneToMany(mappedBy = "devocional" ,fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Comentario> comentarios = new ArrayList<>();

    // Método para agregar un comentario a la lista
    public void agregarComentario(Comentario comentario) {
        comentarios.add(comentario);
    }
    public UsuarioDTO hacerAutorDTO(Usuario autor) {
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

    public UsuarioSinDetalles hacerAutorDTOSinDetalles(Usuario autor) {
        return new UsuarioSinDetalles(autor.getIdUsuario(),
                autor.getNombre(),
                autor.getEmail());
    }

    public List<ComentarioSinDevocional> hacerComentarioSinDevocional(List<Comentario> comentarios) {
        return comentarios.stream()
                .map(ComentarioSinDevocional::new) // usa el constructor que recibe Comentario
                .collect(Collectors.toList());
    }

    public void addMeGusta(MeGusta meGusta) {
        meGustas.add(meGusta);
        meGusta.setDevocional(this);
    }
}

