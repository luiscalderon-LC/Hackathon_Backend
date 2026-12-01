package pe.edu.vallegrande.repository;

import pe.edu.vallegrande.entity.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProductoRepository
        extends JpaRepository<Producto, Integer> {

    // NO MODIFICAR: Listar activos e inactivos
    List<Producto> findByEstado(Boolean estado);

    // CAMBIAR: Campo unico segun el caso
    boolean existsByCodigo(String codigo);

    boolean existsByCodigoAndIdProductoNot(
            String codigo, Integer idProducto);
}