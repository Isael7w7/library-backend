package com.merida.tecnm.mx.library.persistence.mapper;

import com.merida.tecnm.mx.library.domain.Category;
import com.merida.tecnm.mx.library.persistence.entity.Categoria;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CategoryMapper {
    Category toCategory(Categoria categoria);

    @Mapping(target = "libros", ignore = true)
    @InheritInverseConfiguration
    Categoria toCategoria(Category category);
}
