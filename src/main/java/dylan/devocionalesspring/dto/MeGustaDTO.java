package dylan.devocionalesspring.dto;

import dylan.devocionalesspring.entidades.Devocional;
import dylan.devocionalesspring.entidades.MeGusta;
import dylan.devocionalesspring.entidades.Usuario;

public record MeGustaDTO(
        Long id,
        UsuarioParaComentario usuario) {

    public MeGustaDTO(Long id, Usuario usuario, Devocional devocional) {
        this(id, new UsuarioParaComentario(usuario));
    }
    public MeGustaDTO(MeGusta meGusta) {
        this(meGusta.getId(), new UsuarioParaComentario(meGusta.getUsuario()));
    }
}
