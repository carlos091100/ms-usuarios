package com.srs.proyecto.tienda.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.srs.proyecto.tienda.entidades.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
	
}