package dylan.devocionalesspring.repositorios;

import dylan.devocionalesspring.entidades.Amistad;
import dylan.devocionalesspring.entidades.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AmistadRepositorio extends JpaRepository<Amistad, Long> {

    List<Amistad> findByUsuarioSolicitanteOrUsuarioAmigoAndEstado(Usuario usuario, Usuario amigo, Amistad.EstadoAmistad estado);

    Optional<Amistad> findByUsuarioSolicitanteAndUsuarioAmigoAndEstado(Usuario usuario, Usuario amigo, Amistad.EstadoAmistad estado);

    void deleteByUsuarioSolicitanteOrUsuarioAmigo(Usuario usuarioSolicitante, Usuario usuarioAmigo);

    // Nuevo método para buscar la amistad aceptada en cualquier dirección
    @Query("SELECT a FROM Amistad a WHERE " +
            "(a.usuarioSolicitante = :usuario AND a.usuarioAmigo = :amigo OR " +
            " a.usuarioSolicitante = :amigo AND a.usuarioAmigo = :usuario) AND " +
            "a.estado = :estado")
    Optional<Amistad> findAmistadAceptadaEntre(@Param("usuario") Usuario usuario,
                                               @Param("amigo") Usuario amigo,
                                               @Param("estado") Amistad.EstadoAmistad estado);
}