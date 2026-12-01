package pe.edu.vallegrande.service;

import pe.edu.vallegrande.dto.request.ProductoRequest;
import pe.edu.vallegrande.dto.response.ProductoResponse;

import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface ProductoService {

    // 1. LISTAR ACTIVOS
    List<ProductoResponse> listarActivos();

    // 2. LISTAR INACTIVOS
    List<ProductoResponse> listarInactivos();

    // 3. BUSCAR POR ID
    ProductoResponse buscarPorId(Integer id);

    // 4. REGISTRAR
    ProductoResponse registrar(ProductoRequest request);

    // 5. ACTUALIZAR
    ProductoResponse actualizar(
            Integer id, ProductoRequest request);

    // 6. ELIMINACION LOGICA
    void eliminar(Integer id);

    // 7. RESTAURACION LOGICA
    void restaurar(Integer id);

    // 8. IMPORTAR CSV
    int importarCsv(MultipartFile archivo);

    // 9. EXPORTAR PDF
    byte[] exportarPdf();

    // 10. EXPORTAR EXCEL
    byte[] exportarExcel() throws IOException;
}