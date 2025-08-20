package com.tuusuario.challengeliteralura.service;

import com.tuusuario.challengeliteralura.model.Autor;
import com.tuusuario.challengeliteralura.repository.AutorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AutorService {
    private final AutorRepository autorRepository;

    public AutorService(AutorRepository autorRepository) {
        this.autorRepository = autorRepository;
    }

    public List<Autor> listarAutores() {
        return autorRepository.findAll();
    }
}
