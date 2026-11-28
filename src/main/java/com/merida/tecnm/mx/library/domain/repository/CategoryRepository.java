package com.merida.tecnm.mx.library.domain.repository;

import com.merida.tecnm.mx.library.domain.Category;

import java.util.List;
import java.util.Optional;

public interface CategoryRepository {
    List<Category> findAll();

    Optional<Category> findById(Integer idCategoria);

    Category save(Category category);

    boolean deleteById(Integer idCategoria);
}
