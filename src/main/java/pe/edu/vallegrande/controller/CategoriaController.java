package pe.edu.vallegrande.controller;

import pe.edu.vallegrande.entity.Categoria;
import pe.edu.vallegrande.service.CategoriaService;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/categorias")
@RequiredArgsConstructor
public class CategoriaController {

    private final CategoriaService service;

    @GetMapping
    public List<Categoria> listar() {
        return service.listarActivos();
    }
}