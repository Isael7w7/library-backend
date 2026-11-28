package com.merida.tecnm.mx.library.persistence;

import com.merida.tecnm.mx.library.domain.Category;
import com.merida.tecnm.mx.library.domain.repository.CategoryRepository;
import com.merida.tecnm.mx.library.persistence.crud.CategoriaCrudRepository;
import com.merida.tecnm.mx.library.persistence.mapper.CategoryMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.StreamSupport;

@Repository
public class CategoriaRepositoryImpl implements CategoryRepository {
    private final CategoriaCrudRepository categoriaCrudRepository;
    private final CategoryMapper categoryMapper;

    public CategoriaRepositoryImpl(CategoriaCrudRepository categoriaCrudRepository, CategoryMapper categoryMapper) {
        this.categoriaCrudRepository = categoriaCrudRepository;
        this.categoryMapper = categoryMapper;
    }

    @Override
    public List<Category> findAll() {
        return StreamSupport.stream(categoriaCrudRepository.findAll().spliterator(), false)
                .map(categoryMapper::toCategory)
                .toList();
    }

    @Override
    public Optional<Category> findById(Integer idCategoria) {
        return categoriaCrudRepository.findById(idCategoria).map(categoryMapper::toCategory);
    }

    @Override
    public Category save(Category category) {
        return categoryMapper.toCategory(categoriaCrudRepository.save(categoryMapper.toCategoria(category)));
    }

    @Override
    public boolean deleteById(Integer idCategoria) {
        if (!categoriaCrudRepository.existsById(idCategoria)) {
            return false;
        }
        categoriaCrudRepository.deleteById(idCategoria);
        return true;
    }
}
