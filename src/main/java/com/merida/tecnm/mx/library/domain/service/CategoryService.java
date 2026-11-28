package com.merida.tecnm.mx.library.domain.service;

import com.merida.tecnm.mx.library.domain.Category;
import com.merida.tecnm.mx.library.domain.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoryService {
    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public List<Category> findAll() {
        return categoryRepository.findAll();
    }

    public Optional<Category> findById(Integer idCategoria) {
        return categoryRepository.findById(idCategoria);
    }

    public Category save(Category category) {
        return categoryRepository.save(category);
    }

    public boolean deleteById(Integer idCategoria) {
        return categoryRepository.deleteById(idCategoria);
    }
}
