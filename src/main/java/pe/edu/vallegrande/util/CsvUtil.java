package pe.edu.vallegrande.util;

import pe.edu.vallegrande.dto.request.ProductoRequest;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.io.IOException;

public class CsvUtil {

    public static List<ProductoRequest> importar(
            MultipartFile archivo) throws IOException {

        List<ProductoRequest> productos = new ArrayList<>();

        try (
            InputStreamReader reader = new InputStreamReader(
                    archivo.getInputStream(),
                    StandardCharsets.UTF_8);

            CSVParser parser = CSVFormat.DEFAULT.builder()
                    .setHeader()
                    .setSkipHeaderRecord(true)
                    .setTrim(true)
                    .get()
                    .parse(reader)
        ) {

            for (CSVRecord registro : parser) {

                ProductoRequest producto = new ProductoRequest();

                // CAMBIAR: Campos segun el caso

                producto.setIdCategoria(
                        Integer.parseInt(registro.get("idCategoria")));

                producto.setCodigo(registro.get("codigo"));
                producto.setNombre(registro.get("nombre"));

                producto.setPrecio(
                        new BigDecimal(registro.get("precio")));

                producto.setStock(
                        Integer.parseInt(registro.get("stock")));

                productos.add(producto);
            }
        }

        return productos;
    }
}