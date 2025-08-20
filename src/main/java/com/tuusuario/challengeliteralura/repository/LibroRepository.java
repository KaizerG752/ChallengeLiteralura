package com.tuusuario.challengeliteralura.repository;

import com.tuusuario.challengeliteralura.model.Libro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LibroRepository extends JpaRepository<Libro, Long> {
}
