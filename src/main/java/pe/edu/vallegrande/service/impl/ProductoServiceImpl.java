package pe.edu.vallegrande.service.impl;

import pe.edu.vallegrande.entity.Producto;
import pe.edu.vallegrande.entity.Categoria;
import pe.edu.vallegrande.repository.ProductoRepository;
import pe.edu.vallegrande.repository.CategoriaRepository;
import pe.edu.vallegrande.dto.request.ProductoRequest;
import pe.edu.vallegrande.dto.response.ProductoResponse;
import pe.edu.vallegrande.service.ProductoService;

import pe.edu.vallegrande.util.CsvUtil;
import pe.edu.vallegrande.util.PdfUtil;
import pe.edu.vallegrande.util.ExcelUtil;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.Validator;
import java.io.IOException;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductoServiceImpl
        implements ProductoService {

    private final ProductoRepository repository;
    private final CategoriaRepository categoriaRepository;

    // Validaciones para importar CSV
    private final Validator validator;

    // ======================================
    // 1. LISTAR ACTIVOS
    // ======================================

    @Override
    public List<ProductoResponse> listarActivos() {
        return repository.findByEstado(true)
                .stream()
                .map(this::convertir)
                .toList();
    }

    // ======================================
    // 2. LISTAR INACTIVOS
    // ======================================

    @Override
    public List<ProductoResponse> listarInactivos() {
        return repository.findByEstado(false)
                .stream()
                .map(this::convertir)
                .toList();
    }

    // ======================================
    // 3. BUSCAR POR ID
    // ======================================

    @Override
    public ProductoResponse buscarPorId(Integer id) {
        return convertir(obtenerProducto(id));
    }

    // ======================================
    // 4. REGISTRAR
    // ======================================

    @Override
    @Transactional
    public ProductoResponse registrar(ProductoRequest request) {

        if (repository.existsByCodigo(request.getCodigo())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "El codigo ya existe");
        }

        Producto producto = new Producto();

        asignarDatos(producto, request);
        producto.setEstado(true);

        return convertir(repository.save(producto));
    }

    // ======================================
    // 5. ACTUALIZAR
    // ======================================

    @Override
    @Transactional
    public ProductoResponse actualizar(
            Integer id, ProductoRequest request) {

        Producto producto = obtenerProducto(id);

        if (repository.existsByCodigoAndIdProductoNot(
                request.getCodigo(), id)) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "El codigo ya existe");
        }

        asignarDatos(producto, request);

        return convertir(repository.save(producto));
    }

    // ======================================
    // 6. ELIMINACION LOGICA
    // ======================================

    @Override
    @Transactional
    public void eliminar(Integer id) {

        Producto producto = obtenerProducto(id);
        producto.setEstado(false);

        repository.save(producto);
    }

    // ======================================
    // 7. RESTAURACION LOGICA
    // ======================================

    @Override
    @Transactional
    public void restaurar(Integer id) {

        Producto producto = obtenerProducto(id);
        producto.setEstado(true);

        repository.save(producto);
    }

    // ======================================
    // 8. IMPORTACION CSV
    // ======================================

    @Override
    @Transactional
    public int importarCsv(MultipartFile archivo) {

        if (archivo.isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El archivo esta vacio");
        }

        List<ProductoRequest> productos;

        try {

            productos = CsvUtil.importar(archivo);

        } catch (IOException | IllegalArgumentException e) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El archivo CSV tiene datos incorrectos");
        }

        if (productos.isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El archivo no contiene registros");
        }

        for (ProductoRequest producto : productos) {

            var errores = validator.validate(producto);

            if (!errores.isEmpty()) {

                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        errores.iterator().next().getMessage());
            }

            registrar(producto);
        }

        return productos.size();
    }

    // ======================================
    // 9. EXPORTACION PDF
    // ======================================

    @Override
    public byte[] exportarPdf() {

        return PdfUtil.exportar(listarActivos());
    }

    // ======================================
    // 10. EXPORTACION EXCEL
    // ======================================

    @Override
    public byte[] exportarExcel() throws IOException {

        return ExcelUtil.exportar(listarActivos());
    }

    // ======================================
    // NO MODIFICAR: BUSCAR REGISTRO
    // ======================================

    private Producto obtenerProducto(Integer id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Producto no encontrado"));
    }

    // ======================================
    // CAMBIAR: ASIGNAR CAMPOS SEGUN EL CASO
    // ======================================

    private void asignarDatos(
            Producto producto, ProductoRequest request) {

        Categoria categoria = categoriaRepository
                .findById(request.getIdCategoria())
                .filter(c -> Boolean.TRUE.equals(c.getEstado()))
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.BAD_REQUEST,
                                "Categoria no disponible"));

        producto.setCategoria(categoria);
        producto.setCodigo(request.getCodigo());
        producto.setNombre(request.getNombre());
        producto.setPrecio(request.getPrecio());
        producto.setStock(request.getStock());
    }

    // ======================================
    // CAMBIAR: CONVERTIR ENTIDAD A DTO
    // ======================================

    private ProductoResponse convertir(Producto producto) {

        ProductoResponse response = new ProductoResponse();

        response.setIdProducto(producto.getIdProducto());

        response.setIdCategoria(
                producto.getCategoria().getIdCategoria());

        response.setCategoria(
                producto.getCategoria().getNombre());

        response.setCodigo(producto.getCodigo());
        response.setNombre(producto.getNombre());
        response.setPrecio(producto.getPrecio());
        response.setStock(producto.getStock());
        response.setEstado(producto.getEstado());

        return response;
    }
}