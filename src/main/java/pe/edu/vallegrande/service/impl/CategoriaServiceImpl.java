package pe.edu.vallegrande.service.impl;

import pe.edu.vallegrande.entity.Categoria;
import pe.edu.vallegrande.repository.CategoriaRepository;
import pe.edu.vallegrande.service.CategoriaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoriaServiceImpl
        implements CategoriaService {

    private final CategoriaRepository repository;

    @Override
    public List<Categoria> listarActivos() {
        return repository.findByEstado(true);
    }
}