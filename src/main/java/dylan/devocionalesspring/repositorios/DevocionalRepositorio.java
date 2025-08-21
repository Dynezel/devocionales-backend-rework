package dylan.devocionalesspring.repositorios;

import dylan.devocionalesspring.dto.ComentarioDTO;
import dylan.devocionalesspring.dto.ComentarioSinDevocional;
import dylan.devocionalesspring.dto.DevocionalParaLista;
import dylan.devocionalesspring.entidades.Comentario;
import dylan.devocionalesspring.entidades.Devocional;
import dylan.devocionalesspring.entidades.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface DevocionalRepositorio extends JpaRepository<Devocional, Integer> {

    // Método para buscar devocionales por nombre
    @Query("SELECT d FROM Devocional d WHERE LOWER(d.titulo) LIKE LOWER(CONCAT('%', :titulo, '%')) ORDER BY d.fechaCreacion DESC")
    List<DevocionalParaLista> buscarPorTituloOrdenados(@Param("titulo") String titulo);

    @Query("SELECT new dylan.devocionalesspring.dto.DevocionalParaLista(d) " +
            "FROM Devocional d " +
            "ORDER BY d.fechaCreacion DESC")
    List<DevocionalParaLista> findAllByOrderByFechaCreacionDesc();

    //Incrementar Vistas y Likes
    @Modifying
    @Query("UPDATE Devocional d SET d.vistas = d.vistas + 1 WHERE d.id = :id")
    void incrementarVistas(@Param("id") Long id);


}
