package dylan.devocionalesspring.dto;

import dylan.devocionalesspring.entidades.Imagen;
import dylan.devocionalesspring.entidades.Usuario;
import dylan.devocionalesspring.enumeraciones.Rol;

public record UsuarioSinDetalles(Long idUsuario,
                                 String nombre,
                                 String email) {
    // Constructor auxiliar para mapear desde la entidad
    public UsuarioSinDetalles(Usuario usuario) {
        this(usuario.getIdUsuario(),
                usuario.getNombre(),
                usuario.getEmail());
    }
}
