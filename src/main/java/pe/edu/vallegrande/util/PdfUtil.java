package pe.edu.vallegrande.util;

import pe.edu.vallegrande.dto.response.ProductoResponse;

import com.lowagie.text.*;
import com.lowagie.text.pdf.*;

import java.io.ByteArrayOutputStream;
import java.util.List;
import java.awt.Color;

public class PdfUtil {

    public static byte[] exportar(
            List<ProductoResponse> productos) {

        ByteArrayOutputStream salida =
                new ByteArrayOutputStream();

        Document documento = new Document(PageSize.A4);

        PdfWriter.getInstance(documento, salida);

        documento.open();

        // CAMBIAR: Titulo del reporte
        Font fuente = FontFactory.getFont(
                FontFactory.HELVETICA_BOLD, 18);

        Paragraph titulo = new Paragraph(
                "REPORTE DE PRODUCTOS", fuente);

        titulo.setAlignment(Element.ALIGN_CENTER);

        documento.add(titulo);
        documento.add(new Paragraph(
                "Total de registros: " + productos.size()));
        documento.add(new Paragraph(" "));

        // CAMBIAR: Cantidad de columnas
        PdfPTable tabla = new PdfPTable(6);
        tabla.setWidthPercentage(100);

        // CAMBIAR: Encabezados
        String[] encabezados = {
                "ID", "Codigo", "Nombre",
                "Categoria", "Precio", "Stock"
        };

        for (String encabezado : encabezados) {

            PdfPCell celda = new PdfPCell(
                    new Phrase(encabezado));

            celda.setBackgroundColor(Color.LIGHT_GRAY);
            celda.setPadding(6);

            tabla.addCell(celda);
        }

        // CAMBIAR: Campos del reporte
        for (ProductoResponse p : productos) {

            tabla.addCell(String.valueOf(p.getIdProducto()));
            tabla.addCell(p.getCodigo());
            tabla.addCell(p.getNombre());
            tabla.addCell(p.getCategoria());
            tabla.addCell(p.getPrecio().toPlainString());
            tabla.addCell(String.valueOf(p.getStock()));
        }

        documento.add(tabla);
        documento.close();

        return salida.toByteArray();
    }
}