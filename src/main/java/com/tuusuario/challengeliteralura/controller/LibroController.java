package com.tuusuario.challengeliteralura.controller;

import com.tuusuario.challengeliteralura.model.Libro;
import com.tuusuario.challengeliteralura.service.LibroService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/libros")
public class LibroController {
    private final LibroService libroService;

    public LibroController(LibroService libroService) {
        this.libroService = libroService;
    }

    @GetMapping("/buscar")
    public List<Libro> buscarPorTitulo(@RequestParam String titulo) {
        return libroService.buscarLibrosPorTitulo(titulo);
    }

    @GetMapping
    public List<Libro> listarTodos() {
        return libroService.listarLibros();
    }
}
