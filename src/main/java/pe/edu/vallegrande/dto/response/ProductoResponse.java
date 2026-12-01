package pe.edu.vallegrande.dto.response;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class ProductoResponse {

    // CAMBIAR: Campos segun el caso

    private Integer idProducto;
    private Integer idCategoria;
    private String categoria;
    private String codigo;
    private String nombre;
    private BigDecimal precio;
    private Integer stock;

    // NO MODIFICAR: Eliminacion logica
    private Boolean estado;
}