package dylan.devocionalesspring.dto;

import dylan.devocionalesspring.dto.AmigoDTO;
import dylan.devocionalesspring.dto.DevocionalDTO;
import dylan.devocionalesspring.entidades.Imagen;
import dylan.devocionalesspring.entidades.Usuario;
import dylan.devocionalesspring.enumeraciones.Rol;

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
        List<DevocionalDTO> devocionales,
        List<AmigoDTO> amigos // 👈 nueva lista de amigos
) {
    // Constructor principal desde Usuario + lista de amigos
    public UsuarioConDevocional(Usuario usuario, List<Usuario> listaAmigos) {
        this(
                usuario.getIdUsuario(),
                usuario.getNombre(),
                usuario.getEmail(),
                usuario.getNombreUsuario(),
                usuario.getBiografia(),
                usuario.getCelular(),
                usuario.getContrasenia(),
                usuario.getContrasenia2(),
                usuario.getFotoPerfil(),
                usuario.getBannerPerfil(),
                usuario.getRol(),
                usuario.transformarADevocionalDTO(usuario.getDevocionales()),
                listaAmigos != null
                        ? listaAmigos.stream().map(AmigoDTO::new).toList()
                        : List.of() // lista vacía si no hay amigos
        );
    }

    // Constructor antiguo desde Usuario sin amigos (compatibilidad)
    public UsuarioConDevocional(Usuario usuario) {
        this(usuario, null);
    }
}