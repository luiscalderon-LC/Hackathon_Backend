package pe.edu.vallegrande.repository;

import pe.edu.vallegrande.entity.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CategoriaRepository
        extends JpaRepository<Categoria, Integer> {

    // NO MODIFICAR: Listar por estado
    List<Categoria> findByEstado(Boolean estado);
}