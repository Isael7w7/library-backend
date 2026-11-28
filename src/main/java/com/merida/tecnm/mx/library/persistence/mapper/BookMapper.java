package com.merida.tecnm.mx.library.persistence.mapper;

import com.merida.tecnm.mx.library.domain.Book;
import com.merida.tecnm.mx.library.persistence.entity.Libro;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface BookMapper {
    @Mapping(target = "categoria", ignore = true)
    Libro toLibro(Book book);

    @InheritInverseConfiguration
    Book toBook(Libro libro);
}
