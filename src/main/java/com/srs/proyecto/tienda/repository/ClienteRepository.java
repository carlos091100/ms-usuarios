package com.srs.proyecto.tienda.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.srs.proyecto.tienda.entidades.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {}