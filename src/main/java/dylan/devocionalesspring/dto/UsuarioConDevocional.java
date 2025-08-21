package dylan.devocionalesspring.dto;


import dylan.devocionalesspring.entidades.Devocional;
import dylan.devocionalesspring.entidades.Imagen;
import dylan.devocionalesspring.entidades.Usuario;
import dylan.devocionalesspring.enumeraciones.Rol;
import jakarta.persistence.*;

import java.util.List;

public record UsuarioConDevocional(
        Long idUsuario,
        String nombre,
        String email,
        String nombreUsuario,
        String biografia,
        String celular,
        String contrasenia,
        String contrasenia2,
        Imagen fotoPerfil,
        Imagen bannerPerfil,
        Rol rol,
        List<DevocionalDTO> devocionales
) {
    public UsuarioConDevocional(Usuario usuario) {
        this(usuario.getIdUsuario(), usuario.getNombre(), usuario.getEmail(), usuario.getNombreUsuario(), usuario.getBiografia(),
                usuario.getCelular(), usuario.getContrasenia(), usuario.getContrasenia2(), usuario.getFotoPerfil(), usuario.getBannerPerfil(),
                usuario.getRol(), usuario.transformarADevocionalDTO(usuario.getDevocionales()));
    }
}
