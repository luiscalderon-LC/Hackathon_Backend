package pe.edu.vallegrande.util;

import pe.edu.vallegrande.dto.response.ProductoResponse;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;

public class ExcelUtil {

    public static byte[] exportar(
            List<ProductoResponse> productos)
            throws IOException {

        try (
            Workbook libro = new XSSFWorkbook();
            ByteArrayOutputStream salida =
                    new ByteArrayOutputStream()
        ) {

            // CAMBIAR: Nombre de la hoja
            Sheet hoja = libro.createSheet("Productos");

            CellStyle estilo = libro.createCellStyle();

            Font fuente = libro.createFont();
            fuente.setBold(true);

            estilo.setFont(fuente);
            estilo.setFillForegroundColor(
                    IndexedColors.LIGHT_BLUE.getIndex());

            estilo.setFillPattern(
                    FillPatternType.SOLID_FOREGROUND);

            Row encabezado = hoja.createRow(0);

            // CAMBIAR: Columnas del reporte
            String[] columnas = {
                    "ID", "Codigo", "Nombre",
                    "Categoria", "Precio", "Stock"
            };

            for (int i = 0; i < columnas.length; i++) {

                Cell celda = encabezado.createCell(i);

                celda.setCellValue(columnas[i]);
                celda.setCellStyle(estilo);
            }

            int numeroFila = 1;

            // CAMBIAR: Campos segun el caso
            for (ProductoResponse p : productos) {

                Row fila = hoja.createRow(numeroFila++);

                fila.createCell(0)
                        .setCellValue(p.getIdProducto());

                fila.createCell(1)
                        .setCellValue(p.getCodigo());

                fila.createCell(2)
                        .setCellValue(p.getNombre());

                fila.createCell(3)
                        .setCellValue(p.getCategoria());

                fila.createCell(4)
                        .setCellValue(p.getPrecio().doubleValue());

                fila.createCell(5)
                        .setCellValue(p.getStock());
            }

            for (int i = 0; i < columnas.length; i++) {
                hoja.autoSizeColumn(i);
            }

            libro.write(salida);

            return salida.toByteArray();
        }
    }
}