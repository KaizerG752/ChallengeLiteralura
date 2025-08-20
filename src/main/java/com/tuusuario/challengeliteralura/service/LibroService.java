package com.tuusuario.challengeliteralura.service;

import com.tuusuario.challengeliteralura.model.Libro;
import com.tuusuario.challengeliteralura.repository.LibroRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.ResponseEntity;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.ArrayList;
import java.util.List;

@Service
public class LibroService {
    private final LibroRepository libroRepository;

    public LibroService(LibroRepository libroRepository) {
        this.libroRepository = libroRepository;
    }

    public List<Libro> buscarLibrosPorTitulo(String titulo) {
        String url = "https://gutendex.com/books?search=" + titulo.replace(" ", "%20");
        RestTemplate restTemplate = new RestTemplate();
        ResponseEntity<String> response = restTemplate.getForEntity(url, String.class);
        List<Libro> libros = new ArrayList<>();

        try {
            ObjectMapper mapper = new ObjectMapper();
            JsonNode root = mapper.readTree(response.getBody());
            JsonNode results = root.path("results");

            if (results.isArray() && results.size() > 0) {
                JsonNode libroJson = results.get(0);
                Libro libro = mapper.treeToValue(libroJson, Libro.class);
                libros.add(libro);
                libroRepository.save(libro);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return libros;
    }

    public List<Libro> listarLibros() {
        return libroRepository.findAll();
    }
}
