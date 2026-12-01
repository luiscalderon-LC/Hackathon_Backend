package pe.edu.vallegrande.dto.request;

import jakarta.validation.constraints.*;
import lombok.Data;
import java.math.BigDecimal;

@Data
public class ProductoRequest {

    // CAMBIAR: Campos segun el caso

    @NotNull(message = "La categoria es obligatoria")
    private Integer idCategoria;

    @NotBlank(message = "El codigo es obligatorio")
    @Size(max = 20)
    private String codigo;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 100)
    private String nombre;

    @NotNull(message = "El precio es obligatorio")
    @DecimalMin(value = "0.01",
            message = "El precio debe ser mayor a cero")
    @Digits(integer = 8, fraction = 2)
    private BigDecimal precio;

    @NotNull(message = "El stock es obligatorio")
    @Min(value = 0,
            message = "El stock no puede ser negativo")
    private Integer stock;
}