package dylan.devocionalesspring.dto;

import dylan.devocionalesspring.entidades.Imagen;
import dylan.devocionalesspring.entidades.Usuario;
import dylan.devocionalesspring.enumeraciones.Rol;

public record UsuarioParaComentario(Long idUsuario,
                                    String email,
                                    String nombre,
                                    Imagen fotoPerfil,
                                    Rol rol) {
    // Constructor auxiliar para mapear desde la entidad
    public UsuarioParaComentario(Usuario usuario) {
        this(usuario.getIdUsuario(),
                usuario.getNombre(),
                usuario.getEmail(),
                usuario.getFotoPerfil(),
                usuario.getRol());
    }
}
