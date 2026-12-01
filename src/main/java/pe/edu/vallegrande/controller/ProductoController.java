package pe.edu.vallegrande.controller;

import pe.edu.vallegrande.dto.request.ProductoRequest;
import pe.edu.vallegrande.dto.response.ProductoResponse;
import pe.edu.vallegrande.service.ProductoService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import io.swagger.v3.oas.annotations.Operation;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/productos")
@RequiredArgsConstructor
public class ProductoController {

    private final ProductoService service;

    // ======================================
    // 1. LISTAR ACTIVOS
    // ======================================

    @Operation(summary = "Listar productos activos")
    @GetMapping
    public List<ProductoResponse> listarActivos() {

        return service.listarActivos();
    }

    // ======================================
    // 2. LISTAR INACTIVOS
    // ======================================

    @Operation(summary = "Listar productos eliminados")
    @GetMapping("/inactivos")
    public List<ProductoResponse> listarInactivos() {

        return service.listarInactivos();
    }

    // ======================================
    // 3. BUSCAR POR ID
    // ======================================

    @Operation(summary = "Buscar producto por ID")
    @GetMapping("/{id}")
    public ProductoResponse buscar(
            @PathVariable Integer id) {

        return service.buscarPorId(id);
    }

    // ======================================
    // 4. REGISTRAR
    // ======================================

    @Operation(summary = "Registrar nuevo producto")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProductoResponse registrar(
            @Valid @RequestBody ProductoRequest request) {

        return service.registrar(request);
    }

    // ======================================
    // 5. ACTUALIZAR
    // ======================================

    @Operation(summary = "Actualizar producto")
    @PutMapping("/{id}")
    public ProductoResponse actualizar(
            @PathVariable Integer id,
            @Valid @RequestBody ProductoRequest request) {

        return service.actualizar(id, request);
    }

    // ======================================
    // 6. ELIMINACION LOGICA
    // ======================================

    @Operation(summary = "Eliminar producto logicamente")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Integer id) {

        service.eliminar(id);
    }

    // ======================================
    // 7. RESTAURACION LOGICA
    // ======================================

    @Operation(summary = "Restaurar producto eliminado")
    @PatchMapping("/{id}/restaurar")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void restaurar(@PathVariable Integer id) {

        service.restaurar(id);
    }

    // ======================================
    // 8. IMPORTAR CSV
    // ======================================

    @Operation(summary = "Importar productos desde CSV")
    @PostMapping(
            value = "/importar/csv",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Map<String, Object>> importarCsv(
            @RequestPart("archivo") MultipartFile archivo) {

        int cantidad = service.importarCsv(archivo);

        return ResponseEntity.ok(Map.of(
                "mensaje", "Importacion correcta",
                "registros", cantidad
        ));
    }

    // ======================================
    // 9. EXPORTAR PDF
    // ======================================

    @Operation(summary = "Exportar productos a PDF")
    @GetMapping(
            value = "/exportar/pdf",
            produces = MediaType.APPLICATION_PDF_VALUE)
    public ResponseEntity<byte[]> exportarPdf() {

        byte[] archivo = service.exportarPdf();

        return ResponseEntity.ok()
                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=productos.pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(archivo);
    }

    // ======================================
    // 10. EXPORTAR EXCEL
    // ======================================

    @Operation(summary = "Exportar productos a Excel")
    @GetMapping("/exportar/excel")
    public ResponseEntity<byte[]> exportarExcel()
            throws IOException {

        byte[] archivo = service.exportarExcel();

        return ResponseEntity.ok()
                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=productos.xlsx")
                .contentType(MediaType.parseMediaType(
                        "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))
                .body(archivo);
    }
}