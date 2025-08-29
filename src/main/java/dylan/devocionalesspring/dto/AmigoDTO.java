package dylan.devocionalesspring.dto;

import dylan.devocionalesspring.entidades.Usuario;

public record AmigoDTO(Long id, String nombre, String nombreUsuario, String email) {
    public AmigoDTO(Usuario usuario) {
        this(usuario.getIdUsuario(), usuario.getNombre(), usuario.getNombreUsuario(), usuario.getEmail());
    }
}
