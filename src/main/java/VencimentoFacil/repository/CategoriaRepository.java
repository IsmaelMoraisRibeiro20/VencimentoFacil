package VencimentoFacil.repository;

import VencimentoFacil.DTO.CategoriaDTO;
import VencimentoFacil.entity.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
    boolean existsByNome(String nome);
}
