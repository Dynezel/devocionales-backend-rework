package dylan.devocionalesspring.repositorios;

import dylan.devocionalesspring.entidades.Devocional;
import dylan.devocionalesspring.entidades.MeGusta;
import dylan.devocionalesspring.entidades.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface MeGustaRepositorio extends JpaRepository<MeGusta, Long> {
    //Deprecada jiji
    //Optional<MeGusta> findByUsuarioIdAndDevocionalId(Long usuarioId, Long devocionalId);
    Optional<MeGusta> findByUsuarioAndDevocional(Usuario usuario, Devocional devocional);

    List<MeGusta> findByDevocional(Devocional devocional);

    List<MeGusta> findByUsuario(Usuario usuario);
    long countByDevocionalId(Long devocionalId);
}