package com.srs.proyecto.tienda.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.srs.proyecto.tienda.entidades.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {}
