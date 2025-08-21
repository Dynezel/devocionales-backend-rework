package dylan.devocionalesspring.dto;

import dylan.devocionalesspring.entidades.Comentario;
import dylan.devocionalesspring.entidades.Imagen;
import dylan.devocionalesspring.entidades.Usuario;
import dylan.devocionalesspring.enumeraciones.Rol;

import java.util.List;

public record UsuarioConComentarios(Long idUsuario,
                                    String nombre,
                                    String email,
                                    String nombreUsuario,
                                    Imagen fotoPerfil,
                                    Imagen bannerPerfil,
                                    Rol rol,
                                    List<Comentario> comentarioDTO) {
    // Constructor auxiliar para mapear desde la entidad
    public UsuarioConComentarios(Usuario usuario) {
        this(usuario.getIdUsuario(),
                usuario.getNombre(),
                usuario.getEmail(),
                usuario.getNombreUsuario(),
                usuario.getFotoPerfil(),
                usuario.getBannerPerfil(),
                usuario.getRol(),
                usuario.getComentarios());
    }
}

