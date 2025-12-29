package com.teoblas.apirest.apirest.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.teoblas.apirest.apirest.Entities.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Long> {

}
