package com.merida.tecnm.mx.library.persistence.crud;

import com.merida.tecnm.mx.library.persistence.entity.Libro;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface LibroCrudRepository extends CrudRepository<Libro, Integer> {
    List<Libro> findByIdCategoriaAndActivoTrue(Integer idCategoria);
}
